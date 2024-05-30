package com.example.tp.Models;

import java.util.Arrays;

public class AnamneseAdulte extends Anamnese {

    public AnamneseAdulte(int id, String nom) {
        super(id, nom, "Adulte");
    }

    @Override
    public void ajouterQuestions() {
        questions = Arrays.asList(
                "Quelle est votre histoire médicale ?",
                "Avez-vous des antécédents familiaux de troubles de la parole ou du langage ?",
                "Quel suivi médical avez-vous reçu jusqu'à présent ?"
        );
    }
}
