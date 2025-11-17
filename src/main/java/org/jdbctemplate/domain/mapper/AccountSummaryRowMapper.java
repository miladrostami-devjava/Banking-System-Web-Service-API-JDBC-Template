package org.jdbctemplate.domain.mapper;



import org.jdbctemplate.domain.dto.AccountSummaryDto;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

public class AccountSummaryRowMapper implements RowMapper<AccountSummaryDto> {
    @Override
    public AccountSummaryDto mapRow(ResultSet rs, int rowNum) throws SQLException {
        Long id = rs.getLong("id");
        String sortCode = rs.getString("sort_code");
        String accountNumber = rs.getString("account_number");
        String ownerName = rs.getString("owner_name");
        double balance = rs.getDouble("current_balance");
        Timestamp lastTs = rs.getTimestamp("last_tx_date");
        String last = lastTs != null ? lastTs.toInstant().toString() : null;
        return new AccountSummaryDto(id, sortCode, accountNumber, ownerName, balance, last);
    }
}
