# AI 智慧美容工作室管理系統

## 專題簡介

本系統以實際美容工作室為應用情境，
整合客戶管理、預約管理、美容服務、
包套課程、產品庫存及節慶優惠活動。

後續將導入 AI 智慧助理，
協助客戶服務及工作室營運資料查詢。

## 核心功能

- 客戶資料管理
- 美容服務及預約管理
- 清粉刺與臉部保養紀錄
- 包套購買及扣堂管理
- 美容教學課程管理
- 保養產品及庫存管理
- 節慶優惠活動管理
- AI 智慧助理（後續擴充）

## 系統架構

本專題採用 Monorepo 與微服務架構。

### Customer Service
負責客戶、預約、美容紀錄及包套使用紀錄。

### Product Service
負責美容服務項目、產品、庫存、
包套方案及優惠活動。

## 技術規劃

- Java
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Docker Compose
- GitHub
- Spring AI（後續擴充）

## 專案文件

- docs/architecture.md：系統架構決策文件
- docs/diagrams/customer-service.mmd：客戶服務 ER 圖
- docs/diagrams/product-service.mmd：產品服務 ER 圖
- docs/diagrams/README.md：ER 圖說明

## 開發進度

目前進行第一階段：架構與骨架。

包套期限、轉讓、退款及優惠併用規則，
待工作室管理者確認後更新。

## License

Academic Project
