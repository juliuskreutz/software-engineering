package de.uni_passau.fim.se2.expressions;

import de.uni_passau.fim.se2.visitors.Visitor;

/** Represents a division expression. */
public class Division extends BinaryExpression {

    public Division(final Expression pLeftHandSide, final Expression pRightHandSide) {
        super(pLeftHandSide, pRightHandSide);
    }

    @Override
    public void accept(final Visitor pVisitor) {
        pVisitor.visit(this);
    }
}
