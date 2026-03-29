package Question3;
import java.util.*;

public class CodeQ3 {
    static class Borrower {
        String name;
        String room;
        int priority;
        int id; 

        public Borrower(String name, String room, int id) {
            this.name = name;
            this.room = room;
            this.id = id;
        }
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        if (!scan.hasNextInt()) {
            scan.close();
            return;
        }

        int n = scan.nextInt();
        scan.nextLine(); 


        Queue<String> roomQueue = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            roomQueue.add(scan.next());
        }

        Queue<Borrower> borrowerQueue = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            String name = scan.next();
            String room = scan.next();
            borrowerQueue.add(new Borrower(name, room, i));
        }

        List<Borrower> allBorrowers = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            int priority = scan.nextInt();
            Borrower b = borrowerQueue.poll();
            b.priority = priority;
            allBorrowers.add(b);
        }

        List<Borrower> finalSortedList = new ArrayList<>();


        while (!roomQueue.isEmpty()) {
            String currentRoom = roomQueue.poll(); 

            List<Borrower> roomBorrowers = new ArrayList<>();
            for (Borrower b : allBorrowers) {
                if (b.room.equals(currentRoom)) {
                    roomBorrowers.add(b);
                }
            }

            roomBorrowers.sort((b1, b2) -> {
                if (b1.priority != b2.priority) {
                    return Integer.compare(b1.priority, b2.priority);
                }
                return Integer.compare(b1.id, b2.id);
            });

            finalSortedList.addAll(roomBorrowers);
        }

        Stack<String> outputStack = new Stack<>();
        
        for (int i = finalSortedList.size() - 1; i >= 0; i--) {
            Borrower b = finalSortedList.get(i);
            outputStack.push(b.name + " | " + b.room);
        }

        while (!outputStack.isEmpty()) {
            System.out.println(outputStack.pop());
        }

        scan.close();
    }
}