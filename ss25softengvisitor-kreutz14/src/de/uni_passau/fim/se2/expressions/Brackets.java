package de.uni_passau.fim.se2.expressions;

import de.uni_passau.fim.se2.visitors.Visitor;

/** Represents an expression surrounded by brackets. */
public class Brackets implements Expression {

    private final Expression expression;

    public Brackets(final Expression pExpression) {
        expression = pExpression;
    }

    public Expression getExpression() {
        return expression;
    }

    @Override
    public void accept(final Visitor pVisitor) {
        pVisitor.visit(this);
    }

    @Override
    public void acceptRecursive(final Visitor pVisitor) {
        expression.acceptRecursive(pVisitor);
        pVisitor.visit(this);
    }
}
