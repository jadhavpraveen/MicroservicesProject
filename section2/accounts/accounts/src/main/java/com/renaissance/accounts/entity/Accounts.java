package com.renaissance.accounts.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

@Entity
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class Accounts extends BaseEntity {

    //don't generate accountNumber automatically
    //will be writing logic explicitly to generate the accountNumber
    @Id
    private Long accountNumber;

    private Long customerId;

    private String accountType;

    private String branchAddress;

    private String mobileNumber;
}
