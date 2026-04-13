package de.uni_passau.fim.se2.se.refactoring;

import java.util.Collections;
import java.util.List;

public abstract class AbstractCourse implements Course {
    protected String name;
    protected List<Participant> participants;

    public AbstractCourse(String name, List<Participant> participants) {
        this.name = name;
        this.participants = participants;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public List<Participant> getParticipants() {
        return Collections.unmodifiableList(participants);
    }

    @Override
    public int getNumberOfParticipants() {
        return participants.size();
    }

    @Override
    public void addParticipant(Participant participant) {
        participants.add(participant);
    }

    @Override
    public void removeParticipant(Participant participant) {
        participants.remove(participant);
    }
}
