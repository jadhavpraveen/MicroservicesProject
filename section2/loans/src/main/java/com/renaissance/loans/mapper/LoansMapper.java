package com.renaissance.loans.mapper;

import com.renaissance.loans.dto.LoansDto;
import com.renaissance.loans.entity.Loans;

public class LoansMapper {
    // This class is responsible for mapping between the Loans entity and the LoansDto data transfer object
    // It provides methods to convert from Loans to LoansDto and vice versa

    /**
     * Converts a LoansDto object to a Loans entity object.
     *
     * @param loansDto The LoansDto object to be converted.
     * @return The corresponding Loans entity object.
     */
    public static LoansDto mapToLoansDto(Loans loans, LoansDto loansDto) {
        // Create a new LoansDto object using the builder pattern
        loansDto.setMobileNumber(loans.getMobileNumber());
        loansDto.setLoanNumber(loans.getLoanNumber());
        loansDto.setLoanType(loans.getLoanType());
        loansDto.setTotalLoan(loans.getTotalLoan());
        loansDto.setAmountPaid(loans.getAmountPaid());
        loansDto.setOutstandingAmount(loans.getOutstandingAmount());
        return loansDto;
    }

    /**
     * Converts a Loans entity object to a LoansDto object.
     *
     * @param loansDto The Loans entity object to be converted.
     * @return The corresponding LoansDto object.
     */
    public static Loans mapToLoans(LoansDto loansDto, Loans loans) {
        // Create a new Loans object using the builder pattern
        loans.setMobileNumber(loansDto.getMobileNumber());
        loans.setLoanNumber(loansDto.getLoanNumber());
        loans.setLoanType(loansDto.getLoanType());
        loans.setTotalLoan(loansDto.getTotalLoan());
        loans.setAmountPaid(loansDto.getAmountPaid());
        loans.setOutstandingAmount(loansDto.getOutstandingAmount());
        return loans;
    }
}
