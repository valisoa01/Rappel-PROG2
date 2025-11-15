package ProgFinal;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class Cours {
    private int id;
    private String label;
    private int credits;
    private Enseignant enseignant;



}
