package de.uni_passau.fim.se2.se.refactoring;

import java.util.List;

public class SportsCourse extends AbstractCourse {
    private static final double DISCOUNT_FACTOR = 0.8;

    public SportsCourse(String name, List<Participant> participants) {
        super(name, participants);
    }

    public double getCourseFee() {
        return ((double) 1000 / getNumberOfParticipants() * DISCOUNT_FACTOR);
    }
}
