package com.example.tp.Models;

public enum TypeAnamneseAdulte {
    HISTOIREDEMALADIE,
    SUIVIMEDICAL;
    public String stringfy(TypeAnamneseAdulte t){
        switch (t){
            case SUIVIMEDICAL -> {
                return "Suivi Medical";
            }
            case HISTOIREDEMALADIE -> {
                return "Histoire de maladie";
            }
            default -> {
                return "";
            }
        }
    }
}
