package data.models;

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
        balance = balance.subtract(amount);
    }
}
