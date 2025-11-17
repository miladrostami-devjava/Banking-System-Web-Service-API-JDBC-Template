package org.jdbctemplate.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AccountSummaryDto {
    private Long accountId;
    private String sortCode;
    private String accountNumber;
    private String ownerName;
    private double currentBalance;
    private String lastTransactionDate;
}
