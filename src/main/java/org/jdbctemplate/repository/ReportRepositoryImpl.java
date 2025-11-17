package org.jdbctemplate.repository;


import org.jdbctemplate.domain.dto.AccountSummaryDto;
import org.jdbctemplate.domain.mapper.AccountSummaryRowMapper;
import org.springframework.jdbc.core.SqlParameter;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.Types;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class ReportRepositoryImpl implements ReportRepository {

    private final NamedParameterJdbcTemplate namedJdbc;
    private final SimpleJdbcCall simpleJdbcCall;

  /*  public ReportRepositoryImpl(NamedParameterJdbcTemplate namedJdbc, DataSource ds) {
        this.namedJdbc = namedJdbc;
        this.simpleJdbcCall = new SimpleJdbcCall(ds)
                .withSchemaName("online_bank")
                .withProcedureName("get_daily_bank_report"); // adjust if exists
    }*/

    public ReportRepositoryImpl(NamedParameterJdbcTemplate namedJdbc, DataSource dataSource) {
        this.namedJdbc = namedJdbc;

        this.simpleJdbcCall = new SimpleJdbcCall(dataSource)
                .withSchemaName("online_bank")
                .withProcedureName("daily_report_proc")
                .withoutProcedureColumnMetaDataAccess()
                .declareParameters(
                        new SqlParameter("report_date", Types.DATE)
                );
    }

    @Override
    public double getTotalDeposits(LocalDateTime  startIso, LocalDateTime  endIso) {
        String sql = """
            SELECT COALESCE(SUM(amount),0) as total
            FROM online_bank.transaction
            WHERE initiation_date BETWEEN :start AND :end
              AND amount > 0
        """;
        var params = new MapSqlParameterSource()
                .addValue("start", startIso)
                .addValue("end", endIso);
        Double total = namedJdbc.queryForObject(sql, params, Double.class);
        return total == null ? 0.0 : total;
    }

    @Override
    public double getTotalWithdrawals(LocalDateTime startIso, LocalDateTime  endIso) {
        String sql = """
            SELECT COALESCE(SUM(amount),0) as total
            FROM online_bank.transaction
            WHERE initiation_date BETWEEN :start AND :end
              AND amount < 0
        """;
        var params = new MapSqlParameterSource()
                .addValue("start", startIso)
                .addValue("end", endIso);
        Double total = namedJdbc.queryForObject(sql, params, Double.class);
        return total == null ? 0.0 : total;
    }

    @Override
    public List<AccountSummaryDto> topAccountsByBalance(int limit) {
        String sql = """
            SELECT a.id, a.sort_code, a.account_number, a.owner_name, a.current_balance,
                   MAX(t.initiation_date) as last_tx_date
            FROM online_bank.account a
            LEFT JOIN online_bank.transaction t ON t.target_account_id = a.id OR t.source_account_id = a.id
            GROUP BY a.id, a.sort_code, a.account_number, a.owner_name, a.current_balance
            ORDER BY a.current_balance DESC
            LIMIT :limit
        """;
        var params = new MapSqlParameterSource("limit", limit);
        return namedJdbc.query(sql, params, new AccountSummaryRowMapper());
    }

    @Override
    public List<AccountSummaryDto> allAccountSummaries() {
        String sql = """
            SELECT a.id, a.sort_code, a.account_number, a.owner_name, a.current_balance,
                   MAX(t.initiation_date) as last_tx_date
            FROM online_bank.account a
            LEFT JOIN online_bank.transaction t ON t.target_account_id = a.id OR t.source_account_id = a.id
            GROUP BY a.id, a.sort_code, a.account_number, a.owner_name, a.current_balance
            ORDER BY a.owner_name
        """;
        return namedJdbc.query(sql, new AccountSummaryRowMapper());
    }

    @Override
    public Map<String, Object> callDailyProcedure(String date) {
        Map<String, Object> in = new HashMap<>();
        in.put("report_date", date);
        return simpleJdbcCall.execute(in);
    }
}
