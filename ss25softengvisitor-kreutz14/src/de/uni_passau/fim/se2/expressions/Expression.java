package de.uni_passau.fim.se2.expressions;

import de.uni_passau.fim.se2.visitors.Visitor;

/** Defines an expression. */
public interface Expression {

    /**
     * Accepts a {@link Visitor}.
     *
     * @param pVisitor The visitor to accept
     */
    void accept(final Visitor pVisitor);

    /**
     * Accepts a {@link Visitor} in a recursive way.
     *
     * <p>The implementation needs to take care of the recursive calls.
     *
     * @param pVisitor The visitor to accept
     */
    void acceptRecursive(final Visitor pVisitor);
}
