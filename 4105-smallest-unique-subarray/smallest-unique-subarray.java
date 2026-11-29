class Solution {
    static int[] f = new int[100001];
    public int smallestUniqueSubarray(int[] a) {
        int n = a.length;
        for (int x : a) f[x]++;
        if (f[a[0]] == n) {
            f[a[0]] = 0;
            return n;
        }
        for (int x : a) {
            if (f[x] == 1) {
                for (int y : a) f[y] = 0;
                return 1;
            }
        }
        int[] s = new int[n + 1];
        int k = 1;
        for (int i = 0; i < n; i++) {
            int x = a[i];
            if (f[x] > 0) f[x] = -(k++);
            s[i] = -f[x];
        }
        for (int x : a) f[x] = 0;
        int N = n + 1;
        int[] r = sa(s, k);
        int[] rk = new int[N], l = new int[N];
        for (int i = 0; i < N; i++) rk[r[i]] = i;
        int h = 0;
        for (int i = 0; i < n; i++) {
            int p = rk[i];
            if (p < n) {
                int j = r[p + 1];
                while (s[i + h] == s[j + h]) h++;
                l[p] = h;
                if (h > 0) h--;
            }
        }
        int ans = n;
        for (int i = 1; i <= n; i++) {
            int m = l[i - 1] > l[i] ? l[i - 1] : l[i];
            int p = r[i];
            if (m < n - p && m + 1 < ans) ans = m + 1;
        }
        return ans;
    }
    int[] sa(int[] s, int k) {
        int n = s.length;
        int[] r = new int[n], c = new int[k], b = new int[k];
        boolean[] t = new boolean[n];
        t[n - 1] = true;
        for (int i = n - 2; i >= 0; i--) {
            t[i] = s[i] < s[i + 1] || (s[i] == s[i + 1] && t[i + 1]);
        }
        for (int x : s) c[x]++;
        int m = 0;
        for (int i = 1; i < n; i++) {
            if (t[i] && !t[i - 1]) m++;
        }
        int[] lm = new int[m];
        for (int i = 1, p = 0; i < n; i++) {
            if (t[i] && !t[i - 1]) lm[p++] = i;
        }
        Arrays.fill(r, -1);
        b[0] = c[0] - 1;
        for (int i = 1; i < k; i++) b[i] = b[i - 1] + c[i];
        for (int i = 0; i < m; i++) {
            int p = lm[i];
            r[b[s[p]]--] = p;
        }
        ind(s, r, t, c, b, n, k);
        int[] nm = new int[n];
        Arrays.fill(nm, -1);
        int id = 0, pr = -1;
        for (int i = 0; i < n; i++) {
            int p = r[i];
            if (p > 0 && t[p] && !t[p - 1]) {
                if (pr != -1) {
                    boolean df = false;
                    for (int d = 0; ; d++) {
                        if (pr + d == n || p + d == n || s[pr + d] != s[p + d] || t[pr + d] != t[p + d]) {
                            df = true;
                            break;
                        }
                        if (d > 0 && t[p + d] && !t[p + d - 1]) break;
                    }
                    if (df) id++;
                }
                nm[p] = id;
                pr = p;
            }
        }
        int[] s1 = new int[m];
        for (int i = 0; i < m; i++) s1[i] = nm[lm[i]];
        int[] r1;
        if (id + 1 < m) {
            r1 = sa(s1, id + 1);
        } else {
            r1 = new int[m];
            for (int i = 0; i < m; i++) r1[s1[i]] = i;
        }
        Arrays.fill(r, -1);
        b[0] = c[0] - 1;
        for (int i = 1; i < k; i++) b[i] = b[i - 1] + c[i];
        for (int i = m - 1; i >= 0; i--) {
            int p = lm[r1[i]];
            r[b[s[p]]--] = p;
        }
        ind(s, r, t, c, b, n, k);
        return r;
    }
    void ind(int[] s, int[] r, boolean[] t, int[] c, int[] b, int n, int k) {
        b[0] = 0;
        for (int i = 1; i < k; i++) b[i] = b[i - 1] + c[i - 1];
        for (int i = 0; i < n; i++) {
            int j = r[i] - 1;
            if (j >= 0 && !t[j]) r[b[s[j]]++] = j;
        }
        b[0] = c[0] - 1;
        for (int i = 1; i < k; i++) b[i] = b[i - 1] + c[i];
        for (int i = n - 1; i >= 0; i--) {
            int j = r[i] - 1;
            if (j >= 0 && t[j]) r[b[s[j]]--] = j;
        }
    }
}