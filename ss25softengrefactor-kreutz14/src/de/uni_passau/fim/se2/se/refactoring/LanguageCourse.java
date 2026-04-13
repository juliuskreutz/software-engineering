package de.uni_passau.fim.se2.se.refactoring;

import java.util.List;

public class LanguageCourse extends AbstractCourse {
    public LanguageCourse(String name, List<Participant> participants) {
        super(name, participants);
    }

    public double getCourseFee() {
        return (double) 1000 / getNumberOfParticipants();
    }
}
