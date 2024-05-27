package com.example.tp.Models;

import java.util.ArrayList;

public class BO {
    private Diagnostique diagnostique;
    private ArrayList<EpreuveClinique> epreuveClinique;
    private String projetTherapeutique;


    public BO(String p)
    {
        this.projetTherapeutique = p;
    }
    public BO (){}


    public  void setDiagnostic(Diagnostique d){
        this.diagnostique=d;
    }

    public void setProjetTherapeutique(String projetTherapeutique) {
        this.projetTherapeutique = projetTherapeutique;
    }


    public String getProjetTherapeutique()
    {
        return projetTherapeutique;
    }

    public ArrayList<EpreuveClinique> getEpreuveClinique() {
        return epreuveClinique;
    }

    public  Diagnostique getDiagnostic(){
        return diagnostique;
    }

    public void ajouterEpreuveClinique(EpreuveClinique ec)
    {
        epreuveClinique.add(ec);
    }

    public void deleteEpreuveClinique(int ind){
        if (ind >= 0 && ind < epreuveClinique.size())
            epreuveClinique.remove(ind);
        else System.out.println("Index non valid , No question has been removed");
    }
}
