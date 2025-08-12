//package com.example.orderservice.config;
//
//import lombok.experimental.NonFinal;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.security.oauth2.jwt.Jwt;
//import org.springframework.security.oauth2.jwt.JwtDecoder;
//import org.springframework.security.oauth2.jwt.JwtException;
//import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
//import org.springframework.stereotype.Component;
//
//import javax.crypto.spec.SecretKeySpec;
//import java.nio.charset.Charset;
//import java.nio.charset.StandardCharsets;
//
//@Component
//public class CustomJwtDecoder  implements JwtDecoder {
//    @NonFinal
//    @Value("${jwt.signerKey}")
//    private String SIGNER_KEY;
//
//
//
//    @Override
//    public Jwt decode(String token) throws JwtException {
//        byte[] bytes= SIGNER_KEY.getBytes(StandardCharsets.UTF_8);
//        SecretKeySpec secretKeySpec = new SecretKeySpec(bytes, "HS512");
//        return NimbusJwtDecoder .withSecretKey(secretKeySpec).build().decode(token);
//    }
//
//
//
//
//
//
//
//}
