# AI 智慧美容工作室管理系統

## 一、專題簡介

本系統以實際美容工作室為應用情境，建置整合式智慧管理平台，協助工作室管理顧客資料、預約、美容服務紀錄、產品銷售、庫存及營運資訊。

系統採用 Monorepo 與微服務架構，將不同業務功能拆分為獨立服務，以提升系統的可維護性、擴充性及後續整合能力。

未來預計導入 AI 智慧助理，協助工作室進行營運資料查詢與資訊管理，逐步實現美容工作室營運流程數位化。

## 二、系統核心功能

- 顧客資料管理
- 員工帳號與角色權限管理
- 美容服務項目管理
- 預約管理
- 清粉刺與臉部保養紀錄
- 包套購買及扣堂管理
- 保養產品與庫存管理
- 商品銷售與優惠活動
- LINE 預約通知及提醒（後續規劃）
- AI 智慧助理（後續規劃）

## 三、系統架構

本專題採用 Monorepo + Microservices 架構，將系統依照不同業務職責拆分為獨立模組。

### 1. Common Security

負責共用安全機制：

- 使用者與角色實體
- Spring Security 共用設定
- 使用者身分驗證服務

### 2. Customer Service

負責顧客與員工相關業務：

- 顧客 CRUD
- 顧客軟刪除及還原
- 員工帳號管理
- 基本角色與權限管理
- RESTful API
- Swagger API 文件

### 3. Product Service

負責商品與美容服務相關業務：

- 商品管理初步架構
- 商品狀態管理
- 美容服務項目管理
- 商品 API 初步建立

### 4. Database

使用 MySQL 8.4 作為主要資料庫，透過 Docker Volume 持久化保存資料，確保資料在容器重新啟動後仍能保留。

## 四、技術架構

| 技術 | 用途 |
|---|---|
| Java 21 | 主要開發語言 |
| Spring Boot 4 | 後端框架 |
| Spring Data JPA | ORM 與資料存取 |
| Spring Security | 身分驗證與權限管理 |
| MySQL 8.4 | 關聯式資料庫 |
| Docker Compose | 容器化環境管理 |
| Maven | 專案建置 |
| Swagger / OpenAPI | API 文件 |
| GitHub | 版本控制 |

未來預計導入 Spring AI 與 Ollama，建置 AI 智慧助理功能。

## 五、目前開發進度

### 已完成

- Monorepo 專案結構建立
- 系統架構及 ER 圖初步設計
- Docker Compose 與 MySQL 環境建置
- Common Security 共用安全模組
- Customer Service 基本架構
- 顧客新增、查詢、修改及軟刪除
- 顧客資料還原
- 員工帳號管理
- 基本角色與權限管理
- Product Service 初步架構
- GitHub 版本控制

### 開發中

- 商品管理功能
- 商品庫存管理
- 商品銷售與訂單管理
- 美容服務與預約管理
- 美容紀錄與歷程追蹤
- 角色權限細部調整

### 後續規劃

- LINE Messaging API 整合
- 線上預約及通知
- 預約前提醒機制
- 美容服務追蹤與品質管理
- 庫存警示
- AI 智慧助理
- 營運報表與數據分析

## 六、專案文件

- `docs/architecture.md`：系統架構決策文件
- `docs/diagrams/customer-service.mmd`：顧客服務 ER 圖
- `docs/diagrams/product-service.mmd`：產品服務 ER 圖
- `docs/diagrams/README.md`：ER 圖說明
- `beauty_studio_erd.mwb`：資料庫 ER 模型

## 七、開發環境與安全管理

本專案使用 Java 21、Spring Boot、MySQL 及 Docker Compose 建置。

資料庫密碼及環境變數使用本機 `.env` 管理，並透過 `.gitignore` 排除機密設定，避免將真實密碼及敏感資訊提交至 GitHub。

## 八、專案目標

本專題希望將美容工作室日常營運流程數位化，透過微服務架構整合顧客管理、預約、美容紀錄、產品銷售與庫存管理。

未來逐步導入 LINE 通知、AI 智慧助理及營運數據分析，建立一套兼具實用性、擴充性與智慧化管理能力的美容工作室管理平台。

## License

Academic Project