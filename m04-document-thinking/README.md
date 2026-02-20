# M04: Document 思維與基礎建模

## 學習目標

從 RDB 正規化思維轉換至 Document 建模思維。

## 內容

### DOC-01: Document 建模原則

核心原則: 「一起讀取的資料，一起儲存」

#### Embedding vs Referencing 決策矩陣

| 關係類型 | 建議 |
|---------|------|
| 1:1 (經常一起讀取) | Embedding |
| 1:1 (獨立讀取) | Referencing |
| 1:N (數量有限) | Embedding |
| 1:N (數量無限) | Referencing |
| N:M | Referencing |

#### Anti-Patterns
- 過度嵌入
- 無限增長的陣列

### DOC-02: BSON 資料類型與 Java 映射

| BSON Type | Java Type |
|-----------|-----------|
| String | String |
| Int | Integer |
| Long | Long |
| Double | Double |
| Boolean | Boolean |
| Date | java.util.Date / java.time.Instant |
| ObjectId | org.bson.types.ObjectId |
| Decimal128 | java.math.BigDecimal |
| Document | org.springframework.data.mongodb.core.document.Document |

### DOC-03: 金融場景建模實戰

#### 銀行客戶 Profile
```json
{
  "customerId": "C001",
  "name": "張三",
  "kycData": {
    "verified": true,
    "verifiedAt": "2024-01-01"
  },
  "addresses": [
    { "type": "HOME", "city": "台北市", "district": "信義區" }
  ]
}
```

---

## Lab: Embedding vs Referencing 實驗

銀行客戶 + 帳戶建模:
- 方案 A: 帳戶嵌入客戶文件
- 方案 B: 帳戶獨立 Collection + 客戶引用
