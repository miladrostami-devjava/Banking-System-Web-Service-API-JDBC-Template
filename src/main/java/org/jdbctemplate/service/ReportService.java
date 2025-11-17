package org.jdbctemplate.service;



import org.jdbctemplate.domain.dto.AccountSummaryDto;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public interface ReportService {
    double totalDeposits(LocalDateTime startIso, LocalDateTime  endIso);
    double totalWithdrawals(LocalDateTime  startIso, LocalDateTime  endIso);
    List<AccountSummaryDto> topAccounts(int limit);
    List<AccountSummaryDto> allAccountSummaries();
    Map<String, Object> dailyReport(String date);
}
