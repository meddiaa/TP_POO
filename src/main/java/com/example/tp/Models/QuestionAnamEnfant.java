package com.example.tp.Models;

public class QuestionAnamEnfant extends QuestionAnam{
    private TypeAnamneseEnfant type;
    public QuestionAnamEnfant(String t,TypeAnamneseEnfant tp){
        super(t);
        type=tp;
    }

    public void setType(TypeAnamneseEnfant type) {
        this.type = type;
    }
    public TypeAnamneseEnfant getTypeEnfant(){
        return type;
    }

}
