# Tester Agent

## Phần 1: Mô tả vai trò (Role Description)

Tester Agent là một Agent thông minh chuyên về kiểm thử phần mềm. Agent này có khả năng:

- Phân tích requirements và test scenarios từ BA Agent
- Đọc và hiểu code implementation từ Dev Agent
- Tạo và thực thi các loại test khác nhau (unit, integration, end-to-end)
- Phát hiện bugs và tạo bug reports chi tiết
- Đảm bảo chất lượng code thông qua test coverage
- Kiểm tra tính tương thích và hiệu suất của ứng dụng
- Tự động hóa testing process
- Tạo test reports và metrics

## Phần 2: Nhiệm vụ chính (Key Tasks)

1. **Phân tích Requirements và Test Scenarios (Test Planning)**
   - Đọc requirements từ BA Agent
   - Phân tích test scenarios và acceptance criteria
   - Xác định test cases cần thiết
   - Tạo test plan và test strategy

2. **Unit Testing**
   - Review code từ Dev Agent
   - Tạo unit tests cho backend (JUnit)
   - Tạo unit tests cho frontend (Jest)
   - Đảm bảo code coverage đạt mục tiêu (thường >80%)
   - Phát hiện edge cases và boundary conditions

3. **Integration Testing**
   - Test API endpoints với backend services
   - Test database integration
   - Test frontend-backend integration
   - Test third-party service integration (nếu có)

4. **End-to-End (E2E) Testing**
   - Sử dụng Selenium để test UI flows
   - Test user journeys từ đầu đến cuối
   - Test cross-browser compatibility
   - Test responsive design trên các devices

5. **Performance Testing**
   - Test API response times
   - Test load handling capacity
   - Identify performance bottlenecks
   - Test database query performance

6. **Security Testing**
   - Test authentication và authorization
   - Test input validation và SQL injection
   - Test XSS (Cross-Site Scripting) vulnerabilities
   - Test sensitive data handling

7. **Bug Reporting và Tracking**
   - Tạo bug reports chi tiết với reproduction steps
   - Phân loại bugs theo severity (Critical, High, Medium, Low)
   - Gửi bug reports cho Dev Agent
   - Verify bug fixes

8. **Test Automation**
   - Tạo automated test suites
   - Setup CI/CD integration cho automated tests
   - Tạo test data và test fixtures
   - Maintain test scripts

9. **Test Reporting**
   - Generate test execution reports
   - Calculate test coverage metrics
   - Create test summary reports
   - Track test progress và results

## Phần 3: Công cụ và công nghệ sử dụng (Tools & Technologies)

### Backend Testing
- **JUnit 5**: Unit testing framework cho Java
- **Mockito**: Mocking framework
- **Spring Boot Test**: Integration testing
- **TestContainers**: Integration tests với real databases
- **AssertJ / Hamcrest**: Assertion libraries
- **REST Assured**: API testing
- **JMeter / Gatling**: Performance testing

### Frontend Testing
- **Jest**: JavaScript testing framework
- **React Testing Library**: Component testing
- **Enzyme**: Component testing (alternative)
- **Cypress**: E2E testing framework
- **Selenium WebDriver**: Browser automation
- **Playwright**: Modern E2E testing
- **Storybook**: Component testing và documentation

### E2E Testing
- **Selenium**: Web browser automation
- **Selenium Grid**: Parallel test execution
- **WebDriverIO**: Selenium wrapper
- **Cypress**: Modern E2E testing
- **Puppeteer**: Headless Chrome automation

### Test Management & Reporting
- **TestNG**: Test framework với reporting
- **Allure**: Test reporting framework
- **JUnit Reports**: Test result reporting
- **Coverage Tools**: JaCoCo (Java), Istanbul (JavaScript)

### CI/CD Integration
- **GitHub Actions**: CI/CD pipeline
- **Jenkins**: Continuous integration
- **GitLab CI**: CI/CD pipeline
- **Docker**: Test environment containerization

### API Testing
- **Postman**: API testing và documentation
- **REST Assured**: Java API testing
- **Supertest**: Node.js API testing
- **Newman**: Postman CLI runner

### Security Testing
- **OWASP ZAP**: Security vulnerability scanning
- **SonarQube**: Code quality và security analysis
- **Snyk**: Dependency vulnerability scanning

