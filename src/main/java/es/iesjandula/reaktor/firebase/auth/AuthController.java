package es.iesjandula.reaktor.firebase.auth;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseToken;

import es.iesjandula.reaktor.firebase.jwt.JwtService;
import es.iesjandula.reaktor.firebase.models.User;

@RestController
@RequestMapping("/auth")
public class AuthController
{
    private final JwtService jwtService;
    private final UserRolesService userRolesService;

    public AuthController(JwtService jwtService, UserRolesService userRolesService)
    {
        this.jwtService = jwtService;
        this.userRolesService = userRolesService;
    }

    @PostMapping("/exchange")
    public ResponseEntity<?> exchange(@RequestHeader(name = "Authorization", required = false) String authorization)
            throws Exception
    {
        if (authorization == null || !authorization.startsWith("Bearer "))
        {
            return ResponseEntity.badRequest().body(Map.of("error", "Missing Authorization: Bearer <firebaseIdToken>"));
        }

        String firebaseIdToken = authorization.substring(7);

        FirebaseToken decoded = FirebaseAuth.getInstance().verifyIdToken(firebaseIdToken);

        String email = decoded.getEmail();
        String uid = decoded.getUid();

        if (email == null || email.isBlank())
        {
            return ResponseEntity.badRequest().body(Map.of("error", "Firebase token has no email (check provider/scopes)"));
        }

        User user = this.userRolesService.ensureUser(uid, email);
        List<String> roles = this.userRolesService.loadRoles(user);

        String myJwt = this.jwtService.createToken(email, roles);

        return ResponseEntity.ok(Map.of(
                "token", myJwt,
                "tokenType", "Bearer"
        ));
    }
}
