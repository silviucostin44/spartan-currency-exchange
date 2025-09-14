package calculator;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Exchange calculator for Spartan Coins to Indian Rupees.
 **/
public class SpartanCoinsToIndianRupeesCalculator implements CurrencyCalculator {

    private final Map<Long, Long> CACHE = new ConcurrentHashMap<>();

    /**
     * The exchange rule is:
     * A Spartan Coin of value N can be exchanged for:
     * 1. A single Indian Rupee of value N
     * 2. Three smaller Indian Rupees of values N/2, N/3, and N/4 (using integer division)
     * The goal is to maximize the total value of Indian Rupees
     *
     * @param coinValue the value of Spartan Coin.
     * @return the maximum value in Indian Rupees.
     */
    public long exchange(final long coinValue) {
        // Base case: if the coin value is less than 12, return the coin value itself
        if (coinValue < 12) {
            return coinValue;
        }
        // Check if the value is already computed and cached
        Long cachedValue = CACHE.get(coinValue);
        if (cachedValue != null) {
            return cachedValue;
        }
        // Recursively compute the maximum value by splitting the coin
        final long quarterSplit = exchange(coinValue / 4);
        final long thirdSplit = exchange(coinValue / 3);
        final long halfSplit = exchange(coinValue / 2);

        // Return the maximum of the coin value and the sum of the splits
        long maxValue = Math.max(coinValue, halfSplit + thirdSplit + quarterSplit);
        // Cache the computed value
        CACHE.put(coinValue, maxValue);
        return maxValue;
    }
}
