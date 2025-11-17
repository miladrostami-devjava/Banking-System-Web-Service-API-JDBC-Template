package org.jdbctemplate.repository;


import org.jdbctemplate.domain.dto.AccountSummaryDto;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public interface ReportRepository {
    double getTotalDeposits(LocalDateTime  startIso, LocalDateTime  endIso);
    double getTotalWithdrawals(LocalDateTime startIso, LocalDateTime  endIso);
    List<AccountSummaryDto> topAccountsByBalance(int limit);
    List<AccountSummaryDto> allAccountSummaries();
    Map<String, Object> callDailyProcedure(String date);
}
