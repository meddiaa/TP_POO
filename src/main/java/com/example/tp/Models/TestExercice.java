package com.example.tp.Models;

import java.util.ArrayList;

public class TestExercice extends Test{

    private ArrayList<Exercice> exos;

    public TestExercice(String nom , String capacite){
        super(nom,capacite);
        this.exos = new ArrayList<Exercice>();
    }

    public void deleteExoIndx(int index) {
        if (index >= 0 && index < exos.size()) {
            exos.remove(index);
        } else {
            System.out.println("Invalid index. No Exo deleted.");
        }
    }
    
    @Override
    public float calculerScoreTotale(){
        int sum=0;
        int counter=0;
        float sumtot=0;
        int compt=0;
        ArrayList<Exercice> exosNew = new ArrayList<>(exos);
        for (int i = 0; i < exosNew.size(); i++) {
            sum = 0;
            counter = 0;
            Exercice exo = exosNew.get(i);
            for (Exercice exo2 : exosNew) {
                if (exo.equals(exo2)) {
                    sum += exo2.getScore();
                    counter++;
                }
            }
            sumtot += ((float) sum / counter);
            // Remove the processed elements from exosNew
            exosNew.removeIf(exo2 -> exo.equals(exo2));
            compt++;
        }
        return sumtot/compt;
    }

    public void addExo(Exercice exo) {
        exos.add(exo);
    }
    public ArrayList<Exercice> getExos(){
        return exos;
    }


}
