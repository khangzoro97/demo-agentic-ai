# Demo Agentic AI trong Quy trình Sản xuất Phần mềm

## Tổng quan

Dự án này mô phỏng một quy trình sản xuất phần mềm sử dụng Agentic AI, trong đó các Agent thông minh tự động hợp tác với nhau để hoàn thành các nhiệm vụ từ thu thập yêu cầu đến phát triển và kiểm thử.

## Kiến trúc Agentic AI

Quy trình được chia thành 3 Agent chính, mỗi Agent có vai trò và trách nhiệm riêng biệt:

```
┌─────────────┐
│  BA Agent   │  (Business Analyst)
│             │  Thu thập và phân tích yêu cầu
└──────┬──────┘
       │
       │ Requirements & Test Scenarios
       │
       ▼
┌─────────────┐         ┌─────────────┐
│ Dev Agent   │◄────────┤ Tester Agent│
│             │         │             │
│ Fullstack   │         │ Testing &   │
│ Developer   │────────►│ QA          │
└─────────────┘         └─────────────┘
   Code & Docs          Bug Reports
```

## Các Agent trong Hệ thống

### 1. BA Agent (Business Analyst Agent)
**File:** `BA_Agent.md`

**Vai trò:** Thu thập, phân tích và tài liệu hóa yêu cầu từ stakeholders.

**Nhiệm vụ chính:**
- Thu thập yêu cầu từ nhiều nguồn
- Phân tích và làm rõ yêu cầu
- Tạo user stories và requirements documents
- Tạo test scenarios cho Tester Agent

**Output chính:**
- Requirements Specification Document (RSD)
- User Stories với acceptance criteria
- API specifications
- Test scenarios

### 2. Dev Agent (Fullstack Developer Agent)
**File:** `Dev_Agent.md`

**Vai trò:** Phát triển ứng dụng fullstack với backend (Spring Boot) và frontend (ReactJS).

**Nhiệm vụ chính:**
- Phân tích requirements từ BA Agent
- Thiết kế kiến trúc và database schema
- Phát triển backend API với Java Spring Boot
- Phát triển frontend với ReactJS
- Cấu hình Docker và Docker Compose
- Tạo unit tests và API documentation

**Output chính:**
- Source code (backend + frontend)
- Docker Compose configuration
- API documentation (Swagger/OpenAPI)
- Unit tests
- Database schema và migrations

### 3. Tester Agent (Tester Agent)
**File:** `Tester_Agent.md`

**Vai trò:** Kiểm thử ứng dụng với các loại test khác nhau.

**Nhiệm vụ chính:**
- Phân tích requirements và test scenarios
- Tạo và thực thi unit tests (JUnit, Jest)
- Tạo và thực thi integration tests
- Tạo và thực thi E2E tests với Selenium
- Phát hiện bugs và tạo bug reports
- Tạo test reports và coverage metrics

**Output chính:**
- Test suites (unit, integration, E2E)
- Bug reports
- Test execution reports
- Coverage reports

## Quy trình Hợp tác Agentic

### Workflow Tổng thể

```
1. BA Agent
   │
   ├─► Thu thập yêu cầu từ stakeholders
   ├─► Phân tích và làm rõ yêu cầu
   ├─► Tạo Requirements Specification Document (RSD)
   ├─► Tạo User Stories với acceptance criteria
   └─► Tạo Test Scenarios
       │
       ├─► Gửi RSD và User Stories ──► Dev Agent
       └─► Gửi Test Scenarios ───────► Tester Agent

2. Dev Agent
   │
   ├─► Nhận RSD từ BA Agent
   ├─► Phân tích và thiết kế kiến trúc
   ├─► Phát triển Backend (Spring Boot)
   ├─► Phát triển Frontend (ReactJS)
   ├─► Cấu hình Docker Compose
   ├─► Tạo Unit Tests
   └─► Tạo API Documentation
       │
       ├─► Gửi Code Repository ──────► Tester Agent
       ├─► Gửi API Documentation ────► Tester Agent
       └─► Gửi Clarification Requests ─► BA Agent (nếu cần)

3. Tester Agent
   │
   ├─► Nhận Test Scenarios từ BA Agent
   ├─► Nhận Code từ Dev Agent
   ├─► Tạo và thực thi Unit Tests
   ├─► Tạo và thực thi Integration Tests
   ├─► Tạo và thực thi E2E Tests (Selenium)
   ├─► Phát hiện Bugs
   └─► Tạo Test Reports
       │
       ├─► Gửi Bug Reports ──────────► Dev Agent
       ├─► Gửi Test Reports ─────────► Dev Agent
       └─► Gửi Testability Feedback ─► BA Agent

4. Dev Agent (Bug Fixing)
   │
   ├─► Nhận Bug Reports từ Tester Agent
   ├─► Fix bugs
   └─► Gửi Fixed Code ──────────────► Tester Agent

5. Tester Agent (Verification)
   │
   ├─► Verify bug fixes
   └─► Gửi Verification Results ────► Dev Agent
```

### Cơ chế Giao tiếp giữa các Agent

Các Agent giao tiếp với nhau thông qua các file JSON/YAML có cấu trúc:

