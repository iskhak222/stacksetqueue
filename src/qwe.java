import java.util.*;

public class qwe {
    public static void main(String[] args) {

        // 1. unique integers
        List<Integer> numbers = Arrays.asList(1, 2, 2, 3, 4, 4, 4, 5);
        HashSet<Integer> uniqueNumbers = new HashSet<>(numbers);
        System.out.println("1) unique integers: " + uniqueNumbers);


        // 2. check membership
        HashSet<String> allowedUsers = new HashSet<>();
        allowedUsers.add("admin");
        allowedUsers.add("user");
        allowedUsers.add("guest");

        System.out.println("2) check membership (admin): " + isAllowed("admin", allowedUsers));
        System.out.println("2) check membership (root): " + isAllowed("root", allowedUsers));


        // 3. set size & emptiness
        HashSet<Integer> setSizeTest = new HashSet<>();
        setSizeTest.add(10);
        setSizeTest.add(20);
        setSizeTest.add(30);

        System.out.println("3) size before clear: " + setSizeTest.size());
        setSizeTest.clear();
        System.out.println("3) is empty after clear: " + setSizeTest.isEmpty());


        // 4. remove elements
        HashSet<String> names = new HashSet<>();
        names.add("alex");
        names.add("bob");
        names.add("john");
        names.add("max");
        names.add("nick");

        boolean removed = names.remove("john");
        System.out.println("4) removed john: " + removed);
        System.out.println("4) result set: " + names);


        // 5. bulk add (addAll)
        HashSet<Integer> set1 = new HashSet<>();
        set1.add(1);
        set1.add(2);

        HashSet<Integer> set2 = new HashSet<>();
        set2.add(3);
        set2.add(4);

        set1.addAll(set2);
        System.out.println("5) addAll result: " + set1);


        // 6. bulk remove (removeAll)
        HashSet<Integer> setA = new HashSet<>(Arrays.asList(1, 2, 3, 4, 5));
        HashSet<Integer> setB = new HashSet<>(Arrays.asList(3, 4));

        setA.removeAll(setB);
        System.out.println("6) removeAll result: " + setA);


        // 7. retain common (retainAll)
        HashSet<Integer> setX = new HashSet<>(Arrays.asList(1, 2, 3, 4));
        HashSet<Integer> setY = new HashSet<>(Arrays.asList(3, 4, 5, 6));

        setX.retainAll(setY);
        System.out.println("7) retainAll result: " + setX);


        // 8. contains all (containsAll)
        HashSet<String> setAStrings = new HashSet<>(Arrays.asList("a", "b", "c"));
        HashSet<String> setBStrings = new HashSet<>(Arrays.asList("a", "b"));

        if (setAStrings.containsAll(setBStrings)) {
            System.out.println("8) setA contains all elements of setB");
        } else {
            System.out.println("8) setA does not contain all elements of setB");
        }


        // 9. deduplicate words
        String sentence = "java is easy and java is powerful";
        String[] words = sentence.split(" ");

        HashSet<String> uniqueWords = new HashSet<>(Arrays.asList(words));
        System.out.println("9) unique words: " + uniqueWords);


        // 10. case-insensitive unique words
        String[] mixedCaseWords = {"Apple", "apple", "APPLE", "Banana", "BANANA"};

        HashSet<String> normalizedWords = new HashSet<>();
        for (String word : mixedCaseWords) {
            normalizedWords.add(word.toLowerCase());
        }

        System.out.println("10) case-insensitive unique words: " + normalizedWords);
    }


    // method for task 2
    static boolean isAllowed(String name, HashSet<String> allowedUsers) {
        return allowedUsers.contains(name);
    }
}
