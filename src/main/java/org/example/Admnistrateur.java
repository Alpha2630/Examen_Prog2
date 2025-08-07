package org.example;

import java.util.Date;

public abstract class Admnistrateur extends Utilisateur implements supprimeUtilisateur, Groupe, supprimePub {
    public Admnistrateur(String id, String nom, String eMail, Date date) {
        super(id, nom, eMail, date);
    }
    @Override
    public boolean acces(){
        return true;
    }
    public boolean supprimeUtilisteur(){
        return true;
    }
    @Override
    public String getRole(){
        return "Qui peut faire tout";
    }
}
