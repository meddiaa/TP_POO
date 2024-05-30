package com.example.tp.Models;

import java.util.Arrays;

public class AnamneseEnfant extends Anamnese {

    public AnamneseEnfant(int id, String nom) {
        super(id, nom, "Enfant");
    }

    @Override
    public void ajouterQuestions() {
        questions = Arrays.asList(
                "Décrivez la structure familiale de l'enfant.",
                "Comment décririez-vous la dynamique familiale de l'enfant ?",
                "Quels sont les antécédents familiaux de l'enfant en matière de troubles de la parole ou du langage ?",
                "Quelles étaient les conditions natales de l'enfant ?",
                "Comment évaluez-vous le développement psychomoteur de l'enfant ?",
                "Comment évaluez-vous le développement langagier de l'enfant ?",
                "Quels sont les traits de caractère et comportementaux de l'enfant ?"
        );
    }
}
