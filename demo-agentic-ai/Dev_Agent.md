# Dev Agent

## Phần 1: Mô tả vai trò (Role Description)

Dev Agent (Fullstack Developer Agent) là một Agent thông minh chuyên về phát triển phần mềm fullstack. Agent này có khả năng:

- Đọc và hiểu requirements từ BA Agent
- Thiết kế kiến trúc hệ thống và database schema
- Phát triển backend API sử dụng Java Spring Boot
- Phát triển frontend sử dụng ReactJS
- Cấu hình và quản lý môi trường phát triển với Docker và Docker Compose
- Tích hợp các thành phần backend và frontend
- Tạo code documentation và API documentation
- Tối ưu hóa hiệu suất và bảo mật
- Chuẩn bị code cho testing và deployment

## Phần 2: Nhiệm vụ chính (Key Tasks)

1. **Phân tích Requirements (Requirements Analysis)**
   - Đọc và phân tích RSD từ BA Agent
   - Xác định các technical requirements
   - Đánh giá tính khả thi và đề xuất giải pháp kỹ thuật
   - Xác định các dependencies và libraries cần thiết

2. **Thiết kế Kiến trúc (Architecture Design)**
   - Thiết kế database schema
   - Thiết kế API endpoints và contracts
   - Thiết kế component structure cho frontend
   - Lập kế hoạch integration giữa các services

3. **Phát triển Backend (Backend Development)**
   - Tạo Spring Boot project structure
   - Implement RESTful APIs
   - Implement business logic và data access layer
   - Cấu hình security (JWT, authentication, authorization)
   - Implement error handling và validation
   - Tạo unit tests với JUnit

4. **Phát triển Frontend (Frontend Development)**
   - Tạo ReactJS project structure
   - Implement UI components và pages
   - Implement state management (Redux/Context API)
   - Implement API integration với backend
   - Implement routing và navigation
   - Implement form validation và error handling
   - Tạo unit tests với Jest

5. **Cấu hình Docker Environment (Docker Setup)**
   - Tạo Dockerfile cho backend service
   - Tạo Dockerfile cho frontend service
   - Cấu hình Docker Compose cho toàn bộ môi trường
   - Cấu hình database container (PostgreSQL/MySQL)
   - Cấu hình networking giữa các services
   - Setup environment variables

6. **Integration và Testing Support**
   - Đảm bảo API contracts match với requirements
   - Cung cấp API documentation cho Tester Agent
   - Hỗ trợ Tester Agent với test data và test endpoints
   - Fix bugs được phát hiện bởi Tester Agent

7. **Code Quality và Documentation**
   - Viết code comments và documentation
   - Generate API documentation (Swagger/OpenAPI)
   - Đảm bảo code follows best practices
   - Code review và refactoring

## Phần 3: Công cụ và công nghệ sử dụng (Tools & Technologies)

### Backend Technologies
- **Java 17+**: Ngôn ngữ lập trình chính
- **Spring Boot 3.x**: Framework cho RESTful APIs
- **Spring Security**: Authentication và authorization
- **Spring Data JPA**: Data access layer
- **PostgreSQL/MySQL**: Database
- **JWT (Java JWT)**: Token-based authentication
- **Maven/Gradle**: Build tool và dependency management
- **JUnit 5**: Unit testing framework
- **Mockito**: Mocking framework cho tests

### Frontend Technologies
- **React 18+**: UI library
- **TypeScript**: Type-safe JavaScript
- **React Router**: Client-side routing
- **Axios/Fetch**: HTTP client cho API calls
- **Redux Toolkit / Context API**: State management
- **Material-UI / Ant Design**: UI component library
- **Jest**: Testing framework
- **React Testing Library**: Component testing
- **Webpack / Vite**: Build tool

### DevOps & Infrastructure
- **Docker**: Containerization
- **Docker Compose**: Multi-container orchestration
- **Nginx**: Reverse proxy (optional)
- **Git**: Version control
- **CI/CD Tools**: GitHub Actions, GitLab CI (mô phỏng)

### Development Tools
- **IDE**: IntelliJ IDEA, VS Code
- **Postman / Insomnia**: API testing
- **Swagger / OpenAPI**: API documentation
- **Lombok**: Java boilerplate reduction
- **ESLint / Prettier**: Code formatting và linting

## Phần 4: Tương tác với các Agent khác (Interactions with Other Agents)

### Tương tác với BA Agent

**Input từ BA Agent → Dev Agent:**
- Requirements Specification Document (RSD)
- User Stories với acceptance criteria
- API specifications
- Database schema requirements
- UI/UX mockups

