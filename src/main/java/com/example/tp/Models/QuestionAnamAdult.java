package com.example.tp.Models;

public class QuestionAnamAdult extends QuestionAnam{
    private TypeAnamneseAdulte type;


    public QuestionAnamAdult(String t,TypeAnamneseAdulte tp){
        super(t);
        type=tp;
    }



    public void setType(TypeAnamneseAdulte type) {
        this.type = type;
    }
    public TypeAnamneseAdulte getTypeAdult(){
        return type;
    }
}
