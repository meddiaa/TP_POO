package com.example.tp.Models;

public class AnamneseEnfant extends Anamnese {
    public void ajouterQuestion(QuestionAnam q) {
        if (q instanceof QuestionAnamEnfant) {
            questions.add(q);
        }
    }
}
