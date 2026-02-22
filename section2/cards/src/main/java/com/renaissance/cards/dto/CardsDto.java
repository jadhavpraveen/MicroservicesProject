package com.renaissance.cards.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Data
@Schema(
        name = "Loans",
        description = "Schema to hold Loans information"
)
public class CardsDto {

    @NotEmpty(message = "Mobile number cannot be null or empty")
    @Pattern(regexp = "(^$|[0-9]{10})", message = "Mobile number must be 10 digits")
    @Schema(
            description = "Mobile number of the customer", example = "1234567890"
    )
    private String mobileNumber;

    @NotEmpty(message = "Card number cannot be null or empty")
    @Schema(
            description = "Card Number of the customer", example = "1234567890"
    )
    private String cardNumber;

    @NotEmpty(message = "Card type cannot be null or empty")
    @Schema(
            description = "Card type of the customer", example = "Home Loan"
    )
    private String cardType;

    @Positive(message = "Total Card Limit must be positive")
    @Schema(
            description = "Total Card Limit"
    )
    private int totalLimit;

    @PositiveOrZero(message = "Total amount used should be equal to or greater than zero")
    @Schema(
            description = "Total amount used by the customer", example = "1000"
    )
    private int amountUsed;

    @PositiveOrZero(message = "Total available amount should be equal to or greater than zero")
    @Schema(
            description = "Total available amount against a loan", example = "99000"
    )
    private int availableAmount;
}
