import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class OptimisedLevenshtein {

    public static int editDistanceOptimized(String s1, String s2) {
        int m = s1.length(), n = s2.length();
        int[] prev = new int[n + 1];
        int[] curr = new int[n + 1];

        for (int j = 0; j <= n; j++) {
            prev[j] = j;
        }

        for (int i = 1; i <= m; i++) {
            curr[0] = i;
            for (int j = 1; j <= n; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    curr[j] = prev[j - 1];
                } else {
                    curr[j] = 1 + Math.min(prev[j - 1],
                            Math.min(prev[j],
                                    curr[j - 1]));
                }
            }
            int[] temp = prev;
            prev = curr;
            curr = temp;
        }

        return prev[n];
    }

    public static int editDistanceOptimized(String s1, String s2, int Ci, int Cd, int Cs) {
        int m = s1.length(), n = s2.length();
        int[] prev = new int[n + 1];
        int[] curr = new int[n + 1];

        for (int j = 0; j <= n; j++) {
            prev[j] = j * Ci;
        }

        for (int i = 1; i <= m; i++) {
            curr[0] = i * Cd;
            for (int j = 1; j <= n; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    curr[j] = prev[j - 1];
                } else {
                    curr[j] = Math.min(
                            prev[j - 1] + Cs,
                            Math.min(
                                    prev[j] + Cd,
                                    curr[j - 1] + Ci));
                }
            }
            int[] temp = prev;
            prev = curr;
            curr = temp;
        }

        return prev[n];
    }

    public static List<String> suggestWordsOptimized(String input, List<String> dictionary, int Ci, int Cd, int Cs) {
        List<String> suggestions = new ArrayList<>();
        int minDist = Integer.MAX_VALUE;

        for (String word : dictionary) {
            int dist = editDistanceOptimized(input, word, Ci, Cd, Cs);
            if (dist < minDist) {
                suggestions.clear();
                suggestions.add(word);
                minDist = dist;
            } else if (dist == minDist) {
                suggestions.add(word);
            }
        }
        return suggestions;
    }

    public static void main(String[] args) {
        System.out.println("Task 1: Standard Levenshtein Distance");
        System.out.println("kitten -> sitting: " + editDistanceOptimized("kitten", "sitting"));
        System.out.println("flaw -> lawn: " + editDistanceOptimized("flaw", "lawn"));
        System.out.println("algorithm -> logarithm: " + editDistanceOptimized("algorithm", "logarithm"));

        System.out.println("\nTask 2: Weighted Edit Distance");
        System.out.println("kitten -> sitting (1,2,3): " + editDistanceOptimized("kitten", "sitting", 1, 2, 3));
        System.out.println("flaw -> lawn (2,2,1): " + editDistanceOptimized("flaw", "lawn", 2, 2, 1));
        System.out.println("algorithm -> logarithm (1,3,2): " + editDistanceOptimized("algorithm", "logarithm", 1, 3, 2));

        System.out.println("\nTask 3: Dictionary Suggestion");
        List<String> dictionary = Arrays.asList("cred", "bet", "shat", "that", "brad", "cart", "brat", "card");
        List<String> suggestions = suggestWordsOptimized("dat", dictionary, 1, 1, 1);
        System.out.println("Suggestions for 'dat': " + suggestions);
    }
}
