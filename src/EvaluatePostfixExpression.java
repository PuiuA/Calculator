import java.util.Stack;

public class EvaluatePostfixExpression {
    public static Integer calculate(Stack<Integer> stack, String op) {
        System.out.println(stack);
        System.out.println("---------------6");
        Integer b = stack.pop();
        Integer a = stack.pop();
        return switch (op) {
            case "+" -> (a + b);
            case "-" -> (a - b);
            case "*" -> (a * b);
            case "/" -> (a/b);
            default -> 0;
        };
    }

    public static Integer calculatePostfixExpression(Stack<String> expression) {
        if(expression.isEmpty()){return 0;}
        Stack<Integer> valueStack = new Stack<>();
        System.out.println("CALCULATE");
        System.out.println(expression);
        System.out.println(valueStack);
        System.out.println("---------------1");
        for(int i = 0; i <= expression.size()-1; i++){
            System.out.println("e[" + i + "] = " + expression.elementAt(i));
            if(Character.isDigit(expression.elementAt(i).charAt(0))){
                System.out.println("---------------2");
                valueStack.push(Integer.valueOf(expression.elementAt(i)));
                while(Character.isDigit(Integer.parseInt(expression.elementAt(i)))){
                    i++;
                    valueStack.push(Integer.valueOf(expression.elementAt(i)));
                }
                System.out.println(valueStack);
                System.out.println("---------------3");
                continue;
            }
            System.out.println(valueStack);
            System.out.println("---------------4");
            if(!Character.isDigit(expression.elementAt(i).charAt(0))){
                System.out.println(valueStack);
                valueStack.push(calculate(valueStack, expression.elementAt(i)));
                System.out.println("---------------5");
            }
        }
        System.out.println(valueStack);
        return valueStack.pop();
    }
}
