package Question2;

import java.util.*;

public class CodeQ2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        int n = scan.nextInt();
        scan.nextLine();
        
        String[] group1 = scan.nextLine().split(" ");
        String[] group2 = scan.nextLine().split(" ");
        scan.close();
        
        Stack<String> stack = new Stack<>();
        Queue<String> queue = new LinkedList<>();
        
        for (String s : group1) {
            stack.push(s);
        }
        
        for (String s : group2) {
            queue.add(s);
        }
        
        Stack<Integer> evalStack = new Stack<>();
        
        for (int i = 0; i < n; i++) {
            String sToken = stack.pop();
            processToken(sToken, evalStack);
            
            String qToken = queue.poll();
            processToken(qToken, evalStack);
        }
        
        StringBuilder finalAnswer = new StringBuilder();
        for (int num : evalStack) {
            finalAnswer.append(num);
        }
        
        System.out.println(finalAnswer.toString());
    }
    
    private static void processToken(String token, Stack<Integer> evalStack) {
        if (token.equals("+")) {
            int a = evalStack.pop();
            int b = evalStack.pop();
            evalStack.push(b + a);
        } 
        else if (token.equals("-")) {
            int a = evalStack.pop();
            int b = evalStack.pop();
            evalStack.push(b - a);
        } 
        else if (token.equals("*")) {
            int a = evalStack.pop();
            int b = evalStack.pop();
            evalStack.push(b * a);
        } 
        else if (token.equals("/")) {
            int a = evalStack.pop();
            int b = evalStack.pop();
            evalStack.push(b / a);
        } else {
            evalStack.push(Integer.parseInt(token));
        }
    }
}