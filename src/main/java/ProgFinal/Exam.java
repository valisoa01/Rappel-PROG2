package ProgFinal;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.Instant;
@AllArgsConstructor
@Getter
public class Exam {
    private int id;
    private String titre;
    private Cours cours;
    private Instant date;
    private int coefficient;



}
