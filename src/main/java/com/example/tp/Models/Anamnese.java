package com.example.tp.Models;

import java.util.ArrayList;

public abstract class Anamnese {
    protected ArrayList<QuestionAnam> questions;

    public ArrayList<QuestionAnam> getQuestions() {
        return questions;
    }

    public  abstract void ajouterQuestion(QuestionAnam q);
    public  void deleteQuestion(int ind){
        if (ind >= 0 && ind < questions.size())
            questions.remove(ind);
        else System.out.println("Index non valid , No question has been removed");
    }
}
