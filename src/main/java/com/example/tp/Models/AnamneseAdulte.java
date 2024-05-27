package com.example.tp.Models;

public class AnamneseAdulte extends Anamnese {

    public void ajouterQuestion(QuestionAnam q) {
        if (q instanceof QuestionAnamAdult) {
            questions.add(q);
        }
    }
}
