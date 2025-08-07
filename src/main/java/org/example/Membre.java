package org.example;

import java.util.Date;

public abstract class Membre extends Utilisateur implements Groupe{
    private final boolean membreOupas;
    public Membre(String id, String nom, String eMail, Date date, boolean membreOupasas) {
        super(id, nom, eMail, date);
        this.membreOupas = membreOupasas;
    }
    @Override
    public boolean appartenir(){
        return membreOupas;
    }

}