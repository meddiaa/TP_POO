package com.example.tp.Models;

import java.util.ArrayList;

public class EpreuveClinique {
    private String observations;
    private ArrayList<TestQuestionnaire> serieQuestions;
    private  ArrayList<TestExercice> serieExercices;

    public EpreuveClinique(String observations){
        this.observations = observations;
        this.serieQuestions = new ArrayList<>();
        this.serieExercices = new ArrayList<>();
    }

    public String getObservations(){
        return observations;
    }

    public ArrayList<TestExercice> getSerieExercices() {
        return serieExercices;
    }

    public ArrayList<TestQuestionnaire> getSerieQuestions() {
        return serieQuestions;
    }

    public void setObservations(String observations) {
        this.observations = observations;
    }

    public void ajouterSerieQuestions(TestQuestionnaire s)
    {
        serieQuestions.add(s);
    }

    public void ajouterSerieExercices(TestExercice s)
    {
        serieExercices.add(s);
    }

    public void deleteSerieQuestionsIndx (int index){
        if (index >= 0 && index < serieQuestions.size()) {
            serieQuestions.remove(index);
        } else {
            System.out.println("Invalid index. No Serie Exos deleted.");
        }
    }



}
