package ProgFinal;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.Instant;

@AllArgsConstructor
@Getter
class NoteHistorique {
     private double valeur;
     private Instant dateModification;
    private String motif;


}
