package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
public class Fonctionnalité {
    private List<Publication> publications = new ArrayList<>();
    public void addPub(Publication p) {
        publications.add(p);
    }
    public List<Publication> filtrePub() {
        return publications.stream()
                .filter(p -> p != null && ((Groupe) p).appartenir())
                .collect(Collectors.toList());
    }
    public List<Publication> sommePub() {
        return publications.stream()
                .filter(p -> p != null && ((Groupe) p).appartenir())
                .map(p -> (Publication) publications)
                .collect(Collectors.toList());
    }

}