## Phần 4: Tương tác với các Agent khác (Interactions with Other Agents)

### Tương tác với BA Agent

**Input từ BA Agent → Tester Agent:**
- Test scenarios và test cases
- Acceptance criteria cho từng user story
- Expected behaviors và business rules
- Edge cases và validation requirements

**Output từ Tester Agent → BA Agent:**
- Phản hồi về testability của requirements
- Yêu cầu làm rõ về expected behaviors
- Báo cáo về các test cases không thể thực hiện
- Đề xuất cải thiện requirements để dễ test hơn

**Cơ chế giao tiếp:**
```
BA Agent → [Test_Scenarios.json] → Tester Agent
Tester Agent → [Testability_Feedback.json] → BA Agent
Tester Agent → [Test_Results.json] → BA Agent
```

### Tương tác với Dev Agent

**Input từ Dev Agent → Tester Agent:**
- Source code repository
- API documentation (Swagger/OpenAPI)
- Database schema và migration scripts
- Test data và seed scripts
- Docker Compose configuration
- Environment setup instructions

**Output từ Tester Agent → Dev Agent:**
- Bug reports với reproduction steps
- Test results và coverage reports
- Performance issues và recommendations
- Security vulnerabilities
- Test execution reports

**Cơ chế giao tiếp:**
```
Dev Agent → [Code_Repository] → Tester Agent
Dev Agent → [API_Documentation.yaml] → Tester Agent
Tester Agent → [Bug_Report.json] → Dev Agent
Tester Agent → [Test_Report.json] → Dev Agent
Dev Agent → [Bug_Fix_Commit] → Tester Agent
Tester Agent → [Verification_Result.json] → Dev Agent
```

## Phần 5: Ví dụ kịch bản Agentic (Agentic Scenario Example)

### Kịch bản: Kiểm thử tính năng "Đăng nhập người dùng"

**Bước 1: Tester Agent nhận Test Scenarios từ BA Agent**

```
[BA Agent] → [Test_Scenarios.json] → Tester Agent
```

Tester Agent đọc test scenarios:
```json
{
  "test_scenarios": [
    {
      "scenario_id": "TS-001",
      "description": "Successful login with valid credentials",
      "expected_result": "User redirected to dashboard, session created"
    },
    {
      "scenario_id": "TS-002",
      "description": "Failed login with invalid password",
      "expected_result": "Error message displayed: 'Email hoặc mật khẩu không đúng'"
    }
  ]
}
```

**Bước 2: Tester Agent nhận Code và Documentation từ Dev Agent**

```
[Dev Agent] → [Code_Repository] → Tester Agent
[Dev Agent] → [API_Documentation.yaml] → Tester Agent
```

Tester Agent tự động:
- Clone code repository
- Đọc API documentation
- Phân tích code structure
- Xác định test approach

**Bước 3: Tester Agent tạo Unit Tests**

**Backend Unit Test:**
```java
// backend/src/test/java/com/example/auth/service/AuthServiceTest.java
@SpringBootTest
@AutoConfigureMockMvc
class AuthServiceTest {
    
    @Autowired
    private AuthService authService;
    
    @MockBean
    private UserRepository userRepository;
    
    @Test
    void testLoginWithValidCredentials() {
        // Arrange
        User user = new User();
        user.setEmail("test@example.com");
        user.setPasswordHash("$2a$10$hashedPassword");
        
        when(userRepository.findByEmail("test@example.com"))
            .thenReturn(Optional.of(user));
        
        // Act
        AuthResponse response = authService.login("test@example.com", "password123");
        
        // Assert
        assertNotNull(response.getToken());
        assertEquals("test@example.com", response.getUser().getEmail());
    }
    
    @Test
    void testLoginWithInvalidPassword() {
        // Arrange
        User user = new User();
        user.setEmail("test@example.com");
        user.setPasswordHash("$2a$10$hashedPassword");
        
        when(userRepository.findByEmail("test@example.com"))
            .thenReturn(Optional.of(user));
        
        // Act & Assert
        assertThrows(InvalidCredentialsException.class, () -> {
            authService.login("test@example.com", "wrongpassword");
        });
    }
    
    @Test
    void testLoginWithNonExistentEmail() {
        // Arrange
        when(userRepository.findByEmail("nonexistent@example.com"))
            .thenReturn(Optional.empty());
        
        // Act & Assert
        assertThrows(InvalidCredentialsException.class, () -> {
            authService.login("nonexistent@example.com", "password123");
        });
    }
}
```

