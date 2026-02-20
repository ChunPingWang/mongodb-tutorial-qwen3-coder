# M10: DDD Aggregate 建模

## 學習目標

將 DDD Aggregate Pattern 落實於 MongoDB Document 設計。

## 內容

### DOC-01: Aggregate Root 與 MongoDB Collection 映射
- Aggregate 邊界 = Document 邊界 = Transaction 邊界
- Aggregate 內部一致性保證
- Aggregate 間的最終一致性

### DOC-02: Hexagonal Architecture + MongoDB
- Port: Repository Interface (Domain Layer)
- Adapter: Spring Data MongoDB Repository (Infrastructure Layer)

---

## Lab: 銀行貸款申請 Aggregate
