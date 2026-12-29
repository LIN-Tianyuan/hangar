package dev.hangar.m1.e08;

/** Thrown when a technician's input cannot be understood. Given: nothing to change here. */
public class InvalidReadingException extends RuntimeException {

    private final String input;

    public InvalidReadingException(String input, String reason) {
        this(input, reason, null);
    }

    public InvalidReadingException(String input, String reason, Throwable cause) {
        super("cannot read '" + input + "': " + reason, cause);
        this.input = input;
    }

    public String input() {
        return input;
    }
}
