package Question5;
import java.util.*;

public class CodeQ5 {
    static class Card implements Comparable<Card> {
        int value;
        int category;

        public Card(int value, int category) {
            this.value = value;
            this.category = category;
        }

        @Override
        public int compareTo(Card other) {
            if (this.category != other.category) {
                return Integer.compare(this.category, other.category);
            }
            return Integer.compare(this.value, other.value);
        }

        @Override
        public String toString() {
            return value + "," + category;
        }
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        List<List<Card>> hands = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            hands.add(new ArrayList<>());
            if (!scan.hasNextLine()) return;
            String line = scan.nextLine().trim();
            String[] parts = line.split("\\s+");
            
            for (String p : parts) {
                if (p.isEmpty()) continue;
                String[] vc = p.split(",");
                int val = Integer.parseInt(vc[0]);
                int cat = Integer.parseInt(vc[1]);
                hands.get(i).add(new Card(val, cat));
            }
            Collections.sort(hands.get(i));
        }

        int startPlayer = scan.nextInt();

        Stack<Card> gameStack = new Stack<>();
        int currentPlayer = startPlayer - 1;
        int consecutivePasses = 0;
        
        int currentCategory = -1;
        int currentValue = -1;
        
        int winner = -1;


        while (true) {
            if (consecutivePasses == 3) {
                currentCategory = -1;
                currentValue = -1;
                consecutivePasses = 0;
            }

            if (currentCategory == -1) {
                Card playCard = hands.get(currentPlayer).remove(0);
                gameStack.push(playCard);
                currentCategory = playCard.category;
                currentValue = playCard.value;
                consecutivePasses = 0;
                
                if (hands.get(currentPlayer).isEmpty()) {
                    winner = currentPlayer + 1;
                    break;
                }
            } else {
                Card playCard = null;
                for (int i = 0; i < hands.get(currentPlayer).size(); i++) {
                    Card c = hands.get(currentPlayer).get(i);
                    if (c.category == currentCategory && c.value > currentValue) {
                        playCard = c;
                        hands.get(currentPlayer).remove(i);
                        break;
                    }
                }

                if (playCard != null) {
                    gameStack.push(playCard);
                    currentValue = playCard.value;
                    consecutivePasses = 0;
                    
                    if (hands.get(currentPlayer).isEmpty()) {
                        winner = currentPlayer + 1;
                        break;
                    }
                } else {
                    consecutivePasses++;
                }
            }
            currentPlayer = (currentPlayer + 1) % 4;
        }
        
        System.out.println();
        System.out.println(winner);
        while (!gameStack.isEmpty()) {
            System.out.println(gameStack.pop().toString());
        }

        scan.close();
    }
}