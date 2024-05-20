package com.example.tp.Models;

import java.time.LocalDate;

public class Consultation {
        private String nom;
        private String prenom;
        private LocalDate date;
        private String heure;
        private String type;

        public Consultation(String nom, String prenom, LocalDate date, String heure, String type) {
                this.nom = nom;
                this.prenom = prenom;
                this.date = date;
                this.heure = heure;
                this.type = type;
        }

        public String getNom() {
                return nom;
        }

        public void setNom(String nom) {
                this.nom = nom;
        }

        public String getPrenom() {
                return prenom;
        }

        public void setPrenom(String prenom) {
                this.prenom = prenom;
        }

        public LocalDate getDate() {
                return date;
        }

        public void setDate(LocalDate date) {
                this.date = date;
        }

        public String getHeure() {
                return heure;
        }

        public void setHeure(String heure) {
                this.heure = heure;
        }

        public String getType() {
                return type;
        }

        public void setType(String type) {
                this.type = type;
        }
}