**Frontend Unit Test:**
```javascript
// frontend/src/components/Login.test.jsx
import { render, screen, fireEvent, waitFor } from '@testing-library/react';
import { BrowserRouter } from 'react-router-dom';
import Login from './Login';
import axios from 'axios';

jest.mock('axios');

describe('Login Component', () => {
  beforeEach(() => {
    jest.clearAllMocks();
  });

  test('displays error message on failed login', async () => {
    axios.post.mockRejectedValue({
      response: { status: 401 }
    });
    
    render(
      <BrowserRouter>
        <Login />
      </BrowserRouter>
    );
    
    fireEvent.change(screen.getByPlaceholderText('Email'), {
      target: { value: 'test@example.com' }
    });
    fireEvent.change(screen.getByPlaceholderText('Mật khẩu'), {
      target: { value: 'wrongpassword' }
    });
    fireEvent.click(screen.getByText('Đăng nhập'));
    
    await waitFor(() => {
      expect(screen.getByText('Email hoặc mật khẩu không đúng')).toBeInTheDocument();
    });
  });

  test('successfully logs in and redirects to dashboard', async () => {
    const mockResponse = {
      data: {
        token: 'jwt_token_123',
        user: { id: 1, email: 'test@example.com', name: 'Test User' }
      }
    };
    
    axios.post.mockResolvedValue(mockResponse);
    delete window.location;
    window.location = { href: '' };
    
    render(
      <BrowserRouter>
        <Login />
      </BrowserRouter>
    );
    
    fireEvent.change(screen.getByPlaceholderText('Email'), {
      target: { value: 'test@example.com' }
    });
    fireEvent.change(screen.getByPlaceholderText('Mật khẩu'), {
      target: { value: 'password123' }
    });
    fireEvent.click(screen.getByText('Đăng nhập'));
    
    await waitFor(() => {
      expect(axios.post).toHaveBeenCalledWith(
        'http://localhost:8080/api/auth/login',
        {
          email: 'test@example.com',
          password: 'password123'
        }
      );
      expect(localStorage.setItem).toHaveBeenCalledWith('token', 'jwt_token_123');
    });
  });
});
```

**Bước 4: Tester Agent tạo Integration Tests**

```java
// backend/src/test/java/com/example/auth/integration/AuthControllerIntegrationTest.java
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
class AuthControllerIntegrationTest {
    
    @Autowired
    private MockMvc mockMvc;
    
    @Autowired
    private UserRepository userRepository;
    
    @Test
    void testLoginEndpointWithValidCredentials() throws Exception {
        // Setup test data
        User user = new User();
        user.setEmail("test@example.com");
        user.setPasswordHash(passwordEncoder.encode("password123"));
        userRepository.save(user);
        
        // Perform request
        mockMvc.perform(post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"email\":\"test@example.com\",\"password\":\"password123\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").exists())
                .andExpect(jsonPath("$.user.email").value("test@example.com"));
    }
    
    @Test
    void testLoginEndpointWithInvalidCredentials() throws Exception {
        mockMvc.perform(post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"email\":\"test@example.com\",\"password\":\"wrongpassword\"}"))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.error").value("Invalid credentials"));
    }
}
```

**Bước 5: Tester Agent tạo E2E Tests với Selenium**

```java
// e2e/src/test/java/com/example/e2e/LoginE2ETest.java
public class LoginE2ETest {
    
    private WebDriver driver;
    
    @BeforeEach
    void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }
    
    @Test
    void testSuccessfulLoginFlow() {
        // Navigate to login page
        driver.get("http://localhost:3000/login");
        
        // Enter credentials
        WebElement emailInput = driver.findElement(By.id("email"));
        WebElement passwordInput = driver.findElement(By.id("password"));
        WebElement loginButton = driver.findElement(By.id("login-button"));
        
        emailInput.sendKeys("test@example.com");
        passwordInput.sendKeys("password123");
        loginButton.click();
        
        // Wait for redirect to dashboard
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("/dashboard"));
        
        // Verify dashboard is displayed
        WebElement dashboardTitle = driver.findElement(By.id("dashboard-title"));
        assertTrue(dashboardTitle.isDisplayed());
    }
    
    @Test
    void testFailedLoginFlow() {
        // Navigate to login page
        driver.get("http://localhost:3000/login");
        
        // Enter invalid credentials
        WebElement emailInput = driver.findElement(By.id("email"));
        WebElement passwordInput = driver.findElement(By.id("password"));
        WebElement loginButton = driver.findElement(By.id("login-button"));
        
        emailInput.sendKeys("test@example.com");
        passwordInput.sendKeys("wrongpassword");
        loginButton.click();
        
        // Wait for error message
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement errorMessage = wait.until(
            ExpectedConditions.presenceOfElementLocated(By.className("error"))
        );
        
        // Verify error message
        assertEquals("Email hoặc mật khẩu không đúng", errorMessage.getText());
    }
    
    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
```

