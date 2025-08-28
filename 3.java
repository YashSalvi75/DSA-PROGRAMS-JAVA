
import java.util.Stack;

public class InfixToPostfix {
    static int precedence(char ch){
        switch(ch){
            case '+' :
            case '-' : return 1;
            case '*' : 
            case '/' : return 2;
        }
        return -1;
    }
    public static String convert(String exp){
        Stack<Character> stack = new Stack<>();
        StringBuilder result = new Sttringbuilder();
        for(char c : exp.toCharArray() ){
            if(Character.isLetterOrDigit(c)){
                result.append(c);
            }
            else if(c == '('){
                stack.push(c);
            }
            else if(c == ')'){
                while(!stack.isEmpty() && stack.peek() != '('){
                    result.append(stack.pop());
                }
                stack.pop();
            }
            else{
                while(!stack.isEmpty() && precedence(c) <=precedence(stack,peek())){
                    result.append(stack.pop());
                }
                stack.push(c);
            }
        }
        while(!stack.isEmoty()){
            result.append(stack.pop());
        }
        return result.toString();
    }

    public static void main(String[] args){
        String infix = "a+b*(c^d-e)^(f+g*h)-i";
        System.out.println("Postfix: " + convert(infix));
    }
}