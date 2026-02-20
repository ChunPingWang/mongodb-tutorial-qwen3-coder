# M05: Spring Data MongoDB CRUD 操作

## 學習目標

掌握 Spring Data MongoDB 的基本 CRUD 操作。

## 內容

### DOC-01: Spring Data MongoDB Repository 體系

- `MongoRepository` vs `ReactiveMongoRepository`
- `MongoTemplate` 底層操作
- 自訂 Repository 實作 (Fragment Interface Pattern)
- `@Document`, `@Id`, `@Field`, `@Indexed` 等核心註解

### DOC-02: OOP 與 DDD 映射策略

- Entity vs Value Object 在 MongoDB 的表現
- Aggregate Root → Collection 的映射規則
- Java Record 作為 Value Object 的最佳實踐
- `@PersistenceCreator` 與不可變物件

---

## Lab: 銀行帳戶 CRUD

### 銀行帳戶管理 Feature

```gherkin
Feature: 銀行帳戶管理
  Scenario: 開立新帳戶
    Given 客戶 "張三" 已通過 KYC 驗證
    When 開立活期存款帳戶 初始餘額 10000 元
    Then 帳戶狀態為 ACTIVE
    And 帳戶餘額為 10000 元
```

### 實作內容

- `BankAccount` Aggregate Root
- `Money` Value Object
- `BankAccountRepository`
- `BankAccountService`
