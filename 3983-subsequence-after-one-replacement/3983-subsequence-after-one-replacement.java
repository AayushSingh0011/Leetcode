
class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int n = s.length();
        int m = t.length();

        int[] left = new int[n + 1];
        int[] right = new int[n + 1];

        left[0] = -1;
        int j = 0;

        // Match prefix
        for (int i = 0; i < n; i++) {
            while (j < m && s.charAt(i) != t.charAt(j)) {
                j++;
            }

            if (j == m) {
                left[i + 1] = m + 1;
            } else {
                left[i + 1] = j++;
            }
        }

        // Match suffix
        right[n] = m;
        j = m - 1;

        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && s.charAt(i) != t.charAt(j)) {
                j--;
            }

            if (j < 0) {
                right[i] = -1;
            } else {
                right[i] = j--;
            }
        }

        // Check if one character can be replaced
        for (int i = 0; i < n; i++) {
            if (left[i] + 1 < right[i + 1]) {
                return true;
            }
        }

        return false;
    }
}
