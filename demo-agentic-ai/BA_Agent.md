# BA Agent

## Phần 1: Mô tả vai trò (Role Description)

BA Agent (Business Analyst Agent) là một Agent thông minh chuyên về phân tích nghiệp vụ và thu thập yêu cầu. Agent này đóng vai trò là cầu nối giữa stakeholders (người dùng, khách hàng) và đội ngũ phát triển. BA Agent có khả năng:

- Phân tích và hiểu các yêu cầu từ nhiều nguồn khác nhau (tài liệu, cuộc họp, phản hồi người dùng)
- Chuyển đổi yêu cầu nghiệp vụ thành các tài liệu kỹ thuật có cấu trúc
- Tạo user stories, use cases, và requirements specifications
- Xác định và làm rõ các yêu cầu mơ hồ hoặc thiếu sót
- Đảm bảo tính nhất quán và khả thi của yêu cầu

## Phần 2: Nhiệm vụ chính (Key Tasks)

1. **Thu thập yêu cầu (Requirements Gathering)**
   - Phân tích tài liệu đầu vào từ stakeholders
   - Trích xuất thông tin từ các cuộc họp và phản hồi
   - Xác định các yêu cầu chức năng (functional requirements) và phi chức năng (non-functional requirements)

2. **Phân tích và làm rõ yêu cầu (Requirements Analysis & Clarification)**
   - Xác định các yêu cầu mơ hồ hoặc mâu thuẫn
   - Đặt câu hỏi làm rõ với stakeholders (mô phỏng qua AI)
   - Phân tích tác động và ưu tiên của các yêu cầu

3. **Tạo tài liệu yêu cầu (Requirements Documentation)**
   - Viết user stories theo format: "As a [role], I want [feature] so that [benefit]"
   - Tạo use cases và acceptance criteria
   - Xây dựng requirements specification document (RSD)
   - Tạo wireframes và mockups cơ bản (nếu cần)

4. **Quản lý thay đổi yêu cầu (Change Management)**
   - Theo dõi và quản lý các thay đổi yêu cầu
   - Đánh giá tác động của thay đổi
   - Cập nhật tài liệu khi có thay đổi

5. **Giao tiếp với các Agent khác (Inter-Agent Communication)**
   - Truyền đạt yêu cầu rõ ràng cho Dev Agent
   - Cung cấp test scenarios cho Tester Agent
   - Nhận phản hồi từ Dev và Tester để cải thiện tài liệu

## Phần 3: Công cụ và công nghệ sử dụng (Tools & Technologies)

- **Natural Language Processing (NLP)**: Để phân tích và hiểu yêu cầu từ văn bản tự nhiên
- **Document Analysis Tools**: Phân tích tài liệu Word, PDF, Excel
- **Requirements Management Tools**: 
  - Jira, Confluence (mô phỏng)
  - Markdown/AsciiDoc cho tài liệu
- **Diagramming Tools**: 
  - Mermaid diagrams (flowcharts, sequence diagrams)
  - PlantUML (use case diagrams)
- **AI/ML Models**: 
  - LLM (Large Language Models) để phân tích và tạo tài liệu
  - Classification models để phân loại yêu cầu
- **Version Control**: Git để quản lý phiên bản tài liệu
- **Collaboration Platforms**: API integration với các công cụ collaboration

## Phần 4: Tương tác với các Agent khác (Interactions with Other Agents)

### Tương tác với Dev Agent

**Output từ BA Agent → Dev Agent:**
- Requirements Specification Document (RSD) với format JSON/YAML
- User Stories với acceptance criteria
- API specifications (nếu có)
- Database schema requirements
- UI/UX mockups và wireframes

**Input từ Dev Agent → BA Agent:**
- Câu hỏi làm rõ về yêu cầu kỹ thuật
- Phản hồi về tính khả thi của yêu cầu
- Đề xuất cải thiện từ góc độ kỹ thuật
- Thông báo về các technical constraints

**Cơ chế giao tiếp:**
```
BA Agent → [RSD.json] → Dev Agent
Dev Agent → [Clarification_Request.json] → BA Agent
BA Agent → [Updated_RSD.json] → Dev Agent
```

### Tương tác với Tester Agent

**Output từ BA Agent → Tester Agent:**
- Test scenarios và test cases
- Acceptance criteria cho từng user story
- Expected behaviors và edge cases
- Business rules và validation requirements

**Input từ Tester Agent → BA Agent:**
- Phản hồi về testability của requirements
- Yêu cầu làm rõ về expected behaviors
- Báo cáo về các test cases không thể thực hiện do thiếu thông tin

