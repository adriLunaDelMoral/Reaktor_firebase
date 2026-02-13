package es.iesjandula.reaktor.firebase.jwt;

import java.security.PrivateKey;
import java.security.PublicKey;
import java.time.Instant;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import es.iesjandula.reaktor.firebase.utils.Constants;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;

@Service
public class JwtService
{
    private final RsaKeyService rsaKeyService;

    @Value("${jwt.expirationSeconds:3600}")
    private long expirationSeconds;

    public JwtService(RsaKeyService rsaKeyService)
    {
        this.rsaKeyService = rsaKeyService;
    }

    public String createToken(String subjectEmail, List<String> roles) throws Exception
    {
        PrivateKey privateKey = this.rsaKeyService.loadPrivateKey();

        Instant now = Instant.now();
        Instant exp = now.plusSeconds(this.expirationSeconds);

        return Jwts.builder()
                .subject(subjectEmail)
                .issuedAt(Date.from(now))
                .expiration(Date.from(exp))
                .claims(Map.of(Constants.CLAIM_ROLES, roles))
                .signWith(privateKey, Jwts.SIG.RS256)
                .compact();
    }

    public Claims validateAndParse(String token) throws Exception
    {
        PublicKey publicKey = this.rsaKeyService.loadPublicKey();
        return Jwts.parser()
                .verifyWith(publicKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
}
