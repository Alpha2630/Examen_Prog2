package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
public class Fonctionnalité {
    private List<Publication> publications = new ArrayList<>();
    public void addPub(Publication p) {
        publications.add(p);
    }
    public List<Publication> getUsersWithAccess() {
        return publications.stream()
                .filter(p -> p instanceof Groupe && ((Groupe) p).appartenir())
                .collect(Collectors.toList());
    }
}
