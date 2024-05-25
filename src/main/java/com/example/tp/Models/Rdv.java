package com.example.tp.Models;
import java.time.LocalDate;

public abstract class Rdv {
        private LocalDate date;
        private String heure;
        private  String duree;
        private String observation;




        public Rdv(LocalDate date, String heure, String duree, String observation) {
            this.date = date;
            this.heure = heure;
            this.duree = duree;
            this.observation = observation;
        }

        public Rdv(){}
        public LocalDate getDate() {
            return date;
        }

        public String getHeure() {
            return heure;
        }

        public String getDuree() {
            return duree;
        }

        public String getObservation() {
            return observation;
        }

        public void setDate(LocalDate date) {
            this.date = date;
        }

        public void setHeure(String heure) {
            this.heure = heure;
        }

        public void setObservation(String observation) {
            this.observation = observation;
        }

}
