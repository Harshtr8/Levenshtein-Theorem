import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Levenshtein {

    // Task 1: Standard Levenshtein Distance (Equal Cost for Insert, Delete, Substitute)
    public static int editDistance(String s1, String s2) {
        int m = s1.length(), n = s2.length();
        int[][] dp = new int[m + 1][n + 1];

        for (int i = 0; i <= m; i++)
            dp[i][0] = i;
        for (int j = 0; j <= n; j++)
            dp[0][j] = j;

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1))
                    dp[i][j] = dp[i - 1][j - 1];
                else
                    dp[i][j] = 1 + Math.min(
                            dp[i - 1][j - 1],
                            Math.min(dp[i - 1][j],
                                     dp[i][j - 1])
                    );
            }
        }
        return dp[m][n];
    }

    // Task 2: Weighted Levenshtein Distance (Custom Costs for Insert, Delete, Substitute)
    public static int editDistance(String s1, String s2, int Ci, int Cd, int Cs) {
        int m = s1.length(), n = s2.length();
        int[][] dp = new int[m + 1][n + 1];

        for (int i = 0; i <= m; i++)
            dp[i][0] = i * Cd;
        for (int j = 0; j <= n; j++)
            dp[0][j] = j * Ci;

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1))
                    dp[i][j] = dp[i - 1][j - 1];
                else
                    dp[i][j] = Math.min(
                            dp[i - 1][j - 1] + Cs,
                            Math.min(dp[i - 1][j] + Cd,
                                     dp[i][j - 1] + Ci)
                    );
            }
        }
        return dp[m][n];
    }

    // Task 3: Dictionary-Based Suggestion Using Weighted Edit Distance
    public static List<String> suggestWords(String input, List<String> dictionary, int Ci, int Cd, int Cs) {
        List<String> suggestions = new ArrayList<>();
        int minDist = Integer.MAX_VALUE;

        for (String word : dictionary) {
            int dist = editDistance(input, word, Ci, Cd, Cs);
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
        System.out.println("kitten -> sitting: " + editDistance("kitten", "sitting"));
        System.out.println("flaw -> lawn: " + editDistance("flaw", "lawn"));
        System.out.println("algorithm -> logarithm: " + editDistance("algorithm", "logarithm"));

        System.out.println("\nTask 2: Weighted Edit Distance");
        System.out.println("kitten -> sitting (1,2,3): " + editDistance("kitten", "sitting", 1, 2, 3));
        System.out.println("flaw -> lawn (2,2,1): " + editDistance("flaw", "lawn", 2, 2, 1));
        System.out.println("algorithm -> logarithm (1,3,2): " + editDistance("algorithm", "logarithm", 1, 3, 2));

        System.out.println("\nTask 3: Dictionary Suggestion");
        List<String> dictionary = Arrays.asList("cred", "bet", "shat", "that", "brad", "cart", "brat", "card");
        List<String> suggestions = suggestWords("dat", dictionary, 1, 1, 1);
        System.out.println("Suggestions for 'dat': " + suggestions);
    }
}
