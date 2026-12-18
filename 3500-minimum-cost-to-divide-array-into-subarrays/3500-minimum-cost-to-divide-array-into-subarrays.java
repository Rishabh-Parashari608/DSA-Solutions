
import java.util.*;

class Solution {

    static class Line {
        long m, b;

        Line(long m, long b) {
            this.m = m;
            this.b = b;
        }

        long value(long x) {
            return m * x + b;
        }
    }

    static class LiChaoTree {
        long[] xs;
        Line[] tree;
        int n;

        LiChaoTree(long[] xs) {
            this.xs = xs;
            this.n = xs.length;
            this.tree = new Line[4 * n];
        }

        void add(Line line) {
            add(line, 1, 0, n - 1);
        }

        void add(Line line, int node, int l, int r) {

            if (tree[node] == null) {
                tree[node] = line;
                return;
            }

            int mid = (l + r) / 2;

            if (line.value(xs[mid]) <
                tree[node].value(xs[mid])) {

                Line temp = tree[node];
                tree[node] = line;
                line = temp;
            }

            if (l == r) return;

            if (line.value(xs[l]) <
                tree[node].value(xs[l])) {

                add(line, node * 2, l, mid);

            } else if (line.value(xs[r]) <
                       tree[node].value(xs[r])) {

                add(line, node * 2 + 1, mid + 1, r);
            }
        }

        long query(int index) {
            return query(index, 1, 0, n - 1);
        }

        long query(int index, int node, int l, int r) {

            long ans = Long.MAX_VALUE / 4;

            if (tree[node] != null) {
                ans = tree[node].value(xs[index]);
            }

            if (l == r) return ans;

            int mid = (l + r) / 2;

            if (index <= mid) {
                ans = Math.min(ans,
                    query(index, node * 2, l, mid));
            } else {
                ans = Math.min(ans,
                    query(index, node * 2 + 1,
                          mid + 1, r));
            }

            return ans;
        }
    }

    public long minimumCost(int[] nums, int[] cost, int k) {

        int n = nums.length;

        long[] prefixNums = new long[n + 1];
        long[] prefixCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] =
                prefixNums[i] + nums[i];

            prefixCost[i + 1] =
                prefixCost[i] + cost[i];
        }

        long INF = Long.MAX_VALUE / 4;

        long[] prev = new long[n + 1];
        Arrays.fill(prev, INF);

        prev[0] = 0;

        long answer = INF;

        for (int t = 1; t <= n; t++) {

            int size = n - t + 1;

            long[] xs = new long[size];

            for (int i = t; i <= n; i++) {
                xs[i - t] =
                    prefixNums[i] + (long) k * t;
            }

            LiChaoTree cht = new LiChaoTree(xs);

            long[] curr = new long[n + 1];
            Arrays.fill(curr, INF);

            for (int i = t; i <= n; i++) {

                int j = i - 1;

                if (prev[j] != INF) {

                    cht.add(new Line(
                        -prefixCost[j],
                        prev[j]
                    ));
                }

                long x = prefixNums[i] + (long) k * t;

                long best = cht.query(i - t);

                curr[i] =
                    x * prefixCost[i] + best;
            }

            answer = Math.min(answer, curr[n]);

            prev = curr;
        }

        return answer;
    }
}
