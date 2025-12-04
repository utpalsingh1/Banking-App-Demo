package Login.banking.exception;

import Login.banking.entity.Account;

public class AccountException extends RuntimeException {

    public AccountException(String message) {
        super(message);
    }

}
