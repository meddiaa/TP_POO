package com.example.tp.Models;

public enum TypesObjectifs {
    COURTTERME,
    MOYENTERME,
    LONGTERME;

    public String stringfy(){
        switch (this){
            case COURTTERME -> {
                return "COURT TERME";
            }
            case MOYENTERME -> {
                return "MOYEN TERME";
            }
            case LONGTERME->{
                return "LONG TERME";
            }
            default -> {
                return "";
            }
        }
    }
}
