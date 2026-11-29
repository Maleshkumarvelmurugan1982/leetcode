import java.util.*;
class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        if (items.length == 0 || budget <= 0) return 0;
        Arrays.sort(items, Comparator.comparingInt(a -> a[1]));
        int max = Arrays.stream(items).mapToInt(a -> a[0]).max().getAsInt();
        int[] count = new int[max + 1];
        for (int[] item : items) count[item[0]]++;
        for (int i = 1; i <= max; i++)
            for (int j = i * 2; j <= max && count[i] > 0; j += i)
                count[i] += count[j];
        int minPrice = items[0][1], ans = 0;
        for (int[] item : items) {
            if (item[1] > 2 * minPrice) break;
            int pairs = Math.min(count[item[0]] - 1, budget / item[1]);
            ans += pairs * 2;
            budget -= pairs * item[1];
        }
        return ans + budget / minPrice;
    }
}