#### BA Agent → Dev Agent
```json
{
  "requirement_id": "REQ-001",
  "title": "User Authentication - Login",
  "api_specifications": {
    "endpoint": "/api/auth/login",
    "method": "POST",
    "request": {...},
    "response": {...}
  }
}
```

#### BA Agent → Tester Agent
```json
{
  "test_scenarios": [
    {
      "scenario_id": "TS-001",
      "description": "Successful login",
      "expected_result": "..."
    }
  ]
}
```

#### Dev Agent → Tester Agent
```yaml
# API Documentation (OpenAPI/Swagger)
openapi: 3.0.0
paths:
  /api/auth/login:
    post: {...}
```

#### Tester Agent → Dev Agent
```json
{
  "bug_id": "BUG-001",
  "title": "Error message not displayed",
  "severity": "Medium",
  "steps_to_reproduce": [...],
  "expected_result": "...",
  "actual_result": "..."
}
```

## Ví dụ Kịch bản Hoàn chỉnh

### Kịch bản: Phát triển tính năng "Đăng nhập người dùng"

#### Bước 1: BA Agent thu thập yêu cầu
- Input: "Tôi muốn người dùng có thể đăng nhập bằng email và mật khẩu"
- BA Agent phân tích và làm rõ yêu cầu
- BA Agent tạo User Story và RSD

#### Bước 2: BA Agent gửi output
- Gửi RSD cho Dev Agent
- Gửi Test Scenarios cho Tester Agent

#### Bước 3: Dev Agent phát triển
- Nhận RSD từ BA Agent
- Thiết kế database schema (users table)
- Implement backend API: `POST /api/auth/login`
- Implement frontend Login component
- Cấu hình Docker Compose
- Tạo unit tests

#### Bước 4: Dev Agent gửi output
- Gửi code repository cho Tester Agent
- Gửi API documentation cho Tester Agent

#### Bước 5: Tester Agent kiểm thử
- Nhận Test Scenarios từ BA Agent
- Nhận Code từ Dev Agent
- Tạo và chạy unit tests (JUnit, Jest)
- Tạo và chạy integration tests
- Tạo và chạy E2E tests với Selenium
- Phát hiện bug: "Error message không hiển thị khi email không tồn tại"

#### Bước 6: Tester Agent gửi Bug Report
- Gửi bug report cho Dev Agent

#### Bước 7: Dev Agent fix bug
- Nhận bug report
- Fix bug trong frontend code
- Gửi fixed code cho Tester Agent

#### Bước 8: Tester Agent verify
- Verify bug fix
- Gửi verification result cho Dev Agent

#### Kết quả: Tính năng hoàn chỉnh và đã được test

## Lợi ích của Agentic AI trong Quy trình Phát triển

1. **Tự động hóa:** Các Agent tự động xử lý các nhiệm vụ lặp đi lặp lại
2. **Hiệu quả:** Giảm thời gian từ requirements đến deployment
3. **Chất lượng:** Tự động phát hiện bugs và đảm bảo test coverage
4. **Nhất quán:** Tài liệu và code được tạo theo chuẩn nhất quán
5. **Khả năng mở rộng:** Dễ dàng thêm các Agent mới vào quy trình
6. **Truy vết:** Tất cả giao tiếp giữa các Agent được ghi lại

## Cấu trúc Thư mục

```
demo-agentic-ai/
├── README.md              # File này - Tổng quan về quy trình
├── BA_Agent.md            # Mô tả Business Analyst Agent
├── Dev_Agent.md           # Mô tả Fullstack Developer Agent
└── Tester_Agent.md        # Mô tả Tester Agent
```

## Công nghệ Sử dụng

### Backend
- Java 17+
- Spring Boot 3.x
- Spring Security
- PostgreSQL/MySQL
- JUnit 5
- Docker

### Frontend
- React 18+
- TypeScript
- Jest
- React Testing Library
- Docker

### Testing
- JUnit 5 (Backend)
- Jest (Frontend)
- Selenium (E2E)
- TestContainers (Integration)

### DevOps
- Docker
- Docker Compose
- Git

## Mở rộng trong Tương lai

Có thể mở rộng hệ thống với các Agent bổ sung:

1. **DevOps Agent:** Tự động hóa CI/CD, deployment
2. **Security Agent:** Phân tích bảo mật và vulnerability scanning
3. **Performance Agent:** Tối ưu hóa hiệu suất và load testing
4. **Documentation Agent:** Tự động tạo tài liệu kỹ thuật
5. **Code Review Agent:** Tự động review code và đề xuất cải thiện

## Kết luận

Mô hình Agentic AI này minh họa cách các Agent thông minh có thể tự động hợp tác để hoàn thành một quy trình phát triển phần mềm phức tạp. Mỗi Agent có vai trò riêng biệt nhưng làm việc cùng nhau để đạt được mục tiêu chung: tạo ra phần mềm chất lượng cao một cách hiệu quả.

Bằng cách tự động hóa các nhiệm vụ lặp đi lặp lại và tạo ra các giao tiếp có cấu trúc giữa các Agent, quy trình phát triển trở nên nhanh hơn, nhất quán hơn và ít lỗi hơn.

