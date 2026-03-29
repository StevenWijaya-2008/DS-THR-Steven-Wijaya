package Question1;
import java.util.*;

public class CodeQ1 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        if (!scan.hasNextInt()){
            scan.close();
            return;
        } 

        int n = scan.nextInt();
        int t = scan.nextInt();
        
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = scan.nextInt();
        }
        
        Arrays.sort(arr);
        
        List<Integer> leftSide = new ArrayList<>();
        for (int x : arr) {
            leftSide.add(x);
        }
        
        List<String> actions = new ArrayList<>();
        int currentTime = 0;
        
        if (n == 1) {
            if (arr[0] <= t) {
                actions.add(arr[0] + " ->");
                leftSide.clear();
            }
        } 

        else if (n > 1) {
            int f1 = arr[0];
            int f2 = arr[1];
            
            Stack<Integer> slowStack = new Stack<>();
            for (int i = 2; i < n; i++) {
                slowStack.push(arr[i]);
            }
            
            while (slowStack.size() >= 2) {
                int s1 = slowStack.pop();
                int s2 = slowStack.pop();
                
                int costA = f2 + f1 + s1 + f2;
                int costB = s1 + f1 + s2 + f1;
                
                if (costA <= costB) {
                    if (currentTime + f2 > t) break;
                    currentTime += f2; actions.add(f1 + " " + f2 + " ->");
                    leftSide.remove((Integer) f1); leftSide.remove((Integer) f2);
                    
                    if (currentTime + f1 > t) break;
                    currentTime += f1; actions.add(f1 + " <-");
                    leftSide.add(f1); Collections.sort(leftSide);
                    
                    if (currentTime + s1 > t) break;
                    currentTime += s1; actions.add(s2 + " " + s1 + " ->");
                    leftSide.remove((Integer) s1); leftSide.remove((Integer) s2);
                    
                    if (currentTime + f2 > t) break;
                    currentTime += f2; actions.add(f2 + " <-");
                    leftSide.add(f2); Collections.sort(leftSide);
                } 
                
                else {
                    if (currentTime + s1 > t) break;
                    currentTime += s1; actions.add(f1 + " " + s1 + " ->");
                    leftSide.remove((Integer) f1); leftSide.remove((Integer) s1);
                    
                    if (currentTime + f1 > t) break;
                    currentTime += f1; actions.add(f1 + " <-");
                    leftSide.add(f1); Collections.sort(leftSide);
                    
                    if (currentTime + s2 > t) break;
                    currentTime += s2; actions.add(f1 + " " + s2 + " ->");
                    leftSide.remove((Integer) f1); leftSide.remove((Integer) s2);
                    
                    if (currentTime + f1 > t) break;
                    currentTime += f1; actions.add(f1 + " <-");
                    leftSide.add(f1); Collections.sort(leftSide);
                }
            }
            
            if (slowStack.size() == 1) {
                int s1 = slowStack.pop();
                if (currentTime + s1 <= t && leftSide.contains(s1)) {
                    currentTime += s1; actions.add(f1 + " " + s1 + " ->");
                    leftSide.remove((Integer) f1); leftSide.remove((Integer) s1);
                    
                    if (currentTime + f1 <= t) {
                        currentTime += f1; actions.add(f1 + " <-");
                        leftSide.add(f1); Collections.sort(leftSide);
                        
                        if (currentTime + f2 <= t && leftSide.contains(f2)) {
                            currentTime += f2; actions.add(f1 + " " + f2 + " ->");
                            leftSide.remove((Integer) f1); leftSide.remove((Integer) f2);
                        }
                    }
                }
            } 

            else if (slowStack.isEmpty() && leftSide.size() == 2) {
                if (currentTime + f2 <= t) {
                    currentTime += f2; actions.add(f1 + " " + f2 + " ->");
                    leftSide.remove((Integer) f1); leftSide.remove((Integer) f2);
                }
            }
        }
        

        for (String action : actions) {
            System.out.println(action);
        }
        

        if (!leftSide.isEmpty()) {
            System.out.println("Non-survivors: " + leftSide.toString());
        }
        
        scan.close();
    }
}