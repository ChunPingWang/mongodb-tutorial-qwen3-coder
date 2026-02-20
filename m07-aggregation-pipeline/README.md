# M07: Aggregation Pipeline

## 學習目標

掌握 MongoDB Aggregation Framework 進行複雜資料分析。

## 內容

### DOC-01: Aggregation Pipeline 概念與階段

- Pipeline 思維：資料流經多個轉換階段
- 核心階段：`$match`, `$group`, `$project`, `$sort`, `$limit`, `$skip`
- 進階階段：`$lookup` (Join), `$unwind`, `$facet`, `$bucket`

### DOC-02: Spring Data MongoDB Aggregation API

- `Aggregation.newAggregation()` 建構器
- `TypedAggregation` 型別安全操作
- `AggregationResults` 結果處理

---

## Lab: 銀行報表 Aggregation

### 月度交易報表 Feature

```gherkin
Feature: 月度交易報表
  Scenario: 帳戶月度收支摘要
    Given 帳戶 "A001" 有 2024 年度的交易記錄
    When 產出月度收支摘要報表
    Then 每月顯示收入總額、支出總額、淨額
```
