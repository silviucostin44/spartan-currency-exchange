import calculator.CurrencyCalculator;
import calculator.factory.CurrencyCalculatorFactory;
import io.ConsoleOutputHandler;
import model.Currency;
import processor.ExchangeProcessor;
import processor.SpartanCoinsExchangeProcessor;

public class ExchangeApp {
    public static void main(String[] args) {
        // Check number of arguments
        if (invalidNumberOfArguments(args)) {
            return;
        }
        final CurrencyCalculator calculator =
                CurrencyCalculatorFactory.getCalculator(Currency.SPARTAN_COIN, Currency.INDIAN_RUPEE);
        final ExchangeProcessor processor = new SpartanCoinsExchangeProcessor(calculator, new ConsoleOutputHandler());
        for (final String value : args) {
            processor.processExchange(value);
        }
    }

    private static boolean invalidNumberOfArguments(final String[] args) {
        if (args.length >= 10) {
            System.out.printf("Number of accepted test cases exceeded: %s, max is 10.", args.length);
            return true;
        }
        return false;
    }
}