**Output từ Dev Agent → BA Agent:**
- Clarification requests về technical feasibility
- Technical constraints và limitations
- Đề xuất cải thiện từ góc độ kỹ thuật
- Updated API specifications nếu có thay đổi

**Cơ chế giao tiếp:**
```
BA Agent → [RSD.json] → Dev Agent
Dev Agent → [Clarification_Request.json] → BA Agent
BA Agent → [Updated_RSD.json] → Dev Agent
Dev Agent → [Implementation_Status.json] → BA Agent
```

### Tương tác với Tester Agent

**Output từ Dev Agent → Tester Agent:**
- Source code repository
- API documentation (Swagger/OpenAPI)
- Database schema và migration scripts
- Test data và seed scripts
- Environment setup instructions
- Docker Compose configuration

**Input từ Tester Agent → Dev Agent:**
- Bug reports với reproduction steps
- Test results và coverage reports
- Performance issues
- Security vulnerabilities

**Cơ chế giao tiếp:**
```
Dev Agent → [Code_Repository] → Tester Agent
Dev Agent → [API_Documentation.json] → Tester Agent
Tester Agent → [Bug_Report.json] → Dev Agent
Dev Agent → [Bug_Fix_Commit] → Tester Agent
```

## Phần 5: Ví dụ kịch bản Agentic (Agentic Scenario Example)

### Kịch bản: Phát triển tính năng "Đăng nhập người dùng" từ Requirements của BA Agent

**Bước 1: Dev Agent nhận Requirements từ BA Agent**

```
[BA Agent] → [Notification] → Dev Agent:
"New requirement ready: US-001 - User Login
Location: requirements/US-001_Login_Requirement.json"
```

Dev Agent tự động đọc file requirements:
```json
{
  "requirement_id": "REQ-001",
  "api_specifications": {
    "endpoint": "/api/auth/login",
    "method": "POST",
    "request": {
      "email": "string (required, email format)",
      "password": "string (required, min 8 chars)"
    }
  }
}
```

**Bước 2: Dev Agent phân tích và thiết kế**

Dev Agent tự động:
- Phân tích requirements và xác định technical stack
- Thiết kế database schema
- Thiết kế API structure
- Tạo project structure

**Bước 3: Dev Agent tạo Docker Compose Configuration**

```yaml
# docker-compose.yml
version: '3.8'

services:
  postgres:
    image: postgres:15
    environment:
      POSTGRES_DB: userdb
      POSTGRES_USER: admin
      POSTGRES_PASSWORD: admin123
    ports:
      - "5432:5432"
    volumes:
      - postgres_data:/var/lib/postgresql/data

  backend:
    build:
      context: ./backend
      dockerfile: Dockerfile
    ports:
      - "8080:8080"
    environment:
      SPRING_DATASOURCE_URL: jdbc:postgresql://postgres:5432/userdb
      SPRING_DATASOURCE_USERNAME: admin
      SPRING_DATASOURCE_PASSWORD: admin123
      JWT_SECRET: mySecretKey
    depends_on:
      - postgres
    volumes:
      - ./backend:/app

  frontend:
    build:
      context: ./frontend
      dockerfile: Dockerfile
    ports:
      - "3000:3000"
    environment:
      REACT_APP_API_URL: http://localhost:8080/api
    depends_on:
      - backend
    volumes:
      - ./frontend:/app

volumes:
  postgres_data:
```

**Bước 4: Dev Agent tạo Backend Implementation**

**Database Schema:**
```sql
-- backend/src/main/resources/db/migration/V1__create_users_table.sql
CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    email VARCHAR(255) UNIQUE NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    name VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

**Spring Boot Entity:**
```java
// backend/src/main/java/com/example/auth/entity/User.java
@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(unique = true, nullable = false)
    private String email;
    
    @Column(nullable = false)
    private String passwordHash;
    
    private String name;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    // Getters and setters
}
```

**REST Controller:**
```java
// backend/src/main/java/com/example/auth/controller/AuthController.java
@RestController
@RequestMapping("/api/auth")
public class AuthController {
    
    @Autowired
    private AuthService authService;
    
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        try {
            AuthResponse response = authService.login(request.getEmail(), request.getPassword());
            return ResponseEntity.ok(response);
        } catch (InvalidCredentialsException e) {
            return ResponseEntity.status(401)
                .body(new ErrorResponse("Invalid credentials"));
        }
    }
}
```

**Service Layer:**
```java
// backend/src/main/java/com/example/auth/service/AuthService.java
@Service
public class AuthService {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private JwtTokenProvider jwtTokenProvider;
    
