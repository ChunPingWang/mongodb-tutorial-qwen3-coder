# M01: RDB vs NoSQL 思維轉換

## 學習目標

理解關聯式與文件式資料庫的本質差異，建立正確的選型思維。

## 內容

### DOC-01: Data Model 哲學比較

#### RDB vs MongoDB 核心差異

| 特性 | 關聯式資料庫 (RDB) | 文件資料庫 (MongoDB) |
|------|-------------------|---------------------|
| 資料模型 | 正規化表格 (Tables) | 文件 (Documents) |
| Schema | Schema-on-Write | Schema-on-Read |
| 參照完整性 | FK 約束自動強制 | 需手動管理 |
| 擴展方式 | 垂直擴展 (Scale Up) | 水平擴展 (Scale Out) |
| 查詢語言 | SQL | MongoDB Query API |

#### 建模方式對比

**銀行帳戶 + 交易明細**

RDB (正規化):
```
customers (id, name, email, address_id)
addresses (id, city, district, street)
accounts (id, customer_id, account_number, balance)
transactions (id, account_id, amount, type, created_at)
```

MongoDB (文件模型):
```json
{
  "customerId": "C001",
  "name": "張三",
  "accounts": [
    {
      "accountNumber": "A001",
      "balance": 50000,
      "transactions": [
        { "type": "DEPOSIT", "amount": 50000 },
        { "type": "WITHDRAW", "amount": 5000 }
      ]
    }
  ]
}
```

### DOC-02: CAP 定理與一致性模型

#### ACID vs BASE

| 特性 | ACID (RDB) | BASE (NoSQL) |
|------|------------|---------------|
| 原子性 (Atomicity) | 強一致 | 最終一致 |
| 一致性 (Consistency) | 立即一致 | 基本可用 |
| 隔離性 (Isolation) | 嚴格隔離 | 軟狀態 |
| 持久性 (Durability) | 確保持久 | 可能丟失 |

#### 金融場景分析

- **轉帳場景**: 需要強一致性 (ACID)
- **庫存查詢**: 可接受最終一致性
- **保單狀態**: 需視業務規則決定

### DOC-03: 選型決策框架

#### 何時選擇 MongoDB

- 彈性 schema 需求
- 大量文件/JSON 資料
- 需要水平擴展
- 快速的開發迭代
- 單一集合的豐富查詢需求

#### 何時選擇 RDB

- 複雜的關聯查詢 (JOIN)
- 強一致性要求
- 複雜的交易支援
- 標準化 reporting

---

## Lab: 比較用測試案例

使用 Testcontainers 同時啟動 PostgreSQL + MongoDB，比較相同資料的存取模式。

### 測試場景

```gherkin
Feature: RDB vs MongoDB 比較
  Scenario: 客戶訂單資料存取
    Given 相同的客戶訂單資料
    When 分別存入 RDB 和 MongoDB
    Then 比較查詢效能與彈性
```
