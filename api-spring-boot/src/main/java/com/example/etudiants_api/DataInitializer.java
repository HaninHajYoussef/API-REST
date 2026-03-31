package com.example.etudiants_api;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.time.LocalDate;

@Component
public class DataInitializer implements CommandLineRunner {

    private final EtudiantRepository repo;

    public DataInitializer(EtudiantRepository repo) {
        this.repo = repo;
    }

    @Override
    public void run(String... args) {
        if (repo.count() == 0) {
            repo.save(new Etudiant(null, "12345678", "Mohamed Sl", LocalDate.of(2001, 12, 15)));
            repo.save(new Etudiant(null, "23456789", "Salem Al", LocalDate.of(2001, 8, 26)));
            repo.save(new Etudiant(null, "34567890", "Marwa Sm", LocalDate.of(2000, 10, 15)));
            repo.save(new Etudiant(null, "45678901", "Wala Mb", LocalDate.of(2001, 11, 18)));
            repo.save(new Etudiant(null, "56789012", "Ranim Ab", LocalDate.of(2000, 9, 19)));
        }
    }
}
