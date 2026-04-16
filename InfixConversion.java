import java.util.Stack;

public class InfixConversion {
public static void main(String[] args) {

String infix = "(A+B)*C";  
    Stack<Character> stack = new Stack<>();  
    String postfix = "";  

    // --- INFIX TO POSTFIX ---  
    for (int i = 0; i < infix.length(); i++) {  
        char ch = infix.charAt(i);  

        // if operand  
        if (Character.isLetterOrDigit(ch)) {  
            postfix += ch;  
        }  
        // if (  
        else if (ch == '(') {  
            stack.push(ch);  
        }  
        // if )  
        else if (ch == ')') {  
            while (stack.peek() != '(') {  
                postfix += stack.pop();  
            }  
            stack.pop(); // remove '('  
        }  
        // operator  
        else {  
            while (!stack.isEmpty() && priority(ch) <= priority(stack.peek())) {  
                postfix += stack.pop();  
            }  
            stack.push(ch);  
        }  
    }  

    while (!stack.isEmpty()) {  
        postfix += stack.pop();  
    }  

    // --- INFIX TO PREFIX ---  
    String reversed = new StringBuilder(infix).reverse().toString();  
    String modified = "";  

    // swap brackets  
    for (int i = 0; i < reversed.length(); i++) {  
        char ch = reversed.charAt(i);  
        if (ch == '(')  
            modified += ')';  
        else if (ch == ')')  
            modified += '(';  
        else  
            modified += ch;  
    }  

    // reuse stack  
    stack.clear();  
    String tempPostfix = "";  

    for (int i = 0; i < modified.length(); i++) {  
        char ch = modified.charAt(i);  

        if (Character.isLetterOrDigit(ch)) {  
            tempPostfix += ch;  
        }  
        else if (ch == '(') {  
            stack.push(ch);  
        }  
        else if (ch == ')') {  
            while (stack.peek() != '(') {  
                tempPostfix += stack.pop();  
            }  
            stack.pop();  
        }  
        else {  
            while (!stack.isEmpty() && priority(ch) <= priority(stack.peek())) {  
                tempPostfix += stack.pop();  
            }  
            stack.push(ch);  
        }  
    }  

    while (!stack.isEmpty()) {  
        tempPostfix += stack.pop();  
    }  

    String prefix = new StringBuilder(tempPostfix).reverse().toString();  

    // OUTPUT  
    System.out.println("Infix   : " + infix);  
    System.out.println("Postfix : " + postfix);  
    System.out.println("Prefix  : " + prefix);  
}  

// simple priority function  
public static int priority(char op) {  
    if (op == '+' || op == '-') return 1;  
    if (op == '*' || op == '/') return 2;  
    if (op == '^') return 3;  
    return 0;  
}

}