package ProgFinal;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class NoteFinalTest {
    private Note note1;
    private Note note2;
    private Exam exam1;
    private Exam exam2;
    private Etudiant etudiant;
    private Tuteur tuteur1;
    private Cours cours;
    private NoteService service;

    private Instant t1;
    private Instant t2;

    @BeforeEach
    void setUp() {
         tuteur1 = new Tuteur(1, "Gerad", "Pique",
                Instant.parse("1970-01-01T00:00:00Z"),
                "Gerard@example.com", "000111222", "Père");

         etudiant = new Etudiant(1, "Leo", "Messi",
                Instant.parse("2000-01-01T00:00:00Z"),
                "leo@gmail.com", "099887766", 'L', tuteur1);

         Enseignant enseignant = new Enseignant(1, "Pedri", "Gonzalez",
                Instant.parse("1980-01-01T00:00:00Z"),
                "pedri@example.com", "0123456789", "Backend");

         cours = new Cours(1, "PROG2", 6, enseignant);


        exam1 = new Exam(1, "Exam1", cours,
                Instant.parse("2025-01-01T10:00:00Z"), 2);
        exam2 = new Exam(2, "Exam2", cours,
                Instant.parse("2025-02-01T10:00:00Z"), 3);

         t1 = Instant.parse("2025-01-05T10:00:00Z");
        t2 = Instant.parse("2025-03-01T10:00:00Z");

         note1 = new Note(etudiant, exam1, 10, t1, "Initial");
        note2 = new Note(etudiant, exam2, 15, t1, "Initial");

         note1.updateGrade(12, t2, "Révision");

         service = new NoteService(List.of(note1, note2));
    }

    @Test
    void getExamGrade() {
        assertEquals(10, service.getExamGrade(exam1, etudiant, t1));
        assertEquals(12, service.getExamGrade(exam1, etudiant, t2));
    }

    @Test
    void getCourseGrade() {
         assertEquals(13.8, service.getCourseGrade(cours, etudiant, t2), 0.01);
    }
}
