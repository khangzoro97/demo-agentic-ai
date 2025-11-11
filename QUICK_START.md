# Hướng dẫn Nhanh - Todo List App

## Khởi động nhanh với Docker Compose

### Bước 1: Đảm bảo Docker đã được cài đặt

```bash
docker --version
docker-compose --version
```

### Bước 2: Khởi động ứng dụng

```bash
cd demo-agentic-ai
docker-compose up -d
```

Lệnh này sẽ:
- Tạo và khởi động PostgreSQL database
- Build và khởi động Backend (Spring Boot)
- Build và khởi động Frontend (React)

### Bước 3: Kiểm tra services đang chạy

```bash
docker-compose ps
```

Bạn sẽ thấy 3 services:
- `todo-postgres` (port 5432)
- `todo-backend` (port 8080)
- `todo-frontend` (port 3000)

### Bước 4: Truy cập ứng dụng

Mở trình duyệt và truy cập: **http://localhost:3000**

### Bước 5: Sử dụng ứng dụng

1. **Đăng ký tài khoản mới:**
   - Click "Đăng ký ngay"
   - Nhập tên, email và mật khẩu (tối thiểu 8 ký tự)
   - Click "Đăng ký"

2. **Đăng nhập:**
   - Nhập email và mật khẩu đã đăng ký
   - Click "Đăng nhập"

3. **Quản lý nhiệm vụ:**
   - Click "+ Thêm nhiệm vụ" để tạo nhiệm vụ mới
   - Click "Sửa" để chỉnh sửa nhiệm vụ
   - Click checkbox để đánh dấu hoàn thành
   - Click "Xóa" để xóa nhiệm vụ

## Xem logs

```bash
# Xem logs của tất cả services
docker-compose logs -f

# Xem logs của một service cụ thể
docker-compose logs -f backend
docker-compose logs -f frontend
docker-compose logs -f postgres
```

## Dừng ứng dụng

```bash
docker-compose down
```

## Xóa tất cả data (bao gồm database)

```bash
docker-compose down -v
```

## Troubleshooting

### Port đã được sử dụng

Nếu port 3000, 8080, hoặc 5432 đã được sử dụng, bạn có thể thay đổi trong file `docker-compose.yml`:

```yaml
ports:
  - "3001:3000"  # Thay đổi port bên trái
```

### Backend không kết nối được database

Kiểm tra logs:
```bash
docker-compose logs backend
```

Đảm bảo PostgreSQL đã sẵn sàng:
```bash
docker-compose logs postgres
```

### Frontend không kết nối được Backend

Kiểm tra biến môi trường `REACT_APP_API_URL` trong `docker-compose.yml` phải trỏ đúng đến backend URL.

## Chạy Tests

### Backend Tests

```bash
cd backend
mvn test
```

Hoặc trong Docker:
```bash
docker-compose exec backend mvn test
```

## Cấu trúc Agentic AI

Ứng dụng này được xây dựng theo quy trình Agentic AI:

1. **BA Agent** → Tạo requirements (xem `requirements/`)
2. **Dev Agent** → Phát triển code (xem `backend/` và `frontend/`)
3. **Tester Agent** → Tạo tests (xem `backend/src/test/`)

Xem chi tiết trong `README_PROJECT.md`

