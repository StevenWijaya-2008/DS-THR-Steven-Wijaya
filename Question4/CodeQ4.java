package Question4;
import java.util.*;

public class CodeQ4 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        if (!scan.hasNextLine()) {
            scan.close();
            return;
        }
        
        String line = scan.nextLine().trim();
        if (line.isEmpty()) {
            scan.close();
            return;
        }

        String[] cards = line.split("\\s+");
        
        List<Stack<String>> allStacks = new ArrayList<>();

        for (String card : cards) {
            boolean isPlaced = false;

            for (Stack<String> currentStack : allStacks) {
                if (!currentStack.contains(card)) {
                    currentStack.push(card);
                    isPlaced = true;
                    break;
                }
            }

            if (!isPlaced) {
                Stack<String> newStack = new Stack<>();
                newStack.push(card);
                allStacks.add(newStack);
            }
        }
        
        System.out.println();

        for (Stack<String> stack : allStacks) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < stack.size(); i++) {
                sb.append(stack.get(i));
                if (i < stack.size() - 1) {
                    sb.append(" ");
                }
            }
            System.out.println(sb.toString());
        }

        scan.close();
    }
}
