package com.connexta.payload;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class RegisterRequest {
    private String name;
    private String email;
    private String password;
    private String cpf; // for investor
    private String cnpj; // for company
    private String responsible_name;
    private String birth_date;
}
