package com.renaissance.accounts.mapper;

import com.renaissance.accounts.dto.AccountsDto;
import com.renaissance.accounts.entity.Accounts;

public class AccountsMapper {

    public static AccountsDto mapTpAccountsDto(Accounts account, AccountsDto accountsDto)   {
        accountsDto.setAccountNumber(account.getAccountNumber());
        accountsDto.setAccountType(account.getAccountType());
        accountsDto.setBranchAddress(account.getBranchAddress());
        return accountsDto;
    }

    public static Accounts mapToAccounts(AccountsDto accountsDto, Accounts account)   {
        account.setAccountNumber(accountsDto.getAccountNumber());
        account.setAccountType(accountsDto.getAccountType());
        account.setBranchAddress(accountsDto.getBranchAddress());
        return account;
    }


}
