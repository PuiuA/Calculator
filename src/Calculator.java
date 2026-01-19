import java.util.Stack;

public class Calculator {
    public String expression;
    public Calculator(String expression) {
        this.expression = expression;
    }

    public Integer calculate(){
        System.out.println("Arithmetic expression");
        System.out.println(PostfixExpression.transform(expression));
        System.out.println(EvaluatePostfixExpression.calculatePostfixExpression(PostfixExpression.transform(expression)));
        return 0;
    }

}
