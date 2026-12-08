package com.smarthealthcare.config;import org.springframework.boot.context.properties.ConfigurationProperties;
@ConfigurationProperties(prefix="app") public record AppProperties(Jwt jwt,Cors cors,BootstrapAdmin bootstrapAdmin){public record Jwt(String secret,long expirationMs){}public record Cors(String allowedOrigins){}public record BootstrapAdmin(String email,String password,String name){}}
