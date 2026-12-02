class Solution {
    int[] parent;

    int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    void union(int a, int b) {
        int pa = find(a);
        int pb = find(b);

        if (pa != pb) {
            parent[pa] = pb;
        }
    }
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }

        Map<Integer, List<Integer>> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int root = find(i);

            map.putIfAbsent(root, new ArrayList<>());
            map.get(root).add(i);
        }

        char[] ans = s.toCharArray();

        for (List<Integer> indices : map.values()) {

            List<Character> chars = new ArrayList<>();

            for (int index : indices) {
                chars.add(s.charAt(index));
            }
            Collections.sort(chars);

            for (int i = 0; i < indices.size(); i++) {
                ans[indices.get(i)] = chars.get(i);
            }
        }

        return new String(ans);
    }
}