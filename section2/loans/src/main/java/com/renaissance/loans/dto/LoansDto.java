package com.renaissance.loans.dto;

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
public class LoansDto {

    @NotEmpty(message = "Mobile number cannot be null or empty")
    @Pattern(regexp = "(^$|[0-9]{10})", message = "Mobile number must be 10 digits")
    @Schema(
            description = "Mobile number of the customer", example = "1234567890"
    )
    private String mobileNumber;

    @NotEmpty(message = "Loan number cannot be null or empty")
    @Schema(
            description = "Loan Number of the customer", example = "1234567890"
    )
    private String loanNumber;

    @NotEmpty(message = "Loan type cannot be null or empty")
    @Schema(
            description = "Loan type of the customer", example = "Home Loan"
    )
    private String loanType;

    @Positive(message = "Total loan amount must be positive")
    @Schema(
            description = "Total loan amount"
    )
    private int totalLoan;

    @PositiveOrZero(message = "Total loan amount paid should be equal to or greater than zero")
    @Schema(
            description = "Total amount paid by the customer", example = "1000"
    )
    private int amountPaid;

    @PositiveOrZero(message = "Total outstanding amount should be equal to or greater than zero")
    @Schema(
            description = "Total outstanding amount against a loan", example = "99000"
    )
    private int outstandingAmount;
}