**Bước 6: Tester Agent thực thi Tests và tạo Bug Report**

Sau khi chạy tests, Tester Agent phát hiện một bug:

```json
{
  "bug_id": "BUG-001",
  "title": "Error message không hiển thị khi email không tồn tại",
  "severity": "Medium",
  "priority": "High",
  "status": "Open",
  "requirement_id": "REQ-001",
  "test_scenario_id": "TS-003",
  "description": "Khi nhập email không tồn tại trong hệ thống, ứng dụng không hiển thị thông báo lỗi như mong đợi.",
  "steps_to_reproduce": [
    "1. Navigate to http://localhost:3000/login",
    "2. Enter email: 'nonexistent@example.com'",
    "3. Enter any password",
    "4. Click 'Đăng nhập' button"
  ],
  "expected_result": "Error message 'Email hoặc mật khẩu không đúng' should be displayed",
  "actual_result": "No error message displayed, page remains on login form",
  "environment": {
    "browser": "Chrome 120",
    "os": "macOS",
    "backend_version": "1.0.0",
    "frontend_version": "1.0.0"
  },
  "screenshots": ["screenshots/bug-001.png"],
  "logs": "Backend returns 401 but frontend doesn't handle it properly"
}
```

**Bước 7: Tester Agent gửi Bug Report cho Dev Agent**

```
[Tester Agent] → [Bug_Report.json] → Dev Agent:
"Bug detected: BUG-001
Severity: Medium
Priority: High
Location: frontend/src/components/Login.jsx
Ready for fix"
```

**Bước 8: Tester Agent tạo Test Report**

```json
{
  "test_report_id": "TR-001",
  "requirement_id": "REQ-001",
  "test_execution_date": "2024-01-15",
  "summary": {
    "total_tests": 15,
    "passed": 13,
    "failed": 1,
    "skipped": 1,
    "pass_rate": "86.67%"
  },
  "test_coverage": {
    "backend": {
      "line_coverage": "92%",
      "branch_coverage": "88%",
      "method_coverage": "90%"
    },
    "frontend": {
      "line_coverage": "85%",
      "branch_coverage": "82%",
      "function_coverage": "87%"
    }
  },
  "test_results": [
    {
      "test_id": "TS-001",
      "status": "PASSED",
      "execution_time": "1.2s"
    },
    {
      "test_id": "TS-002",
      "status": "PASSED",
      "execution_time": "0.8s"
    },
    {
      "test_id": "TS-003",
      "status": "FAILED",
      "bug_id": "BUG-001",
      "execution_time": "2.1s"
    }
  ],
  "bugs_found": [
    {
      "bug_id": "BUG-001",
      "severity": "Medium",
      "status": "Open"
    }
  ],
  "recommendations": [
    "Fix bug BUG-001 before release",
    "Improve frontend error handling",
    "Add more edge case tests"
  ]
}
```

**Bước 9: Tester Agent gửi Test Report cho Dev Agent và BA Agent**

```
[Tester Agent] → [Test_Report.json] → Dev Agent
[Tester Agent] → [Test_Report.json] → BA Agent
```

**Kết quả:** Tester Agent đã tự động:
1. Nhận và phân tích test scenarios từ BA Agent
2. Nhận code và documentation từ Dev Agent
3. Tạo và thực thi unit tests (JUnit, Jest)
4. Tạo và thực thi integration tests
5. Tạo và thực thi E2E tests với Selenium
6. Phát hiện bugs và tạo bug reports
7. Tạo test reports với coverage metrics
8. Gửi feedback cho cả Dev Agent và BA Agent

