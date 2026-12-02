import java.util.*;
class Solution {
    class F {
        int[] c;
        long[] s;
        int n, h;
        long g;
        F(int n) {
            this.n = n;
            c = new int[n + 1];
            s = new long[n + 1];
        }
        void u(int i, int v, int d) {
            for (; i <= n; i += i & -i) {
                c[i] += d;
                s[i] += (long) v * d;
            }
        }
        int kth(int k) {
            int p = 0;
            for (int b = Integer.highestOneBit(n); b > 0; b >>= 1) {
                int q = p + b;
                if (q <= n && c[q] < k) {
                    p = q;
                    k -= c[q];
                }
            }
            return p + 1;
        }
        void q(int i) {
            h = 0;
            g = 0;
            for (; i > 0; i -= i & -i) {
                h += c[i];
                g += s[i];
            }
        }
    }
    public long minOperations(int[] nums, int x, int k) {
        int n = nums.length;
        int[] a = nums.clone();
        Arrays.sort(a);
        int m = 0;
        for (int i = 0; i < n; i++) {
            if (m == 0 || a[i] != a[m - 1]) {
                a[m++] = a[i];
            }
        }
        F f = new F(m);
        long z = 0;
        for (int i = 0; i < x; i++) {
            int v = nums[i];
            f.u(Arrays.binarySearch(a, 0, m, v) + 1, v, 1);
            z += v;
        }
        int r = x + 1;
        long inf = Long.MAX_VALUE / 4;
        long[] d = new long[(k + 1) * r];
        Arrays.fill(d, inf);
        Arrays.fill(d, 0, r, 0L);
        for (int i = 1; i <= n; i++) {
            long e = 0;
            if (i >= x) {
                if (i > x) {
                    int v = nums[i - x - 1];
                    int y = nums[i - 1];
                    f.u(Arrays.binarySearch(a, 0, m, v) + 1, v, -1);
                    f.u(Arrays.binarySearch(a, 0, m, y) + 1, y, 1);
                    z += (long) y - v;
                }
                int t = f.kth((x + 1) / 2);
                f.q(t);
                long v = a[t - 1];
                e = v * f.h - f.g + z - f.g
                        - v * (x - f.h);
            }
            int c = i % r;
            int p = (i - 1) % r;
            for (int j = k; j >= 1; j--) {
                long v = d[j * r + p];
                if (i >= x) {
                    int s = (i - x) % r;
                    long u = j == 1 ? 0 : d[(j - 1) * r + s];
                    if (u < inf) {
                        v = Math.min(v, u + e);
                    }
                }
                d[j * r + c] = v;
            }
        }
        return d[k * r + n % r];
    }
}