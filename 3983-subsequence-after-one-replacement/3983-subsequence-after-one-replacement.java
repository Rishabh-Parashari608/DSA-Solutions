
class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        int[] prefix = new int[n + 1];
        int[] suffix = new int[n + 1];

        Arrays.fill(prefix, -1);
        Arrays.fill(suffix, -1);

        prefix[0] = -1;
        int j = 0;

        for (int i = 0; i < n; i++) {
            while (j < m && s.charAt(i) != t.charAt(j)) {
                j++;
            }

            if (j == m) break;

            prefix[i + 1] = j;
            j++;
        }

        if (prefix[n] != -1) return true;

        suffix[n] = m;
        j = m - 1;

        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && s.charAt(i) != t.charAt(j)) {
                j--;
            }

            if (j < 0) break;

            suffix[i] = j;
            j--;
        }

        for (int i = 0; i < n; i++) {

            if (prefix[i] != -1 || i == 0) {
                if (suffix[i + 1] != -1 &&
                    prefix[i] + 1 < suffix[i + 1]) {
                    return true;
                }
            }
        }

        return false;
    }
}
