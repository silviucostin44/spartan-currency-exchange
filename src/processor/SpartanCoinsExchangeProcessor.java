package processor;

import calculator.CurrencyCalculator;
import io.OutputHandler;

/**
 * Processor for handling exchanges from Spartan Coins to Indian Rupees.
 **/
public class SpartanCoinsExchangeProcessor implements ExchangeProcessor {

    private static final long MIN_VALUE = 0L;
    private static final long MAX_VALUE = 1_000_000_000L;

    private final CurrencyCalculator calculator;

    private final OutputHandler outputHandler;

    public SpartanCoinsExchangeProcessor(CurrencyCalculator calculator, OutputHandler outputHandler) {
        this.calculator = calculator;
        this.outputHandler = outputHandler;
    }

    /**
     * Processes the exchange for a given Spartan Coin value. Prints the result or an error message if the input is invalid.
     *
     * @param value the Spartan Coin value as a string.
     */
    public void processExchange(final String value) {
        // Parse the input value
        final Long spartanCoinValue = parseInput(value);
        if (spartanCoinValue == null) {
            return;
        }
        // Check if the value is within the specified range
        if (validateInput(spartanCoinValue)) {
            return;
        }
        final long indianRupeesValue = calculator.exchange(spartanCoinValue);
        outputHandler.returnResult(String.valueOf(indianRupeesValue));
    }

    private Long parseInput(final String value) {
        try {
            return Long.parseLong(value);
        } catch (NumberFormatException e) {
            outputHandler.returnError(String.format("Input value %s is not a valid number.", value));
            return null;
        }
    }

    /**
     * Validates the input value to ensure it is within the specified range.
     *
     * @param spartanCoinValue the input value as a long.
     * @return true if the input is invalid, false otherwise.
     */
    private boolean validateInput(final Long spartanCoinValue) {
        if (spartanCoinValue < MIN_VALUE || spartanCoinValue > MAX_VALUE) {
            outputHandler.returnError(
                    String.format("Input value %s is out of range: [%d, %d].", spartanCoinValue, MIN_VALUE, MAX_VALUE));
            return true;
        }
        return false;
    }
}
