package org.example;

import java.util.Date;

public abstract class Publication extends Utilisateur implements Groupe {
    public Publication(String id, String nom, String eMail, Date date) {
        super(id, nom, eMail, date);
    }
    @Override
    public String tolString(){
        return getPublication() + " de :" + nom + " qui porte l'id : " + id;
    }
}
