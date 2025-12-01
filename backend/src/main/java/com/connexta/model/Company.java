package com.connexta.model;

import javax.persistence.*;
import lombok.*;

@Entity
@Table(name = "company")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Company {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @Column(unique=true)
    private String email;
    private String cnpj;
    private String password;
    private String responsibleName;
}
