package pn.bank.bank_client_services.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.security.oauth2.server.resource.autoconfigure.OAuth2ResourceServerProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import pn.bank.bank_account_entity.data.GrantedAuthorityImpl;

import java.util.*;

@Configuration

public class JWTConfig {

    @Value("${spring.security.oauth2.resourceserver.jwt.issuer-uri}")
    String jwtURL;

    @Bean
    public JwtDecoder jwtDecoder(OAuth2ResourceServerProperties properties) {
     String token="eyJhbGciOiJIUzUxMiIsInR5cCIgOiAiSldUIiwia2lkIiA6ICJiNzY5ODYzMS1lYzliLTQzOWQtYTQzMC1kZTdmMmVhY2Y3Y2YifQ.eyJleHAiOjE3NzU5MTc1ODAsImlhdCI6MTc3NTgzMTE4MCwianRpIjoiZTY4ZGY3YjItYTYzOS00ZmI1LWIwMzUtM2ZiODRmNzQ4Y2ZkIiwiaXNzIjoiaHR0cDovLzE5Mi4xNjguMi4yMDA6ODI4Mi9yZWFsbXMvYWJzb2x1dGUiLCJhdWQiOiJodHRwOi8vMTkyLjE2OC4yLjIwMDo4MjgyL3JlYWxtcy9hYnNvbHV0ZSIsInR5cCI6IkluaXRpYWxBY2Nlc3NUb2tlbiJ9.BSX6KKZeR1hWeYdy7RLcTYQpZGo-bnWTL6-d0-vhBOFyyGXjrlRPo5z3JNmVXmT3JxsJH9eWfFLdTYZhGykENw";
        System.out.println("JWT URL "+jwtURL+"/protocol/openid-connect/certs");

        JwtDecoder decoder = NimbusJwtDecoder
                .withJwkSetUri(jwtURL+"/protocol/openid-connect/certs")
//                .withJwkSetUri("http://192.168.2.200:8282/realms/absolute")
//                .withJwkSetUri("https://auth.example.com/realms/MyRealm/protocol/openid-connect/certs")
                .build();


        decoddd(token);
//        Jwt jwt = decoder.decode(token);
//        System.out.println(jwt);
        return decoder;
    }

    private void decoddd(String token) {
        Base64.Decoder decoder64 = Base64.getDecoder();
        System.out.println(token);
        String[] tparts=token.split("\\.");
        System.out.println(tparts.length);
        System.out.println( " DECODE ");
       for(int k=0; k<tparts.length;k++){
         //  byte[] bb=decoder64.decode(tparts[2]);
           //String p =new String(bb);
           System.out.println(k+"   P-orig:  "+tparts[2]);
           System.out.println(k+"   P-orig:  "+tparts[2].length());
         //  System.out.println(k+"   P:  "+p);
       }

    }


    @Bean
    public JwtAuthenticationConverter jwtAuthenticationConverter() {
//
//        JwtAuthenticationConverter converter = new JwtAuthenticationConverter();
//        converter.setJwtGrantedAuthoritiesConverter(jwt -> {
//            // Извлекаем список ролей realm из claim "realm_access"
//            Map<String, Object> realmAccess = jwt.getClaim("realm_access");
//            Collection<String> roles = (Collection<String>) realmAccess.getOrDefault("roles",
//                    Collections.emptyList());
////            return roles.stream()
////                    .map(roleName -> "ROLE_" + roleName.toUpperCase()) // добавляем префикс "ROLE_"
////                    .map(GrantedAuthorityImpl::new)
////                    .toList();
//      //      return
//        });
//        return converter;

        var converter = new JwtGrantedAuthoritiesConverter();
        // Убираем префиск, чтобы роли были "SERVICE", а не "ROLE_SERVICE"
        converter.setAuthorityPrefix("");
        // Указываем Spring, откуда брать роли
        converter.setAuthoritiesClaimName("resource_access.backend-service.roles");
       // return converter;

        JwtAuthenticationConverter res= new JwtAuthenticationConverter() ;//{{
//            setJwtGrantedAuthoritiesConverter(converter);
//        }};
 res.setJwtGrantedAuthoritiesConverter(converter);



        return res;
    }




//    @Bean
//    JwtDecoder jwtDecoder(){
//        JwtDecoder res  = new JwtDecoder() {
//            @Override
//            public Jwt decode(String token) throws JwtException {
//                return null;
//            }
//        }
//    }
}