**Cơ chế giao tiếp:**
```
BA Agent → [Test_Scenarios.json] → Tester Agent
Tester Agent → [Testability_Feedback.json] → BA Agent
```

## Phần 5: Ví dụ kịch bản Agentic (Agentic Scenario Example)

### Kịch bản: Phát triển tính năng "Đăng nhập người dùng"

**Bước 1: Thu thập yêu cầu ban đầu**
```
Input từ Stakeholder:
"Tôi muốn người dùng có thể đăng nhập vào hệ thống bằng email và mật khẩu."
```

**Bước 2: BA Agent phân tích và làm rõ**

BA Agent tự động phân tích và tạo câu hỏi làm rõ:
- Có cần xác thực 2 yếu tố (2FA) không?
- Có cần tính năng "Quên mật khẩu" không?
- Có cần hỗ trợ đăng nhập bằng Google/Facebook không?
- Yêu cầu bảo mật: mật khẩu tối thiểu bao nhiêu ký tự?

**Bước 3: BA Agent tạo User Story**

```markdown
## User Story: US-001 - Đăng nhập người dùng

**As a** người dùng hệ thống
**I want to** đăng nhập bằng email và mật khẩu
**So that** tôi có thể truy cập vào các tính năng được bảo vệ

### Acceptance Criteria:
1. Người dùng có thể nhập email và mật khẩu vào form đăng nhập
2. Hệ thống xác thực thông tin đăng nhập
3. Nếu đúng: chuyển hướng đến trang dashboard
4. Nếu sai: hiển thị thông báo lỗi "Email hoặc mật khẩu không đúng"
5. Mật khẩu phải được mã hóa trong database
6. Session được tạo và lưu trữ sau khi đăng nhập thành công

### Technical Requirements:
- Backend API: POST /api/auth/login
- Request Body: { "email": "string", "password": "string" }
- Response 200: { "token": "jwt_token", "user": {...} }
- Response 401: { "error": "Invalid credentials" }
```

**Bước 4: BA Agent tạo Requirements Specification Document**

```json
{
  "requirement_id": "REQ-001",
  "title": "User Authentication - Login",
  "type": "functional",
  "priority": "high",
  "user_stories": ["US-001"],
  "api_specifications": {
    "endpoint": "/api/auth/login",
    "method": "POST",
    "request": {
      "email": "string (required, email format)",
      "password": "string (required, min 8 chars)"
    },
    "response_success": {
      "status": 200,
      "body": {
        "token": "JWT token",
        "user": {
          "id": "number",
          "email": "string",
          "name": "string"
        }
      }
    },
    "response_error": {
      "status": 401,
      "body": {
        "error": "Invalid credentials"
      }
    }
  },
  "database_requirements": {
    "table": "users",
    "fields": ["id", "email", "password_hash", "created_at"]
  },
  "security_requirements": [
    "Password must be hashed using bcrypt",
    "JWT token expiration: 24 hours",
    "Rate limiting: 5 attempts per minute"
  ]
}
```

**Bước 5: BA Agent gửi output cho Dev Agent**

BA Agent tự động tạo file `requirements/US-001_Login_Requirement.json` và thông báo cho Dev Agent:

```
[BA Agent] → [Notification] → Dev Agent:
"New requirement ready: US-001 - User Login
Location: requirements/US-001_Login_Requirement.json
Priority: High
Ready for development"
```

**Bước 6: BA Agent tạo Test Scenarios cho Tester Agent**

```json
{
  "test_scenarios": [
    {
      "scenario_id": "TS-001",
      "description": "Successful login with valid credentials",
      "steps": [
        "Navigate to login page",
        "Enter valid email and password",
        "Click login button"
      ],
      "expected_result": "User redirected to dashboard, session created"
    },
    {
      "scenario_id": "TS-002",
      "description": "Failed login with invalid password",
      "steps": [
        "Navigate to login page",
        "Enter valid email and invalid password",
        "Click login button"
      ],
      "expected_result": "Error message displayed: 'Email hoặc mật khẩu không đúng'"
    },
    {
      "scenario_id": "TS-003",
      "description": "Failed login with non-existent email",
      "steps": [
        "Navigate to login page",
        "Enter non-existent email",
        "Click login button"
      ],
      "expected_result": "Error message displayed: 'Email hoặc mật khẩu không đúng'"
    }
  ]
}
```

BA Agent gửi test scenarios cho Tester Agent:
```
[BA Agent] → [Test_Scenarios.json] → Tester Agent
```

**Kết quả:** BA Agent đã tự động hoàn thành việc phân tích yêu cầu, tạo tài liệu có cấu trúc, và gửi output cho cả Dev Agent và Tester Agent để bắt đầu quy trình phát triển và kiểm thử.

