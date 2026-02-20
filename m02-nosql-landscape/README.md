# M02: NoSQL 版圖 - MongoDB vs Redis vs Cassandra

## 學習目標

掌握不同 NoSQL 資料庫的定位與適用場景。

## 內容

### DOC-01: NoSQL 四大類型全景圖

| 類型 | 代表產品 | 特性 | 適用場景 |
|------|---------|------|---------|
| Document Store | MongoDB | 彈性結構、Ad-hoc Query | CMS、目錄、客戶資料 |
| Key-Value | Redis | 極速存取、快取 | 快取、Session、排行榜 |
| Wide-Column | Cassandra | 高寫入吞吐 | IoT 時序、日誌 |
| Graph | Neo4j | 關係遍歷 | 社群網路、推薦系統 |

### DOC-02: MongoDB vs Redis vs Cassandra 深度比較

| 維度 | MongoDB | Redis | Cassandra |
|------|---------|-------|-----------|
| 資料模型 | Document (BSON) | Key-Value / 資料結構 | Wide-Column |
| 查詢能力 | 豐富 | 簡單 | 類 SQL |
| 一致性 | 可調 | 強一致/最終一致 | 可調 |
| 擴展方式 | Sharding | Cluster | Consistent Hashing |
| 寫入效能 | 中高 | 極高 | 極高 |
| 適用場景 | 通用文件 | 快取/即時 | 高寫入量 |

### DOC-03: Polyglot Persistence 架構

金融場景混合架構:
- 核心帳務: RDB
- 客戶 360: MongoDB
- 即時風控: Redis
- 交易日誌: Cassandra

---

## Lab: NoSQL 併行測試

使用 Testcontainers 啟動 MongoDB + Redis，測試 Cache-Aside Pattern。
