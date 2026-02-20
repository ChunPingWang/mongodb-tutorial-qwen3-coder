# MongoDB for Java Spring Developers — 完整教學課程

## 課程概述

本專案提供 MongoDB 與 Spring Boot 整合的完整教學，採用 Test-First 教學法，透過情境驅動的方式（金融、保險、電商）幫助具備 RDB 經驗的 Java 開發人員掌握 MongoDB。

## 技術棧

- Java 23
- Spring Boot 4
- Gradle (多模組專案)
- Testcontainers
- MongoDB 7+
- Cucumber (BDD)
- AssertJ

## 專案結構

```
mongodb-spring-course/
├── build.gradle.kts              # Root build config
├── settings.gradle.kts         # Include all sub-modules
├── buildSrc/                    # Convention plugin
├── m01-rdb-vs-nosql/           # Phase 1: 基礎建設與思維轉換
├── m02-nosql-landscape/
├── m03-environment-setup/
├── m04-document-thinking/
├── m05-spring-data-crud/        # Phase 2: Spring Data MongoDB 核心
├── m06-query-dsl/
├── m07-aggregation-pipeline/
├── m08-schema-validation/
├── m09-transactions/
├── m10-ddd-aggregate-modeling/  # Phase 3: 領域驅動與進階建模
├── m11-polymorphism-inheritance/
├── m12-event-sourcing/
├── m13-cqrs-read-model/
├── m14-saga-pattern/
├── m15-indexing-performance/   # Phase 4: 效能、可觀測性與維運
├── m16-change-streams/
├── m17-observability/
├── m18-migration-versioning/
├── m19-banking-capstone/        # Phase 5: 整合專案
├── m20-insurance-capstone/
└── m21-ecommerce-capstone/
```

## 建置與測試

```bash
# 建置所有模組
./gradlew build

# 執行特定模組測試
./gradlew :m05-spring-data-crud:test

# 執行所有測試
./gradlew test
```

## 教學階段

| Phase | 主題 | 難度 |
|-------|------|------|
| Phase 1 | 基礎建設與思維轉換 | ★☆☆ |
| Phase 2 | Spring Data MongoDB 核心 | ★★☆ |
| Phase 3 | 領域驅動與進階建模 | ★★★ |
| Phase 4 | 效能、可觀測性與維運 | ★★★ |
| Phase 5 | 整合專案與架構決策 | ★★★ |

## 授權

內部教育訓練使用
