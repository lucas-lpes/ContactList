package model.exceptions;

import java.sql.SQLException;

public class InsertException extends RuntimeException {
    public InsertException(String message) {
        super(message);
    }
}
