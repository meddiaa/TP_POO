package com.example.tp.Models;

import java.util.HashMap;
import java.util.Map;

public class QCM extends Question{
    private Map<String,Integer> choix =new HashMap<>();

    public QCM (String enonce){
        super(enonce);
    }

    public Map<String,Integer> getChoix(){
        return choix;
    }

    public  void addChoix (String c,boolean correct){
        if(correct)
            choix.put(c,1);
        else
            choix.put(c,0);
    }

    public void setChoix(Map<String, Integer> choix) {
        this.choix = choix;
    }

}
