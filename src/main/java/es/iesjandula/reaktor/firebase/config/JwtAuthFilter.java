package es.iesjandula.reaktor.firebase.config;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import es.iesjandula.reaktor.firebase.jwt.JwtService;
import es.iesjandula.reaktor.firebase.utils.Constants;
import io.jsonwebtoken.Claims;

@Component
public class JwtAuthFilter extends OncePerRequestFilter
{
    private final JwtService jwtService;

    public JwtAuthFilter(JwtService jwtService)
    {
        this.jwtService = jwtService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException
    {
        String token = resolveBearer(request);

        if (token == null || SecurityContextHolder.getContext().getAuthentication() != null)
        {
            filterChain.doFilter(request, response);
            return;
        }

        try
        {
            Claims claims = this.jwtService.validateAndParse(token);

            String subject = claims.getSubject();

            Object rolesObj = claims.get(Constants.CLAIM_ROLES);
            List<SimpleGrantedAuthority> authorities = new ArrayList<>();

            if (rolesObj instanceof List<?> list)
            {
                for (Object r : list)
                {
                    if (r != null)
                    {
                        authorities.add(new SimpleGrantedAuthority(r.toString()));
                    }
                }
            }

            var auth = new UsernamePasswordAuthenticationToken(subject, null, authorities);
            SecurityContextHolder.getContext().setAuthentication(auth);
        }
        catch (Exception ignored)
        {
        }

        filterChain.doFilter(request, response);
    }

    private String resolveBearer(HttpServletRequest request)
    {
        String header = request.getHeader("Authorization");
        if (header != null && header.startsWith("Bearer "))
        {
            return header.substring(7);
        }
        return null;
    }
}
