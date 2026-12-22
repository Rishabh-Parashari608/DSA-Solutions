class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        int[] arr = new int[26];
        int size = 0;

        for (int f : freq) {
            if (f > 0) {
                arr[size++] = f;
            }
        }

        Arrays.sort(arr, 0, size);

        int deletions = 0;

        for (int i = 0; i < size - k; i++) {
            deletions += arr[i];
        }

        return deletions;
    }
}
