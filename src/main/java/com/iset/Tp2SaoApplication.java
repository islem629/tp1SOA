package com.iset;

import com.iset.dao.OffreRepository;
import com.iset.entities.Offre;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Tp2SaoApplication implements CommandLineRunner {

    @Autowired
    OffreRepository offreRepository;
    public static void main(String[] args) {
        SpringApplication.run(Tp2SaoApplication.class, args);
    }
    @Override
    public void run(String... args) throws Exception {
// TODO Auto-generated method stub
        offreRepository.save(
                new Offre(null, "Web Design", "informatique", "AXA", 2, "France")
        );

    }}