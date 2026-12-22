
import java.util.*;

class Solution {
    public boolean possiblyEquals(String s1, String s2) {
        return dfs(s1, s2, 0, 0, 0, new HashSet<>());
    }

    private boolean dfs(String s1, String s2, int i, int j,
                        int diff, Set<String> visited) {

        String key = i + "," + j + "," + diff;

        if (visited.contains(key)) {
            return false;
        }

        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        visited.add(key);

        // Process digits in s1
        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {
            int num = 0;

            for (int x = i; x < s1.length() &&
                 x < i + 3 && Character.isDigit(s1.charAt(x)); x++) {

                num = num * 10 + (s1.charAt(x) - '0');

                if (dfs(s1, s2, x + 1, j, diff + num, visited)) {
                    return true;
                }
            }
        }

        // Process digits in s2
        if (j < s2.length() && Character.isDigit(s2.charAt(j))) {
            int num = 0;

            for (int x = j; x < s2.length() &&
                 x < j + 3 && Character.isDigit(s2.charAt(x)); x++) {

                num = num * 10 + (s2.charAt(x) - '0');

                if (dfs(s1, s2, i, x + 1, diff - num, visited)) {
                    return true;
                }
            }
        }

        // Match letters when diff is zero
        if (diff == 0 && i < s1.length() && j < s2.length()
                && Character.isLetter(s1.charAt(i))
                && Character.isLetter(s2.charAt(j))) {

            if (s1.charAt(i) == s2.charAt(j)) {
                if (dfs(s1, s2, i + 1, j + 1, 0, visited)) {
                    return true;
                }
            }
        }

        // Extra unmatched characters from s1
        if (diff > 0 && j < s2.length()
                && Character.isLetter(s2.charAt(j))) {

            if (dfs(s1, s2, i, j + 1, diff - 1, visited)) {
                return true;
            }
        }

        // Extra unmatched characters from s2
        if (diff < 0 && i < s1.length()
                && Character.isLetter(s1.charAt(i))) {

            if (dfs(s1, s2, i + 1, j, diff + 1, visited)) {
                return true;
            }
        }

        return false;
    }
}
