package com.example.tp.Models;
import java.time.LocalDate;
import java.time.LocalTime;
public abstract class Rdv {
        private LocalDate date;
        private LocalTime heure;
        private static int duree;
        private String observation;


        public LocalDate getDate() {
            return date;
        }

        public LocalTime getHeure() {
            return heure;
        }

        public  int getDuree() {
            return duree;
        }

        public String getObservation() {
            return observation;
        }

        public void setDate(LocalDate date) {
            this.date = date;
        }

        public void setHeure(LocalTime heure) {
            this.heure = heure;
        }

        public void setObservation(String observation) {
            this.observation = observation;
        }

}
