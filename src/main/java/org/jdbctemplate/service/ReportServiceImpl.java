package org.jdbctemplate.service;


import org.jdbctemplate.domain.dto.AccountSummaryDto;
import org.jdbctemplate.repository.ReportRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
@Transactional(readOnly = true)
public class ReportServiceImpl implements ReportService {

    private final ReportRepository reportRepository;

    public ReportServiceImpl(ReportRepository reportRepository) {
        this.reportRepository = reportRepository;
    }

    @Override
    public double totalDeposits(LocalDateTime  startIso, LocalDateTime  endIso) {
        return reportRepository.getTotalDeposits(startIso, endIso);
    }

    @Override
    public double totalWithdrawals(LocalDateTime startIso, LocalDateTime  endIso) {
        return reportRepository.getTotalWithdrawals(startIso, endIso);
    }

    @Override
    public List<AccountSummaryDto> topAccounts(int limit) {
        return reportRepository.topAccountsByBalance(limit);
    }

    @Override
    public List<AccountSummaryDto> allAccountSummaries() {
        return reportRepository.allAccountSummaries();
    }

    @Override
    public Map<String, Object> dailyReport(String date) {
        return reportRepository.callDailyProcedure(date);
    }
}
