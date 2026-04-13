package de.uni_passau.fim.se2.visitors;

import de.uni_passau.fim.se2.expressions.Addition;
import de.uni_passau.fim.se2.expressions.Brackets;
import de.uni_passau.fim.se2.expressions.Division;
import de.uni_passau.fim.se2.expressions.Expression;
import de.uni_passau.fim.se2.expressions.Literal;
import de.uni_passau.fim.se2.expressions.Multiplication;
import de.uni_passau.fim.se2.expressions.Subtraction;

public class CountVisitor implements Visitor {

    private int result = 0;

    public int getResult() {
        return result;
    }
    
    @Override
    public void visit(Expression pExpression) {
        pExpression.accept(this);
    }

    @Override
    public void visit(Literal pLiteralExpression) {
    }

    @Override
    public void visit(Brackets pBracketExpression) {
        visit(pBracketExpression.getExpression());
    }

    @Override
    public void visit(Addition pAdditionExpression) {
        result++;

        visit(pAdditionExpression.getLeftHandSide());
        visit(pAdditionExpression.getRightHandSide());
    }

    @Override
    public void visit(Subtraction pSubtractionExpression) {
        result++;

        visit(pSubtractionExpression.getLeftHandSide());
        visit(pSubtractionExpression.getRightHandSide());
    }

    @Override
    public void visit(Multiplication pMultiplicationExpression) {
        result++;

        visit(pMultiplicationExpression.getLeftHandSide());
        visit(pMultiplicationExpression.getRightHandSide());
    }

    @Override
    public void visit(Division pDivisionExpression) {
        result++;

        visit(pDivisionExpression.getLeftHandSide());
        visit(pDivisionExpression.getRightHandSide());
    }
}
