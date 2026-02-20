# M08: Schema Validation 與資料治理

## 學習目標

在 MongoDB 彈性 Schema 中建立適度的資料品質控制。

## 內容

### DOC-01: MongoDB JSON Schema Validation

- `$jsonSchema` 驗證規則定義
- Validation Level: `strict` vs `moderate`
- Validation Action: `error` vs `warn`

### DOC-02: Schema-on-Read vs Schema-on-Write 混合策略

- 金融場景：核心欄位 Schema-on-Write，擴展欄位 Schema-on-Read
- 版本化 Schema：文件中的 `schemaVersion` 欄位

---

## Lab: 金融合規資料驗證

### 保單資料完整性驗證 Feature

```gherkin
Feature: 保單資料完整性驗證
  Scenario: 缺少必要欄位的保單被拒絕
    Given MongoDB Collection 已設定 Schema Validation
    When 嘗試建立缺少投保人資訊的保單
    Then 寫入被拒絕並回傳驗證錯誤
```
