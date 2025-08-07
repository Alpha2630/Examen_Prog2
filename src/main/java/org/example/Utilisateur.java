package org.example;

import java.util.Date;

public abstract class Utilisateur implements Groupe {
    String id;
    String nom;
    String eMail;
    Date date;

    public Utilisateur(String id, String nom, String eMail, Date date) {
        this.id = id;
        this.nom = nom;
        this.eMail = eMail;
        this.date = date;
    }


    @Override
    public String getId(){
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String geteMail() {
        return eMail;
    }

    public Date getDate() {
        return date;
    }
    public abstract String getRole();
    public abstract String getPublication();
    @Override
    public String toString(){
        return getRole() + " :" + nom + " qui porte l'id : " + id;
    }
    public String tolString(){
        return getPublication() + " de :" + nom + " qui porte l'id : " + id;
    }
}
