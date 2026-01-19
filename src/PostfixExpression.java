import java.util.HashMap;
import java.util.Stack;

public class PostfixExpression {
    private static final HashMap<Character, Integer> operators = new HashMap<>();
    static {
        operators.put('(', 0);
        operators.put('+', 1);
        operators.put('-', 1);
        operators.put('*', 2);
        operators.put('/', 2);
    }
    public static Stack<String> transform(String infixExpression){
        Stack<Character> operatorStack = new Stack<>();
        Stack<String> valuesStack = new Stack<>();
        char[] e = infixExpression.toCharArray();
        System.out.println(operatorStack);
        System.out.println(valuesStack);
        System.out.println("------------1");
        for(int i = 0; i < e.length; i++){
            System.out.println("e["+i+"]="+e[i]);
                if(e[i]==' '){continue;}
            if(Character.isDigit(e[i])) {
                    StringBuilder number = new StringBuilder();
                    number.append(e[i]);
                    while( i!=e.length-1 && Character.isDigit(e[i+1])){
                        i++;
                        number.append(e[i]);
                    }
                    valuesStack.push(number.toString());
                System.out.println(operatorStack);
                System.out.println(valuesStack);
                System.out.println("------------2");
                    continue;
                }if(e[i]=='('){
                operatorStack.push(e[i]);
                System.out.println(operatorStack);
                System.out.println(valuesStack);
                System.out.println("------------3");
                    continue;
                }
                if(e[i]==')'){
                    System.out.println(operatorStack);
                    System.out.println("------------3");
                    while(operatorStack.peek()!='('){
                        valuesStack.push(operatorStack.pop().toString());
                    }
                    operatorStack.pop();
                    System.out.println(operatorStack);
                    System.out.println(valuesStack);
                    System.out.println("------------4");
                    continue;
                }
                if(!Character.isDigit(e[i])){
                    System.out.println(operatorStack);
                    System.out.println(valuesStack);
                    System.out.println("------------5");

                    if (!operatorStack.isEmpty()){
                        System.out.println(operatorStack.peek());
                   while (!operatorStack.isEmpty() && operators.get(operatorStack.peek())>=operators.get(e[i])){
                       valuesStack.push(operatorStack.pop().toString());
                   }}
                   operatorStack.push(e[i]);
                    System.out.println(operatorStack);
                    System.out.println(valuesStack);
                    System.out.println("------------6");
                }
            }
        while(!operatorStack.isEmpty()){
            valuesStack.push(operatorStack.pop().toString());
        }
        System.out.println(valuesStack);
            return valuesStack;
    }
}
