package youcode.ma.SkillCheckAI.security;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class JwtService {

    private final JwtEncoder jwtEncoder;
    private final JwtDecoder jwtDecoder;

    @Value("${security.jwt.expiration:3600000}")
    private long expiration;

    @Value("${security.jwt.refresh-expiration:604800000}")
    private long refreshExpiration;

    public String generateToken(Authentication authentication) {
        return generateToken(authentication, expiration, "access");
    }

    public String generateRefreshToken(Authentication authentication) {
        return generateToken(authentication, refreshExpiration, "refresh");
    }

    private String generateToken(
            Authentication authentication,
            long tokenExpiration,
            String type
    ) {
        Instant now = Instant.now();
        List<String> roles = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .toList();

        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer("SkillCheckAI")
                .issuedAt(now)
                .expiresAt(now.plusMillis(tokenExpiration))
                .subject(authentication.getName())
                .claim("roles", roles)
                .claim("type", type)
                .build();

        return jwtEncoder.encode(JwtEncoderParameters.from(claims)).getTokenValue();
    }

    public Jwt decode(String token) {
        return jwtDecoder.decode(token);
    }
}
