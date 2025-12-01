package com.connexta.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.connexta.payload.*;
import com.connexta.model.*;
import com.connexta.repository.*;
import com.connexta.security.JwtUtils;

import org.springframework.security.crypto.password.PasswordEncoder;

import java.sql.Date;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin
public class AuthController {

    @Autowired
    private InvestorRepository investorRepository;

    @Autowired
    private CompanyRepository companyRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtils jwtUtils;

    @PostMapping("/register/investor")
    public ResponseEntity<?> registerInvestor(@RequestBody RegisterRequest req) {
        if (req.getEmail() == null || req.getPassword() == null) {
            return ResponseEntity.badRequest().body(java.util.Map.of("message","Email and password required"));
        }
        if (investorRepository.existsByEmail(req.getEmail())) {
            return ResponseEntity.badRequest().body(java.util.Map.of("message","Email already in use")); 
        }
        Investor inv = new Investor();
        inv.setName(req.getName());
        inv.setEmail(req.getEmail());
        inv.setCpf(req.getCpf());
        inv.setPassword(passwordEncoder.encode(req.getPassword()));
        if (req.getBirth_date() != null && !req.getBirth_date().isEmpty()) {
            try {
                inv.setBirthDate(Date.valueOf(req.getBirth_date()));
            } catch (Exception e) {
                // ignore parse errors
            }
        }
        investorRepository.save(inv);
        return ResponseEntity.ok(java.util.Map.of("message","Investor registered")); 
    }

    @PostMapping("/register/company")
    public ResponseEntity<?> registerCompany(@RequestBody RegisterRequest req) {
        if (req.getEmail() == null || req.getPassword() == null) {
            return ResponseEntity.badRequest().body(java.util.Map.of("message","Email and password required"));
        }
        if (companyRepository.existsByEmail(req.getEmail())) {
            return ResponseEntity.badRequest().body(java.util.Map.of("message","Email already in use")); 
        }
        Company c = new Company();
        c.setName(req.getName());
        c.setEmail(req.getEmail());
        c.setCnpj(req.getCnpj());
        c.setResponsibleName(req.getResponsible_name());
        c.setPassword(passwordEncoder.encode(req.getPassword()));
        companyRepository.save(c);
        return ResponseEntity.ok(java.util.Map.of("message","Company registered")); 
    }

    @PostMapping("/login/investor")
    public ResponseEntity<?> loginInvestor(@RequestBody LoginRequest req) {
        Optional<Investor> o = investorRepository.findByEmail(req.getEmail());
        if (o.isEmpty()) {
            return ResponseEntity.status(401).body(java.util.Map.of("message","Invalid credentials"));
        }
        Investor inv = o.get();
        if (!passwordEncoder.matches(req.getPassword(), inv.getPassword())) {
            return ResponseEntity.status(401).body(java.util.Map.of("message","Invalid credentials"));
        }
        String token = jwtUtils.generateJwtToken(inv.getEmail(), "investor", inv.getId());
        return ResponseEntity.ok(new com.connexta.payload.JwtResponse(token, "Bearer", inv.getId(), inv.getEmail(), "investor"));
    }

    @PostMapping("/login/company")
    public ResponseEntity<?> loginCompany(@RequestBody LoginRequest req) {
        Optional<Company> o = companyRepository.findByEmail(req.getEmail());
        if (o.isEmpty()) {
            return ResponseEntity.status(401).body(java.util.Map.of("message","Invalid credentials"));
        }
        Company c = o.get();
        if (!passwordEncoder.matches(req.getPassword(), c.getPassword())) {
            return ResponseEntity.status(401).body(java.util.Map.of("message","Invalid credentials"));
        }
        String token = jwtUtils.generateJwtToken(c.getEmail(), "company", c.getId());
        return ResponseEntity.ok(new com.connexta.payload.JwtResponse(token, "Bearer", c.getId(), c.getEmail(), "company"));
    }
}
