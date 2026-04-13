package de.uni_passau.fim.se2.expressions;

import de.uni_passau.fim.se2.visitors.Visitor;

/** Represents a literal expression, which is an integer number. */
public class Literal implements Expression {

    private final int value;

    public Literal(final int pValue) {
        value = pValue;
    }

    public int getValue() {
        return value;
    }

    @Override
    public void accept(final Visitor pVisitor) {
        pVisitor.visit(this);
    }

    @Override
    public void acceptRecursive(final Visitor pVisitor) {
        pVisitor.visit(this);
    }
}
