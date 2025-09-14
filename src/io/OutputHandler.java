package io;

public interface OutputHandler {
    void returnResult(final String result);

    void returnError(final String errorMessage);
}
