package ProgFinal;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@AllArgsConstructor
@Getter
public class Note {

    private Etudiant etudiant;
    private Exam exam;
    private List<NoteHistorique> historique = new ArrayList<>();

     public Note(Etudiant etudiant, Exam exam, double valeurInitiale, Instant date, String motif) {
        this.etudiant = etudiant;
        this.exam = exam;
        this.historique = new ArrayList<>();
        this.historique.add(new NoteHistorique(valeurInitiale, date, motif));
    }

     public void updateGrade(double nouvelleValeur, Instant date, String motif) {
        historique.add(new NoteHistorique(nouvelleValeur, date, motif));
    }

     public double getGradeAt(Instant t) {
        return historique.stream()
                .filter(h -> !h.getDateModification().isAfter(t))
                .max(Comparator.comparing(NoteHistorique::getDateModification))
                .map(NoteHistorique::getValeur)
                .orElseThrow(() -> new IllegalStateException("Aucune note définie avant " + t));
    }
}
