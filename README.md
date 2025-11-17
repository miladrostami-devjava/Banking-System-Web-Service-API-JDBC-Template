# Banking System Web Service API JDBC Template

# Banking System — ReportController Documentation

This document explains the functionality of the `ReportController` class within the **Banking System Project**,
specifically designed to demonstrate **JDBC Template** usage for reporting operations.

---

## 📌 Overview

The `ReportController` exposes reporting-related API endpoints under:

```
/api/v1/banking/reports
```

These endpoints allow retrieval of financial summaries, top accounts, totals between date ranges, and daily stored-procedure based reports.

This controller interacts with the `ReportService`, which internally uses **JDBC Template** for optimized, lightweight database access.

---

## 📂 Controller Purpose

The main goals of this controller are:

* Provide reporting APIs for banking data
* Demonstrate real-world **JDBC Template** usage
* Execute SQL queries and stored procedures efficiently
* Return lightweight DTO responses suitable for UI or external APIs

---

## ⚙️ Dependencies

This controller depends on:

* `ReportService` – business logic layer
* `JdbcTemplate` / `SimpleJdbcCall` – for SQL queries & stored procedure execution
* `AccountSummaryDto` – response object
* `LocalDate`, `LocalDateTime` – date input parameters

---

## 🚀 Exposed Endpoints

### 1. **Top Accounts by Balance**

**GET** `/top-accounts?limit=10`

Returns accounts sorted by highest balance. Uses a default limit of `10` if not provided.

**Purpose:** Demonstrates a simple SQL `ORDER BY` with `LIMIT` via JDBC Template.

**Response Example:**

```json
[
  {"accountId": 1, "owner": "John", "balance": 15000.00},
  {"accountId": 2, "owner": "Sara", "balance": 13400.00}
]
```

---

### 2. **Totals for Deposits and Withdrawals in a Period**

**GET** `/totals?start=2024-01-01&end=2024-01-31`

Accepts:

* `start` — LocalDate
* `end` — LocalDate

Internally converts them to `LocalDateTime`, then fetches:

* Total deposits
* Total withdrawals

**Purpose:** Demonstrates date handling + parameter binding to JDBC.

**Response Example:**

```json
{
  "deposits": 157000.00,
  "withdrawals": 92000.00
}
```

---

### 3. **All Account Summaries**

**GET** `/accounts-summaries`

Returns all accounts with basic summary info.

Useful for dashboards and reporting UI.

---

### 4. **Stored Procedure: Daily Report**

**GET** `/daily-proc?date=2024-12-24`

Executes a stored procedure using `SimpleJdbcCall`.

Illustrates how to:

* Pass input params (`report_date`)
* Receive output maps
* Map SQL procedure results to Java objects

**Response Example:**

```json
{
  "transactions": 124,
  "totalDeposits": 12000.0,
  "totalWithdrawals": 3400.0
}
```

---

## 🧠 How Dates Are Processed

* `LocalDate` input is validated via Spring
* Converted to `LocalDateTime` using `.atStartOfDay()`
* End date uses `end.plusDays(1)` to include the full last day
* JDBC receives precise timestamps for queries

---

## 🔌 Lifecycle

`@PostConstruct` logs when the controller is initialized:

```
ReportController loaded!
```

This helps in debugging the startup process.

---

## 📑 Summary

The `ReportController` provides:

* Clean, REST-ful reporting APIs
* Real examples of JDBC Template usage
* Date-range queries
* Stored procedure integration
* DTO-based structured responses

It is an essential part of the Banking System's reporting layer and a practical demonstration for mastering JDBC Template in Spring Boot.

---

If you need README for repository root or additional diagrams (sequence diagrams, 
DB diagrams, flow charts), let me know and I will generate them.




## OPENAPI JSON:  http://localhost:9900/v3/api-docs
## SWAGGER UI: http://localhost:9900/swagger-ui/index.html

