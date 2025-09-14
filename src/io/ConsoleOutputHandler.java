package io;

public class ConsoleOutputHandler implements OutputHandler {
    @Override
    public void returnResult(final String result) {
        System.out.println(result);
    }

    @Override
    public void returnError(final String errorMessage) {
        System.out.println(errorMessage);
    }
}
