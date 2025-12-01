package com.connexta.payload;

import lombok.*;

@Getter @Setter @AllArgsConstructor @NoArgsConstructor
public class JwtResponse {
    private String token;
    private String type = "Bearer";
    private Long id;
    private String email;
    private String userType;
}
