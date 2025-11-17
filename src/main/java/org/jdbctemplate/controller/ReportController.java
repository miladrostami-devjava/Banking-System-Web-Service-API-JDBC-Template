package org.jdbctemplate.controller;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.PostConstruct;
import org.jdbctemplate.domain.dto.AccountSummaryDto;
import org.jdbctemplate.service.ReportService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/banking/reports")
@Tag(
        name = "Banking Reports API",
        description = "Provides reporting endpoints for banking system using JDBC Template"
)
public class ReportController {

    private final ReportService reportService;
    public ReportController(ReportService reportService) { this.reportService = reportService; }

    @PostConstruct
    public void init() {
        System.out.println("ReportController loaded!");
    }



    @GetMapping("/top-accounts")
    @Operation(summary = "Top accounts sorted by balance", description = "Returns accounts with highest balances.")
    public ResponseEntity<List<AccountSummaryDto>> topAccounts(@RequestParam(defaultValue = "10") int limit) {
        return ResponseEntity.ok(reportService.topAccounts(limit));
    }

    @GetMapping("/totals")
    @Operation(summary = "Totals within period",
            description = "Shows total deposit and withdrawal amounts between start and end dates.")
    public ResponseEntity<Map<String, Double>> totals(
            @RequestParam("start") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
            @RequestParam("end")   @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end
    ) {
      //  String s = start.atStartOfDay().toString();
     //   String e = end.plusDays(1).atStartOfDay().toString();

        LocalDateTime s = start.atStartOfDay();
        LocalDateTime e = end.plusDays(1).atStartOfDay();


        double totalDeposits = reportService.totalDeposits(s, e);
        double totalWithdrawals = reportService.totalWithdrawals(s, e);
        return ResponseEntity.ok(Map.of("deposits", totalDeposits, "withdrawals", totalWithdrawals));
    }

    @GetMapping("/accounts-summaries")
    @Operation(summary = "All account summaries", description = "Returns list of all accounts summary.")
    public ResponseEntity<List<AccountSummaryDto>> accountSummaries() {
        return ResponseEntity.ok(reportService.allAccountSummaries());
    }

    @GetMapping("/daily-proc")
    @Operation(summary = "Daily stored procedure report", description = "Executes stored procedure for given date.")
    public ResponseEntity<Map<String,Object>> dailyProc(@RequestParam("date") String date) {
        return ResponseEntity.ok(reportService.dailyReport(date));
    }
}
