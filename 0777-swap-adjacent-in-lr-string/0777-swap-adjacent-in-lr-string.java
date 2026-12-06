
class Solution {
    public boolean canTransform(String start, String result) {

        if (start.length() != result.length()) {
            return false;
        }

        int i = 0;
        int j = 0;

        while (i < start.length() || j < result.length()) {

            // Skip X in start
            while (i < start.length() && start.charAt(i) == 'X') {
                i++;
            }

            // Skip X in result
            while (j < result.length() && result.charAt(j) == 'X') {
                j++;
            }

            // Both strings must finish together
            if (i == start.length() || j == result.length()) {
                return i == start.length() && j == result.length();
            }

            // Characters must match
            if (start.charAt(i) != result.charAt(j)) {
                return false;
            }

            // L cannot move right
            if (start.charAt(i) == 'L' && i < j) {
                return false;
            }

            // R cannot move left
            if (start.charAt(i) == 'R' && i > j) {
                return false;
            }

            i++;
            j++;
        }

        return true;
    }
}
