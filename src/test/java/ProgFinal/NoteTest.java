package ProgFinal;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.assertEquals;

class NoteTest {
    private Note note1;
    private Exam exam1;
    private Etudiant etudiant;
    private Tuteur tuteur1;
    private Cours cours;

    private Instant t1;
    private Instant t2;

    @BeforeEach
    void setUp() {
         tuteur1 = new Tuteur(
                1,
                "Ny Aina",
                "Aina",
                Instant.parse("1992-01-01T00:00:00Z"),
                "nyaina@gmail.com",
                "03400000000",
                "Père"
        );

         etudiant = new Etudiant(
                1,
                "Lou",
                "Maurica",
                Instant.parse("2000-01-01T00:00:00Z"),
                "lou@gmail.com",
                "020000000",
                'k',
                tuteur1
        );

         Enseignant enseignant = new Enseignant(
                1,
                "valisoa",
                "Tolotra",
                Instant.parse("1980-01-01T00:00:00Z"),
                "valisoa@example.com",
                "0123456789",
                "Backend"
        );

         cours = new Cours(1, "PROG2", 6, enseignant);

         exam1 = new Exam(1, "Exam1", cours,
                Instant.parse("2025-01-01T10:00:00Z"), 2);
         t1 = Instant.parse("2025-01-01T11:00:00Z");
         t2 = Instant.parse("2025-06-01T11:00:00Z");

         note1 = new Note(etudiant, exam1, 10, t1, "Initial");
    }

    @Test
    void updateGrade() {
         assertEquals(10, note1.getGradeAt(t1));

         note1.updateGrade(15, t2, "Amélioration après révision");

         assertEquals(10, note1.getGradeAt(t1));

         assertEquals(15, note1.getGradeAt(t2));
    }
}
