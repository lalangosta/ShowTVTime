package ub.edu.model.exceptions;

public class CantBeMemberException extends RuntimeException {
    public CantBeMemberException(String message) {
        super(message);
    }
}
