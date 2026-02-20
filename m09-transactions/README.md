# M09: Multi-Document Transactions

## 學習目標

理解 MongoDB Transaction 的能力與限制。

## 內容

### DOC-01: MongoDB Transaction 深度解析

- Transaction 在 Replica Set 與 Sharded Cluster 的差異
- Write Concern / Read Concern / Read Preference 三軸配置
- Transaction 的效能影響與使用原則

### DOC-02: Spring @Transactional 與 MongoDB

- `MongoTransactionManager` 配置
- `@Transactional` 在 MongoDB 的行為

---

## Lab: 銀行轉帳交易

### 帳戶間轉帳 Feature

```gherkin
Feature: 帳戶間轉帳
  Scenario: 成功轉帳
    Given 帳戶 "A001" 餘額 50000 元
    And 帳戶 "A002" 餘額 10000 元
    When 從 "A001" 轉帳 20000 元至 "A002"
    Then "A001" 餘額為 30000 元
    And "A002" 餘額為 30000 元
```
