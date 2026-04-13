package de.uni_passau.fim.se2.se.refactoring;

import java.util.List;

public interface Course {
    String getName();

    List<Participant> getParticipants();

    int getNumberOfParticipants();

    double getCourseFee();

    void addParticipant(Participant participant);

    void removeParticipant(Participant participant);
}
