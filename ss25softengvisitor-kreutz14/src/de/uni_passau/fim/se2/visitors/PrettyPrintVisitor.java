package de.uni_passau.fim.se2.visitors;

import de.uni_passau.fim.se2.expressions.Addition;
import de.uni_passau.fim.se2.expressions.Brackets;
import de.uni_passau.fim.se2.expressions.Division;
import de.uni_passau.fim.se2.expressions.Expression;
import de.uni_passau.fim.se2.expressions.Literal;
import de.uni_passau.fim.se2.expressions.Multiplication;
import de.uni_passau.fim.se2.expressions.Subtraction;

public class PrettyPrintVisitor implements Visitor {
  @Override
  public void visit(Expression pExpression) {
    pExpression.accept(this);
  }

  @Override
  public void visit(Literal pLiteralExpression) {
    System.out.print(pLiteralExpression.getValue());
  }

  @Override
  public void visit(Brackets pBracketExpression) {
    System.out.print('(');
    visit(pBracketExpression.getExpression());
    System.out.print(')');
  }

  @Override
  public void visit(Addition pAdditionExpression) {
    System.out.print('(');
    visit(pAdditionExpression.getLeftHandSide());
    System.out.print(" + ");
    visit(pAdditionExpression.getRightHandSide());
    System.out.print(')');
  }

  @Override
  public void visit(Subtraction pSubtractionExpression) {
    System.out.print('(');
    visit(pSubtractionExpression.getLeftHandSide());
    System.out.print(" - ");
    visit(pSubtractionExpression.getRightHandSide());
    System.out.print(')');
  }

  @Override
  public void visit(Multiplication pMultiplicationExpression) {
    System.out.print('(');
    visit(pMultiplicationExpression.getLeftHandSide());
    System.out.print(" * ");
    visit(pMultiplicationExpression.getRightHandSide());
    System.out.print(')');
  }

  @Override
  public void visit(Division pDivisionExpression) {
    System.out.print('(');
    visit(pDivisionExpression.getLeftHandSide());
    System.out.print(" / ");
    visit(pDivisionExpression.getRightHandSide());
    System.out.print(')');
  }
}
