package calculator.factory;

import java.util.HashMap;
import java.util.Map;

import calculator.CurrencyCalculator;
import calculator.SpartanCoinsToIndianRupeesCalculator;
import model.Currency;

/**
 * Factory class to get the appropriate CurrencyCalculator based on source and target currencies.
 */
public enum CurrencyCalculatorFactory {
    INSTANCE;

    private static final HashMap<Currency, HashMap<Currency, CurrencyCalculator>> CURRENCY_CALCULATORS =
            new HashMap<>();

    static {
        CURRENCY_CALCULATORS.put(Currency.SPARTAN_COIN, new HashMap<>(
                Map.of(Currency.INDIAN_RUPEE, new SpartanCoinsToIndianRupeesCalculator())));
    }

    /**
     * Get the CurrencyCalculator for the given source and target currencies.
     *
     * @param sourceCurrency the source currency.
     * @param targetCurrency the target currency.
     * @return the CurrencyCalculator if available, otherwise null.
     */
    public static CurrencyCalculator getCalculator(final Currency sourceCurrency, final Currency targetCurrency) {
        HashMap<Currency, CurrencyCalculator> sourceCurrencyCalculators = CURRENCY_CALCULATORS.get(sourceCurrency);
        if (sourceCurrencyCalculators == null) {
            return null;
        }
        return sourceCurrencyCalculators.get(targetCurrency);
    }

}
