package de.uni_passau.fim.se2.visitors;

import de.uni_passau.fim.se2.expressions.Addition;
import de.uni_passau.fim.se2.expressions.Brackets;
import de.uni_passau.fim.se2.expressions.Division;
import de.uni_passau.fim.se2.expressions.Expression;
import de.uni_passau.fim.se2.expressions.Literal;
import de.uni_passau.fim.se2.expressions.Multiplication;
import de.uni_passau.fim.se2.expressions.Subtraction;

/** A visitor for {Expression}s. */
public interface Visitor {

    /**
     * Handles {@link Expression}s.
     *
     * @param pExpression The expression to evaluate
     */
    void visit(final Expression pExpression);

    /**
     * Handles {@link Literal}s.
     *
     * @param pLiteralExpression The literal to evaluate
     */
    void visit(final Literal pLiteralExpression);

    /**
     * Handles {@link Brackets}.
     *
     * @param pBracketExpression The bracketed expression to evaluate
     */
    void visit(final Brackets pBracketExpression);

    /**
     * Handles {@link Addition} expressions.
     *
     * @param pAdditionExpression The addition expression to evaluate
     */
    void visit(final Addition pAdditionExpression);

    /**
     * Handles {@link Subtraction} expressions.
     *
     * @param pSubtractionExpression The subtraction expression to evaluate
     */
    void visit(final Subtraction pSubtractionExpression);

    /**
     * Handles {@link Multiplication} expressions.
     *
     * @param pMultiplicationExpression The multiplication expression to evaluate
     */
    void visit(final Multiplication pMultiplicationExpression);

    /**
     * Handles {@link Division} expressions.
     *
     * @param pDivisionExpression The division expression to evaluate.
     */
    void visit(final Division pDivisionExpression);
}
