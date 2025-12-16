# Report Service

Dịch vụ báo cáo (Reporting) — Bài thực hành số 5

## Mô tả
Dịch vụ độc lập cung cấp báo cáo theo đơn hàng và theo sản phẩm. Hoạt động trên port 8083 và sử dụng cơ sở dữ liệu riêng (reportdb).

## Port & DB
- Port: 8083
- Database: `reportdb` (MySQL) — xem `src/main/resources/application.properties`

## Authentication
Tất cả endpoints dưới `/reports/**` yêu cầu JWT (Bearer token) từ Auth Service.
Header:

```
Authorization: Bearer <jwt-token>
```

Token được kiểm tra bằng cùng `SECRET_KEY` như trong bài thực hành số 2.

## API Endpoints

### Orders reports
- GET /reports/orders — Lấy tất cả báo cáo đơn hàng
- GET /reports/orders/{id} — Lấy chi tiết báo cáo đơn hàng
- POST /reports/orders?orderId={orderId} — Tạo báo cáo cho `orderId` (lấy dữ liệu từ Order Service)
- DELETE /reports/orders/{id} — Xóa báo cáo đơn hàng (kèm xóa các báo cáo sản phẩm liên quan)

### Product reports
- GET /reports/products — Lấy tất cả báo cáo sản phẩm
- GET /reports/products/{id} — Lấy chi tiết báo cáo sản phẩm
- GET /reports/products/by-order/{orderId} — Lấy tất cả báo cáo sản phẩm theo `orderId`
- DELETE /reports/products/{id} — Xóa báo cáo sản phẩm

> NOTE: `POST /reports/products` không cần gọi trực tiếp — product reports được tạo khi gọi `POST /reports/orders`.

## How to run

1. Start Auth Service (port 8080) — để lấy JWT
2. Start Product Service (port 8081) and Order Service (port 8082)
3. Start Report Service:

```powershell
cd report-service
.\gradlew.bat bootRun
```

## Sample requests

Obtain token from Auth Service (example):

```bash
curl -X POST http://localhost:8080/login \
  -H "Content-Type: application/json" \
  -d '{"username":"lap","password":"123"}'
```

Create order report (server will fetch order and product details):

```bash
curl -X POST "http://localhost:8083/reports/orders?orderId=123" \
  -H "Authorization: Bearer <token>"
```

List order reports:

```bash
curl -X GET http://localhost:8083/reports/orders \
  -H "Authorization: Bearer <token>"
```

List product reports:

```bash
curl -X GET http://localhost:8083/reports/products \
  -H "Authorization: Bearer <token>"
```

## Database schema
Bảng `orders_reports` và `product_reports` đã được định nghĩa trong `model/` tương ứng và sẽ được tạo tự động bởi `spring.jpa.hibernate.ddl-auto=update`.

---

Nếu bạn muốn, tôi có thể khởi chạy `report-service` và thực hiện vài request kiểm tra tự động (yêu cầu các services Product/Order/Auth đang chạy).