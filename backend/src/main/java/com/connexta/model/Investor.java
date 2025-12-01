package com.connexta.model;

import javax.persistence.*;
import lombok.*;

@Entity
@Table(name = "investor")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Investor {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @Column(unique=true)
    private String email;
    private String cpf;
    private String password;
    private java.sql.Date birthDate;
}
