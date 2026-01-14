# Todo List Application - Demo Agentic AI

Ứng dụng quản lý nhiệm vụ (To-Do List) được xây dựng theo quy trình Agentic AI với sự hợp tác tự động giữa các Agent: BA Agent, Dev Agent, và Tester Agent.

## Tính năng

- ✅ Đăng ký và đăng nhập người dùng
- ✅ Tạo, xem, sửa, xóa nhiệm vụ
- ✅ Đánh dấu nhiệm vụ đã hoàn thành
- ✅ Giao diện hiện đại và thân thiện

## Kiến trúc

### Backend
- **Framework**: Spring Boot 3.2.0
- **Database**: PostgreSQL 15
- **Security**: JWT Authentication
- **Language**: Java 17

### Frontend
- **Framework**: React 18
- **Build Tool**: Vite
- **Routing**: React Router
- **HTTP Client**: Axios

### Infrastructure
- **Containerization**: Docker & Docker Compose
- **Database**: PostgreSQL container

## Cấu trúc Project

```
demo-agentic-ai/
├── requirements/              # BA Agent outputs
│   ├── US-001_User_Login_Requirement.json
│   ├── US-002_User_Registration_Requirement.json
│   ├── US-003_Task_Management_Requirement.json
│   └── Test_Scenarios.json
├── backend/                  # Dev Agent - Backend implementation
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/todo/
│   │   │   └── resources/
│   │   └── test/
│   ├── pom.xml
│   └── Dockerfile
├── frontend/                 # Dev Agent - Frontend implementation
│   ├── src/
│   │   ├── components/
│   │   ├── context/
│   │   └── api/
│   ├── package.json
│   └── Dockerfile
├── docker-compose.yml        # Dev Agent - Infrastructure setup
└── README_PROJECT.md
```

## Yêu cầu hệ thống

- Docker và Docker Compose
- Java 17+ (nếu chạy backend trực tiếp)
- Node.js 18+ (nếu chạy frontend trực tiếp)

## Cách chạy ứng dụng

### Sử dụng Docker Compose (Khuyến nghị)

1. **Clone repository và di chuyển vào thư mục project:**
```bash
cd demo-agentic-ai
```

2. **Khởi động tất cả services:**
```bash
docker-compose up -d
```

3. **Truy cập ứng dụng:**
   - Frontend: http://localhost:3000
   - Backend API: http://localhost:8080/api

4. **Dừng services:**
```bash
docker-compose down
```

### Chạy riêng lẻ (Development)

#### Backend

```bash
cd backend
mvn spring-boot:run
```

Backend sẽ chạy tại: http://localhost:8080

#### Frontend

```bash
cd frontend
npm install
npm run dev
```

Frontend sẽ chạy tại: http://localhost:3000

## API Endpoints

### Authentication

- `POST /api/auth/register` - Đăng ký người dùng mới
- `POST /api/auth/login` - Đăng nhập

### Tasks (Yêu cầu JWT token)

- `GET /api/tasks` - Lấy danh sách tất cả nhiệm vụ
- `POST /api/tasks` - Tạo nhiệm vụ mới
- `PUT /api/tasks/{id}` - Cập nhật nhiệm vụ
- `DELETE /api/tasks/{id}` - Xóa nhiệm vụ

## Quy trình Agentic AI

### 1. BA Agent
- Thu thập và phân tích yêu cầu
- Tạo requirements specification documents
- Tạo test scenarios

**Output**: Files trong thư mục `requirements/`

### 2. Dev Agent
- Phân tích requirements từ BA Agent
- Thiết kế database schema và API
- Phát triển backend với Spring Boot
- Phát triển frontend với ReactJS
- Cấu hình Docker Compose

**Output**: Source code trong `backend/` và `frontend/`

### 3. Tester Agent
- Phân tích test scenarios từ BA Agent
- Tạo unit tests cho backend và frontend
- Tạo integration tests
- Tạo test reports

**Output**: Test files trong `backend/src/test/`

## Testing

### Chạy Backend Tests

```bash
cd backend
mvn test
```

### Test Coverage

Các test cases bao gồm:
- Unit tests cho services
- Integration tests cho controllers
- Test scenarios từ BA Agent

## Cấu hình

### Environment Variables

**Backend** (trong `docker-compose.yml` hoặc `application.properties`):
- `SPRING_DATASOURCE_URL`: Database connection URL
- `SPRING_DATASOURCE_USERNAME`: Database username
- `SPRING_DATASOURCE_PASSWORD`: Database password
- `JWT_SECRET`: Secret key cho JWT token
- `JWT_EXPIRATION`: Thời gian hết hạn của JWT (milliseconds)

**Frontend**:
- `REACT_APP_API_URL`: Backend API URL (mặc định: http://localhost:8080/api)

## Database Schema

### Users Table
- `id` (BIGSERIAL PRIMARY KEY)
- `email` (VARCHAR, UNIQUE, NOT NULL)
- `password_hash` (VARCHAR, NOT NULL)
- `name` (VARCHAR, NOT NULL)
- `created_at` (TIMESTAMP)

### Tasks Table
- `id` (BIGSERIAL PRIMARY KEY)
- `title` (VARCHAR(200), NOT NULL)
- `description` (VARCHAR(1000))
- `completed` (BOOLEAN, DEFAULT FALSE)
- `user_id` (BIGINT, FOREIGN KEY)
- `created_at` (TIMESTAMP)
- `updated_at` (TIMESTAMP)

## Bảo mật

- Mật khẩu được mã hóa bằng BCrypt
- JWT token cho authentication
- CORS được cấu hình cho frontend
- Input validation trên cả backend và frontend

## Phát triển tiếp theo

Có thể mở rộng với:
- Quên mật khẩu
- Xác thực 2 yếu tố (2FA)
- Phân loại nhiệm vụ (categories)
- Thời hạn và nhắc nhở
- Tìm kiếm và lọc nhiệm vụ
- Export/Import nhiệm vụ

## Tác giả

Demo Agentic AI - Mô phỏng quy trình phát triển phần mềm với AI Agents

## License

MIT

