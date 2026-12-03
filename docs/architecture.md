# AI 智慧美容工作室管理系統
# Architecture Decision Document v1

## 1. 系統情境說明

本系統主要提供美容工作室使用，協助管理日常營運流程。

核心業務包含：
- 客戶基本資料管理
- 美容服務與預約管理
- 臉部清潔、清粉刺及臉部按摩紀錄
- 包套方案及剩餘堂數管理
- 美容教學課程及學員管理
- 保養產品及庫存管理
- 節慶優惠及促銷活動管理
- AI 智慧客服及營運資料查詢（後續階段）

## 2. 使用者角色

### 2.1 工作室管理者
- 管理客戶資料
- 管理美容服務及預約
- 管理包套及優惠活動
- 管理產品及庫存
- 查詢營運資料

### 2.2 美容服務人員
- 查詢客戶資料
- 查看每日預約
- 登記服務紀錄
- 登記包套使用次數

### 2.3 客戶
- 查詢服務項目
- 提出預約需求
- 查詢課程及優惠資訊

## 3. 微服務拆分與理由

### 3.1 Customer Service

負責客戶及美容服務相關業務。

主要範圍：
- Customers
- Appointments
- Treatment Records
- Customer Packages
- Package Redemptions

拆分理由：
客戶、預約及服務紀錄具有高度業務關聯，
適合集中管理於客戶服務領域。

### 3.2 Product Service

負責產品、服務目錄及銷售活動。

主要範圍：
- Services Catalog
- Products
- Inventory
- Package Definitions
- Promotions

拆分理由：
產品、庫存、服務定價及優惠活動
屬於工作室商品與營運目錄管理範圍。

### 3.3 後續擴充服務

- Course Service：教學課程及學員管理
- AI Assistant Service：AI 客戶服務及營運查詢
- API Gateway：統一 API 入口

以上服務不納入第一階段必須啟動的兩個核心服務。

## 4. 資料庫初步設計

### 4.1 Customer Service 資料

- customers
- appointments
- treatment_records
- customer_packages
- package_redemptions

### 4.2 Product Service 資料

- services
- products
- inventory
- package_definitions
- promotions
- promotion_items

### 4.3 Course Service 後續資料

- courses
- students
- course_enrollments

### 4.4 包套規則待確認

以下業務規則尚待工作室管理者確認：
- 包套有效期限
- 包套是否可以轉讓
- 包套退款規則
- 包套升級規則
- 預約取消是否扣堂
- 包套與節慶優惠是否可以併用

第一階段先保留彈性設計，不預設上述規則。

## 5. API 初步規劃

### Customer Service

| Method | API | 說明 |
|---|---|---|
| GET | /api/customers | 查詢客戶 |
| POST | /api/customers | 新增客戶 |
| GET | /api/customers/{id} | 查詢單一客戶 |
| GET | /api/appointments | 查詢預約 |
| POST | /api/appointments | 建立預約 |
| GET | /api/health | 健康檢查 |

### Product Service

| Method | API | 說明 |
|---|---|---|
| GET | /api/products | 查詢產品 |
| POST | /api/products | 新增產品 |
| GET | /api/services | 查詢美容服務 |
| GET | /api/promotions | 查詢優惠活動 |
| GET | /api/health | 健康檢查 |

## 6. 微服務設計模式

第一階段預計採用：

1. Database per Service：
   各微服務擁有自己的資料表及資料存取邊界。

2. API Composition：
   後續透過 API 整合不同服務的查詢結果。

3. Event-Driven Architecture：
   預留事件通知機制，後續可使用 RabbitMQ。

4. API Gateway：
   後續統一管理外部 API 請求。

5. Health Check：
   提供健康檢查端點，方便 Docker 監控服務狀態。

## 7. 技術選型

- Java
- Spring Boot
- Spring Data JPA
- Spring Boot Actuator
- PostgreSQL
- Docker Compose
- Maven
- GitHub

## 8. 第一階段交付範圍

- 架構決策文件 v1
- Monorepo 專案結構
- 至少兩個可啟動的 Spring Boot 服務
- Docker Compose 與 PostgreSQL
- Volume 資料持久化
- 核心 Entity 與 Repository
- 關聯映射與測試資料
- 健康檢查 HTTP 200

## 9. 待確認事項

包套及節慶優惠的詳細商業規則，
將於與工作室管理者確認後更新文件。
