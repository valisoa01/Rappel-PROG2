package ProgFinal;

import java.time.Instant;
import java.util.List;

public class NoteService {
    private List<Note> notes;

    public NoteService(List<Note> notes) {
        this.notes = notes;
    }

     public double getExamGrade(Exam exam, Etudiant etudiant, Instant t) {
        return notes.stream()
                .filter(n -> n.getExam().equals(exam) && n.getEtudiant().equals(etudiant))
                .findFirst()
                .map(n -> n.getGradeAt(t))
                .orElse(0.0);
    }

     public double getCourseGrade(Cours cours, Etudiant etudiant, Instant t) {
        List<Note> notesCours = notes.stream()
                .filter(n -> n.getExam().getCours().equals(cours) && n.getEtudiant().equals(etudiant))
                .toList();

        double total = 0;
        int totalCoeff = 0;

        for (Note n : notesCours) {
            double val = n.getGradeAt(t);
            int coeff = n.getExam().getCoefficient();
            total += val * coeff;
            totalCoeff += coeff;
        }

        return totalCoeff == 0 ? 0 : total / totalCoeff;
    }
}
