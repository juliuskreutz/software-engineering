package de.uni_passau.fim.se2.visitors;

import de.uni_passau.fim.se2.expressions.Addition;
import de.uni_passau.fim.se2.expressions.Brackets;
import de.uni_passau.fim.se2.expressions.Division;
import de.uni_passau.fim.se2.expressions.Expression;
import de.uni_passau.fim.se2.expressions.Literal;
import de.uni_passau.fim.se2.expressions.Multiplication;
import de.uni_passau.fim.se2.expressions.Subtraction;

/** A visitor evaluating the value of an expression tree. */
public class EvalVisitor implements Visitor {

    private int result = 0;

    /**
     * Returns the computed result.
     *
     * @return The computed result
     */
    public int getResult() {
        return result;
    }

    @Override
    public void visit(Expression pExpression) {
        pExpression.accept(this);
    }

    @Override
    public void visit(Literal pLiteralExpression) {
        result = pLiteralExpression.getValue();
    }

    @Override
    public void visit(Brackets pBracketExpression) {
        visit(pBracketExpression.getExpression());
    }

    @Override
    public void visit(Addition pAdditionExpression) {
        visit(pAdditionExpression.getLeftHandSide());
        final int result1 = result;

        visit(pAdditionExpression.getRightHandSide());
        final int result2 = result;

        result = result1 + result2;
    }

    @Override
    public void visit(Subtraction pSubtractionExpression) {
        visit(pSubtractionExpression.getLeftHandSide());
        final int result1 = result;

        visit(pSubtractionExpression.getRightHandSide());
        final int result2 = result;

        result = result1 - result2;
    }

    @Override
    public void visit(Multiplication pMultiplicationExpression) {
        visit(pMultiplicationExpression.getLeftHandSide());
        final int result1 = result;

        visit(pMultiplicationExpression.getRightHandSide());
        final int result2 = result;

        result = result1 * result2;
    }

    @Override
    public void visit(Division pDivisionExpression) {
        visit(pDivisionExpression.getLeftHandSide());
        final int result1 = result;

        visit(pDivisionExpression.getRightHandSide());
        final int result2 = result;

        result = result1 / result2;
    }
}
