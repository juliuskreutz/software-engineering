package de.uni_passau.fim.se2.expressions;

import de.uni_passau.fim.se2.visitors.Visitor;

/** Represents a binary {@link Expression}. */
public abstract class BinaryExpression implements Expression {

    private final Expression leftHandSide;
    private final Expression rightHandSide;

    BinaryExpression(final Expression pLeftHandSide, final Expression pRightHandSide) {
        leftHandSide = pLeftHandSide;
        rightHandSide = pRightHandSide;
    }

    public Expression getLeftHandSide() {
        return leftHandSide;
    }

    public Expression getRightHandSide() {
        return rightHandSide;
    }

    @Override
    public void acceptRecursive(final Visitor pVisitor) {
        leftHandSide.acceptRecursive(pVisitor);
        pVisitor.visit(this);
        rightHandSide.acceptRecursive(pVisitor);
    }
}
