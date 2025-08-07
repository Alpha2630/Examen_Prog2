package org.example;

import java.util.Date;

public abstract class Moderateur extends Utilisateur implements Groupe, supprimePub{

    public Moderateur(String id, String nom, String eMail, Date date) {
        super(id, nom, eMail, date);
    }
    @Override
    public boolean acces(){
        return true;
    }
    @Override
    public String getRole(){
        return "Peut supprimer et effacer les commentaire ou les publication";
    }
}
