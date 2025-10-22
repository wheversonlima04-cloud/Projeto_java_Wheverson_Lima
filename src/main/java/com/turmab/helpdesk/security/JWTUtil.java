package com.turmab.helpdesk.security;

import java.util.Date;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

/**
 * Essa classe é a nossa "caixa de ferramentas" pra tudo que envolve o token JWT.
 * <p>
 * É ela que sabe como gerar um token novo, como validar um token que chega
 * nas requisições e como extrair informações de dentro dele (tipo o email do usuário).
 * O Spring gerencia ela como um @Component pra gente poder usar em outros lugares.
 */
@Component
public class JWTUtil {

	/**
	 * Essa classe é a nossa "caixa de ferramentas" pra tudo que envolve o token JWT.
	 * <p>
	 * É ela que sabe como gerar um token novo, como validar um token que chega
	 * nas requisições e como extrair informações de dentro dele (tipo o email do usuário).
	 * O Spring gerencia ela como um @Component pra gente poder usar em outros lugares.
	 */
    @Value("${jwt.expiration}")
    private Long expiration;
    
    /**
     * A nossa palavra-chave secreta pra assinar e validar o token.
     * Também vem do application.properties.
     */
    @Value("${jwt.secret}")
    private String secret;

    /**
     * Cria um novo token JWT para um usuário.
     * Ele pega o email, define uma data de validade (baseada no tempo que a gente
     * configurou) e assina tudo com a nossa chave secreta.
     */
    public String generateToken(String email) {
        return Jwts.builder()
                .setSubject(email)
                .setExpiration(new Date(System.currentTimeMillis() + expiration))
                .signWith(SignatureAlgorithm.HS512, secret.getBytes())
                .compact();
    }

    /**
     * Verifica se um token recebido ainda é válido.
     * Basicamente, ele checa se o token tem um usuário, se a data de validade
     * já não passou e se a assinatura bate com a nossa chave secreta.
     */
    public boolean tokenValido(String token) {
        Claims claims = getClaims(token);
        if (claims != null) {
            String username = claims.getSubject();
            Date expirationDate = claims.getExpiration();
            Date now = new Date(System.currentTimeMillis());

            if (username != null && expirationDate != null && now.before(expirationDate)) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Pega o email do usuário (que é o "subject") que está guardado dentro do token.
     */
    public String getUsername(String token) {
        Claims claims = getClaims(token);
        if (claims != null) {
            return claims.getSubject();
        }
        return null;
    }

    /**
     * Método interno que "decodifica" o token e pega as informações de dentro dele.
     * Ao fazer isso, ele já valida a assinatura. Se a assinatura estiver errada ou
     * o token for inválido, ele lança uma exceção e a gente retorna null.
     */
    private Claims getClaims(String token) {
        try {
            return Jwts.parser().setSigningKey(secret.getBytes()).parseClaimsJws(token).getBody();
        } catch (Exception e) {
            return null;
        }
    }
}