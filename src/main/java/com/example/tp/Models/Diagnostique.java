package com.example.tp.Models;

import java.util.ArrayList;

public class Diagnostique {

    private ArrayList<Trouble> troubles;

    public Diagnostique() {
        this.troubles = new ArrayList<Trouble>();
    }


    public ArrayList<Trouble> getTroubles() {
        return troubles;
    }

    public void ajouterTrouble(Trouble t) {
        troubles.add(t);
    }

    public Trouble getTroubleByIndex(int ind){
        if (ind >= 0 && ind < troubles.size())
            return troubles.get(ind);
        else return null;
    }

    public  void deleteTroubleByIndex(int ind){
        if (ind >= 0 && ind < troubles.size())
            troubles.remove(ind);
        else System.out.println("Index non valid , No question has been removed");
    }

}
