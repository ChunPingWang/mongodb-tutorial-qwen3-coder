# M03: 開發環境與測試基礎設施

## 學習目標

- 建立標準化的 MongoDB 開發與測試環境
- 掌握 Testcontainers + MongoDB 測試策略
- 理解 BDD + TDD 雙軌測試流程

## Lab 內容

### LAB-01: 專案骨架建立

建立完整 Gradle 多模組專案結構，驗證 `./gradlew build` 全模組通過，實作第一個 Testcontainers 冒煙測試。

### LAB-02: BDD 基礎架構

Cucumber + Spring Boot 整合設定，撰寫第一個 Feature File。

## 測試執行

```bash
./gradlew :m03-environment-setup:test
```
