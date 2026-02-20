# M06: 查詢 DSL 與方法名稱推導

## 學習目標

精通 Spring Data MongoDB 的多種查詢方式。

## 內容

### DOC-01: 查詢方法四層體系

- Level 1: Method Name Derivation (`findByStatusAndAmountGreaterThan`)
- Level 2: `@Query` 手寫 JSON Query
- Level 3: `Criteria` API 動態組合
- Level 4: `MongoTemplate` + `Query` 物件完全控制

### DOC-02: 複雜查詢模式

- 巢狀文件查詢 (`address.city`)
- 陣列查詢 (`$elemMatch`, `$all`, `$in`)
- 正則表達式查詢
- 地理空間查詢
- 全文搜尋 (Text Index)

---

## Lab: 銀行交易查詢

### 交易記錄查詢 Feature

```gherkin
Feature: 交易記錄查詢
  Scenario: 依日期區間查詢交易
    Given 帳戶 "A001" 有 100 筆交易記錄
    When 查詢 2024-01-01 至 2024-03-31 的交易
    Then 回傳該區間內的交易記錄
```
