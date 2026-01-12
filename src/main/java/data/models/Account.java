package data.models;

import exception.InsufficientFundsException;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;


@Getter
@RequiredArgsConstructor
public class Account {

    private final String nuban;
    private final Bank bank;
    private String pinHash;
    private BigDecimal balance =  BigDecimal.ZERO;


    public void credit(BigDecimal amount) {
        balance = balance.add(amount);

    }

    public void debit(BigDecimal amount) {
        if (balance.compareTo(amount) <= 0) {
            throw new InsufficientFundsException("Insufficient Funds");
        }
        balance = balance.subtract(amount);
    }

    public void setPin(String pin) {
        this.pinHash = pin;
    }

    public boolean verifyPin(String pin) {
        return this.pinHash.equals(pin);
    }
}
