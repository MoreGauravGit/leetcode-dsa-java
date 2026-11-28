
import java.util.*;

class Solution {

    public int maximumSaleItems(int[][] items, int budget) {

        int n = items.length;

        int[] freq = new int[n + 1];
        long minPrice = Long.MAX_VALUE;

        // Count factors and find minimum price
        for (int[] item : items) {
            freq[item[0]]++;
            minPrice = Math.min(minPrice, item[1]);
        }

        // Count how many item types each factor divides
        int[] count = new int[n + 1];

        for (int i = 1; i <= n; i++) {
            for (int j = i; j <= n; j += i) {
                count[i] += freq[j];
            }
        }

        // Store premium purchase opportunities
        List<long[]> premium = new ArrayList<>();

        for (int i = 0; i < n; i++) {

            long price = items[i][1];
            int factor = items[i][0];

            long free = count[factor] - 1L;

            if (free > 0 && price < 2L * minPrice) {
                premium.add(new long[]{price, free});
            }
        }

        // Sort by price
        premium.sort(Comparator.comparingLong(a -> a[0]));

        // Expand premium opportunities as sorted price groups
        long[] prefixCount = new long[premium.size()];
        long[] prefixCost = new long[premium.size()];

        long slots = 0;
        long cost = 0;

        for (int i = 0; i < premium.size(); i++) {

            long price = premium.get(i)[0];
            long available = premium.get(i)[1];

            slots += available;
            cost += price * available;

            prefixCount[i] = slots;
            prefixCost[i] = cost;
        }

        // Binary search maximum obtainable items
        long low = 0;
        long high = 2L * budget / minPrice;

        while (low < high) {

            long mid = low + (high - low + 1) / 2;

            // Number of premium purchases required
            long q = Math.min(mid / 2, slots);

            // Find cost of q cheapest premium purchases
            long premiumCost = 0;

            if (q > 0) {

                int l = 0;
                int r = premium.size() - 1;

                while (l < r) {
                    int m = l + (r - l) / 2;

                    if (prefixCount[m] >= q) {
                        r = m;
                    } else {
                        l = m + 1;
                    }
                }

                int idx = l;

                long previousCount =
                    idx == 0 ? 0 : prefixCount[idx - 1];

                long previousCost =
                    idx == 0 ? 0 : prefixCost[idx - 1];

                premiumCost = previousCost
                    + (q - previousCount) * premium.get(idx)[0];
            }

            // Remaining items are normal purchases
            long remaining = mid - 2L * q;

            long totalCost = premiumCost + remaining * minPrice;

            if (totalCost <= budget) {
                low = mid;
            } else {
                high = mid - 1;
            }
        }

        return (int) low;
    }
}