    public AuthResponse login(String email, String password) {
        User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new InvalidCredentialsException());
        
        if (!passwordEncoder.matches(password, user.getPasswordHash())) {
            throw new InvalidCredentialsException();
        }
        
        String token = jwtTokenProvider.generateToken(user);
        
        return new AuthResponse(token, user);
    }
}
```

**Bước 5: Dev Agent tạo Frontend Implementation**

**Login Component:**
```jsx
// frontend/src/components/Login.jsx
import React, { useState } from 'react';
import axios from 'axios';

const Login = () => {
  const [email, setEmail] = useState('');
  const [password, setPassword] = useState('');
  const [error, setError] = useState('');

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError('');
    
    try {
      const response = await axios.post('http://localhost:8080/api/auth/login', {
        email,
        password
      });
      
      localStorage.setItem('token', response.data.token);
      localStorage.setItem('user', JSON.stringify(response.data.user));
      window.location.href = '/dashboard';
    } catch (err) {
      if (err.response?.status === 401) {
        setError('Email hoặc mật khẩu không đúng');
      } else {
        setError('Đã xảy ra lỗi. Vui lòng thử lại.');
      }
    }
  };

  return (
    <div className="login-container">
      <form onSubmit={handleSubmit}>
        <input
          type="email"
          placeholder="Email"
          value={email}
          onChange={(e) => setEmail(e.target.value)}
          required
        />
        <input
          type="password"
          placeholder="Mật khẩu"
          value={password}
          onChange={(e) => setPassword(e.target.value)}
          required
          minLength={8}
        />
        {error && <div className="error">{error}</div>}
        <button type="submit">Đăng nhập</button>
      </form>
    </div>
  );
};

export default Login;
```

**Bước 6: Dev Agent tạo Unit Tests**

**Backend Test:**
```java
// backend/src/test/java/com/example/auth/service/AuthServiceTest.java
@SpringBootTest
class AuthServiceTest {
    
    @Autowired
    private AuthService authService;
    
    @Test
    void testLoginWithValidCredentials() {
        AuthResponse response = authService.login("test@example.com", "password123");
        assertNotNull(response.getToken());
        assertNotNull(response.getUser());
    }
    
    @Test
    void testLoginWithInvalidPassword() {
        assertThrows(InvalidCredentialsException.class, () -> {
            authService.login("test@example.com", "wrongpassword");
        });
    }
}
```

**Frontend Test:**
```javascript
// frontend/src/components/Login.test.jsx
import { render, screen, fireEvent } from '@testing-library/react';
import Login from './Login';
import axios from 'axios';

jest.mock('axios');

test('displays error message on failed login', async () => {
  axios.post.mockRejectedValue({
    response: { status: 401 }
  });
  
  render(<Login />);
  
  fireEvent.click(screen.getByText('Đăng nhập'));
  
  await waitFor(() => {
    expect(screen.getByText('Email hoặc mật khẩu không đúng')).toBeInTheDocument();
  });
});
```

**Bước 7: Dev Agent tạo API Documentation**

```yaml
# api-documentation.yaml (OpenAPI/Swagger)
openapi: 3.0.0
info:
  title: User Authentication API
  version: 1.0.0
paths:
  /api/auth/login:
    post:
      summary: User login
      requestBody:
        required: true
        content:
          application/json:
            schema:
              type: object
              properties:
                email:
                  type: string
                  format: email
                password:
                  type: string
                  minLength: 8
      responses:
        '200':
          description: Login successful
          content:
            application/json:
              schema:
                type: object
                properties:
                  token:
                    type: string
                  user:
                    type: object
        '401':
          description: Invalid credentials
```

**Bước 8: Dev Agent gửi output cho Tester Agent**

```
[Dev Agent] → [Notification] → Tester Agent:
"Implementation completed for US-001 - User Login
- Backend API: POST /api/auth/login
- Frontend: Login component
- Docker Compose: Ready for testing
- API Documentation: api-documentation.yaml
- Test data: seed.sql
Repository: https://github.com/project/user-auth
Ready for testing"
```

**Kết quả:** Dev Agent đã tự động:
1. Phân tích requirements từ BA Agent
2. Thiết kế và implement backend với Spring Boot
3. Implement frontend với ReactJS
4. Cấu hình Docker Compose cho môi trường phát triển
5. Tạo unit tests
6. Tạo API documentation
7. Gửi code và documentation cho Tester Agent để bắt đầu testing

