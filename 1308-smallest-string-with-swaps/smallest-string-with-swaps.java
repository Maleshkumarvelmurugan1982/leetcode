class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        if (s == null || s.length() == 0) return s;
        final int N = s.length();
        UnionFind uf = new UnionFind(N);
        for (List<Integer> pair : pairs) {
            uf.union(pair.get(0), pair.get(1));
        }
        Map<Integer, List<Integer>> map = new HashMap<>();
        for (int i = 0; i < N; i++) {
            int root = uf.find(i);
            List<Integer> list = map.getOrDefault(root, new ArrayList<>());
            if (list.isEmpty()) {
                map.put(root, list);
            }
            list.add(i);
        }
        char[] res = new char[N];
        for (Map.Entry<Integer, List<Integer>> entry : map.entrySet()) {
            int root = entry.getKey();
            List<Integer> list = entry.getValue();
            char[] chs = new char[list.size()];
            int j = 0;
            for (int idx : list) {
                chs[j++] = s.charAt(idx);
            }
            Arrays.sort(chs);
            j = 0;
            for (int idx : list) {
                res[idx] = chs[j++];
            }
        }
        return String.valueOf(res);
    }
    
    class UnionFind {
        private int[] root;
        private int[] rank;
        UnionFind(int n) {
            root = new int[n];
            for (int i = 0; i < n; i++) {
                root[i] = i;
            }
            rank = new int[n];
        }
        int find(int x) {
            if (x != root[x]) {
                root[x] = find(root[x]);
            }
            return root[x];
        }
        boolean union(int x, int y) {
            int xr = find(x);
            int yr = find(y);
            if (xr == yr) return false;  // already unioned
            if (rank[xr] > rank[yr]) {
                root[yr] = xr;
            } else if (rank[xr] < rank[yr]) {
                root[xr] = yr;
            } else {
                root[xr] = yr;
                rank[yr]++;
            }
            return true;
        }
    }
}