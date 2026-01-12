package data.models;

import lombok.AllArgsConstructor;
import lombok.Getter;


import java.math.BigDecimal;

@Getter
@AllArgsConstructor
public class Card {

    private String cardNumber;
    private Account account;
    private final BigDecimal dayLimit;

}
