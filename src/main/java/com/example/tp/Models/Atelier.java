package com.example.tp.Models;
import java.util.ArrayList;
public abstract class Atelier {
    private String thematique;
    private int nbParticipants;
    // la liste des patients en entrants leur num de dossier utilise les arraylists
    private ArrayList<Patient> patients;
    private static int duree = 60;
}


