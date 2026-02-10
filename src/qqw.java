import java.util.*;

public class qqw {
    public static void main(String[] args) {

        // 11. basic offer/peek/poll
        ArrayDeque<Integer> queue = new ArrayDeque<>();
        queue.offer(1);
        queue.offer(2);
        queue.offer(3);

        System.out.println("11) peek: " + queue.peek());
        while (!queue.isEmpty()) {
            System.out.println("11) poll: " + queue.poll());
        }


        // 12. stack behavior
        ArrayDeque<String> stack = new ArrayDeque<>();
        stack.push("one");
        stack.push("two");
        stack.push("three");

        while (!stack.isEmpty()) {
            System.out.println("12) pop: " + stack.pop());
        }


        // 13. add first/last
        ArrayDeque<Integer> deque13 = new ArrayDeque<>();
        deque13.addFirst(2);
        deque13.addFirst(1);
        deque13.addLast(3);
        deque13.addLast(4);

        System.out.println("13) order:");
        for (int n : deque13) {
            System.out.print(n + " ");
        }
        System.out.println();


        // 14. offer first/last return value
        ArrayDeque<Integer> deque14 = new ArrayDeque<>();
        boolean r1 = deque14.offerFirst(10);
        boolean r2 = deque14.offerLast(20);

        System.out.println("14) offerFirst result: " + r1);
        System.out.println("14) offerLast result: " + r2);
        System.out.println("14) deque: " + deque14);


        // 15. peek variants
        ArrayDeque<Integer> deque15 = new ArrayDeque<>();
        deque15.add(100);
        deque15.add(200);

        System.out.println("15) peek: " + deque15.peek());
        System.out.println("15) peekFirst: " + deque15.peekFirst());
        System.out.println("15) peekLast: " + deque15.peekLast());

        deque15.clear();
        System.out.println("15) empty peek: " + deque15.peek());


        // 16. poll variants
        ArrayDeque<Integer> deque16 = new ArrayDeque<>();
        deque16.add(1);
        deque16.add(2);
        deque16.add(3);

        System.out.println("16) pollFirst: " + deque16.pollFirst());
        System.out.println("16) pollLast: " + deque16.pollLast());
        System.out.println("16) poll: " + deque16.poll());


        // 17. remove first/last occurrence
        ArrayDeque<String> deque17 = new ArrayDeque<>();
        deque17.add("a");
        deque17.add("b");
        deque17.add("c");
        deque17.add("b");
        deque17.add("a");

        deque17.removeFirstOccurrence("b");
        System.out.println("17) after removeFirstOccurrence(b): " + deque17);

        deque17.removeLastOccurrence("a");
        System.out.println("17) after removeLastOccurrence(a): " + deque17);


        // 18. isEmpty & size
        ArrayDeque<Integer> deque18 = new ArrayDeque<>();
        System.out.println("18) size: " + deque18.size() + ", empty: " + deque18.isEmpty());

        deque18.add(5);
        System.out.println("18) size: " + deque18.size() + ", empty: " + deque18.isEmpty());

        deque18.remove();
        System.out.println("18) size: " + deque18.size() + ", empty: " + deque18.isEmpty());


        // 19. clear deque
        ArrayDeque<Integer> deque19 = new ArrayDeque<>();
        deque19.add(1);
        deque19.add(2);

        deque19.clear();
        System.out.println("19) peek after clear: " + deque19.peek());
        System.out.println("19) is empty: " + deque19.isEmpty());


        // 20. palindrome check (deque)
        String word = "level";
        ArrayDeque<Character> deque20 = new ArrayDeque<>();

        for (char c : word.toCharArray()) {
            deque20.add(c);
        }

        boolean isPalindrome = true;
        while (deque20.size() > 1) {
            if (!deque20.pollFirst().equals(deque20.pollLast())) {
                isPalindrome = false;
                break;
            }
        }

        System.out.println("20) palindrome (" + word + "): " + isPalindrome);
    }
}
