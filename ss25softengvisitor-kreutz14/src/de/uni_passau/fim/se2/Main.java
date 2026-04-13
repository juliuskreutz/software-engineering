package de.uni_passau.fim.se2;

import de.uni_passau.fim.se2.expressions.Addition;
import de.uni_passau.fim.se2.expressions.Division;
import de.uni_passau.fim.se2.expressions.Expression;
import de.uni_passau.fim.se2.expressions.Literal;
import de.uni_passau.fim.se2.expressions.Multiplication;
import de.uni_passau.fim.se2.expressions.Subtraction;
import de.uni_passau.fim.se2.visitors.EvalVisitor;

/** Evaluates an expression term using an evaluation visitor. */
public class Main {

  public static void main(String[] args) {
    // create an expression, namely (((9 * (7 + 1)) / (3 * 2)) + (10 * (4 - 8))) = -28
    final Expression expression =
        new Addition(
            new Division(
                new Multiplication(new Literal(9), new Addition(new Literal(7), new Literal(1))),
                new Multiplication(new Literal(3), new Literal(2))),
            new Multiplication(new Literal(10), new Subtraction(new Literal(4), new Literal(8))));

    // create the evaluation visitor
    final EvalVisitor evalVisitor = new EvalVisitor();

    // evaluate the expression, the visitor holds the result, the visiting strategy is implemented
    // in the EvalVisitor
    expression.accept(evalVisitor);

    // and finally print the result
    System.out.printf("The result is: %d\n", evalVisitor.getResult());
  }
}
