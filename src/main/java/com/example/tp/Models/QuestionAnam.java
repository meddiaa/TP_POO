package com.example.tp.Models;

public class QuestionAnam {
    private String text;

    /**************************************************** CONSTRUCTEUR *****************************************************/
    public QuestionAnam(String t){
        text=t;
    }

    /**************************************************** SETTER *****************************************************/

    public void setText (String t){
        text=t;
    }

    /******************************************************** GETTER **************************************************/

    public String getText() {
        return text;
    }
}
