# Developer Guide

## Code Structure & Organization

### Package Organization

```
com.expensetracker
├── controller/           # HTTP request handlers
│   ├── AuthController
│   ├── TransactionController
│   └── AnalyticsController
├── service/              # Business logic layer
│   ├── UserService
│   ├── TransactionService
│   └── AnalyticsService
├── repository/           # Data access layer (JPA)
│   ├── UserRepository
│   ├── TransactionRepository
│   └── BudgetAlertRepository
├── model/                # JPA Entity classes
│   ├── User
│   ├── Transaction
│   └── BudgetAlert
├── dto/                  # Data Transfer Objects
│   ├── UserLoginDTO
│   ├── UserRegisterDTO
│   ├── TransactionDTO
│   ├── AnalyticsDTO
│   └── DashboardDTO
├── config/               # Spring configuration
└── ExpenseTrackerApplication  # Main application class
```

## Architecture Layers

### 1. **Controller Layer** (REST API)
Handles HTTP requests and responses.

**Pattern:** `@RestController` + `@RequestMapping`

```java
@RestController
@RequestMapping("/api/endpoint")
@CrossOrigin(origins = "*")
public class MyController {
    @GetMapping("/{id}")
    public ResponseEntity<?> getData(@PathVariable Long id) {
        // Implementation
    }
}
```

### 2. **Service Layer** (Business Logic)
Contains core business logic and orchestration.

**Pattern:** `@Service` with dependency injection

```java
@Service
public class MyService {
    @Autowired
    private MyRepository repository;
    
    public String processData(String input) {
        // Business logic here
    }
}
```

### 3. **Repository Layer** (Data Access)
Handles database operations using Spring Data JPA.

**Pattern:** `extends JpaRepository<Entity, ID>`

```java
@Repository
public interface MyRepository extends JpaRepository<MyEntity, Long> {
    List<MyEntity> findByStatus(String status);
}
```

### 4. **Model/Entity Layer**
JPA entities mapped to database tables.

**Pattern:** `@Entity` + `@Table`

```java
@Entity
@Table(name = "my_table")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MyEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String name;
}
```

## Coding Standards

### Naming Conventions

| Element | Convention | Example |
|---------|-----------|---------|
| Classes | PascalCase | `UserService`, `TransactionDTO` |
| Methods | camelCase | `getUserById()`, `addTransaction()` |
| Variables | camelCase | `userId`, `transactionAmount` |
| Constants | UPPER_SNAKE_CASE | `MAX_BUDGET`, `DEFAULT_CURRENCY` |
| Tables | snake_case | `user_table`, `transaction_data` |

### Code Organization

```java
// 1. Package declaration
package com.expensetracker.service;

// 2. Imports
import org.springframework.stereotype.Service;

// 3. Class/Interface declaration
@Service
public class MyService {
    
    // 4. Class variables
    @Autowired
    private MyRepository repository;
    
    // 5. Constructor
    public MyService() {}
    
    // 6. Public methods
    public void publicMethod() {}
    
    // 7. Private methods
    private void privateMethod() {}
}
```

## Adding a New Feature

### Step 1: Create Entity (Model)
```java
@Entity
@Table(name = "my_entities")
@Data
public class MyEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String data;
}
```

### Step 2: Create Repository
```java
@Repository
public interface MyRepository extends JpaRepository<MyEntity, Long> {
    List<MyEntity> findByData(String data);
}
```

### Step 3: Create Service
```java
@Service
public class MyService {
    @Autowired
    private MyRepository repository;
    
    public List<MyEntity> getAllData() {
        return repository.findAll();
    }
}
```

### Step 4: Create Controller
```java
@RestController
@RequestMapping("/api/my-endpoint")
public class MyController {
    @Autowired
    private MyService service;
    
    @GetMapping("/")
    public ResponseEntity<?> getAll() {
        return ResponseEntity.ok(service.getAllData());
    }
}
```

### Step 5: Create DTO (if needed)
```java
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MyDTO {
    private String data;
}
```

## Working with Transactions

### Service Method Example
```java
@Service
public class TransactionService {
    @Autowired
    private TransactionRepository transactionRepository;
    
    // Get transactions for a user
    public List<TransactionDTO> getByUser(Long userId) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        return transactionRepository.findByUser(user).stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    // Helper method to convert entity to DTO
    private TransactionDTO convertToDTO(Transaction entity) {
        return new TransactionDTO(
            entity.getId(),
            entity.getType(),
            entity.getAmount(),
            entity.getCategory(),
            entity.getDescription(),
            entity.getTransactionDate()
        );
    }
}
```

## Query Examples

### Simple Query
```java
Optional<User> findByUsername(String username);
```

### Complex Query
```java
@Query("SELECT t FROM Transaction t WHERE t.user = :user " +
       "AND t.transactionDate BETWEEN :startDate AND :endDate")
List<Transaction> findByUserAndDateRange(
    @Param("user") User user,
    @Param("startDate") LocalDateTime startDate,
    @Param("endDate") LocalDateTime endDate
);
```

### Aggregation Query
```java
// In repository
List<Object[]> getGroupedAnalytics(User user, String type);

// In service - calculate totals
Map<String, Double> categoryTotals = new HashMap<>();
for (Transaction t : transactions) {
    categoryTotals.put(t.getCategory(), 
        categoryTotals.getOrDefault(t.getCategory(), 0.0) + t.getAmount());
}
```

## Frontend Development

### JavaScript Patterns

#### API Call Pattern
```javascript
fetch(`${API_BASE}/endpoint/${id}`, {
    method: 'GET',
    headers: {
        'Content-Type': 'application/json'
    }
})
.then(res => res.json())
.then(data => {
    if (data.data) {
        // Handle success
    }
})
.catch(err => console.error('Error:', err));
```

#### DOM Update Pattern
```javascript
function updateUI(data) {
    document.getElementById('elementId').textContent = data.value;
    document.getElementById('elementId').classList.add('active');
}
```

#### Event Listener Pattern
```javascript
document.getElementById('button').addEventListener('click', () => {
    handleClick();
});
```

## Error Handling

### Backend Exception Handling
```java
@RestController
public class MyController {
    @PostMapping("/data")
    public ResponseEntity<?> addData(@RequestBody MyDTO dto) {
        try {
            MyEntity entity = service.process(dto);
            return ResponseEntity.ok(new ApiResponse("Success", entity));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                .body(new ApiResponse("Error: " + e.getMessage(), null));
        }
    }
}
```

### Frontend Error Handling
```javascript
function showError(elementId, message) {
    const element = document.getElementById(elementId);
    element.textContent = message;
    element.classList.add('show');
}

// Usage
.catch(err => showError('errorDiv', 'Operation failed: ' + err.message));
```

## Testing

### Unit Test Example
```java
@RunWith(SpringRunner.class)
@SpringBootTest
public class UserServiceTest {
    
    @Mock
    private UserRepository userRepository;
    
    @InjectMocks
    private UserService userService;
    
    @Test
    public void testGetUser() {
        // Arrange
        User user = new User();
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        
        // Act
        User result = userService.getUserById(1L);
        
        // Assert
        assertNotNull(result);
    }
}
```

## Performance Optimization

### Database Optimization
```java
// Add indexes
@Entity
@Table(name = "transactions", indexes = {
    @Index(name = "idx_user_id", columnList = "user_id"),
    @Index(name = "idx_type", columnList = "type")
})
public class Transaction {
    // ...
}
```

### Query Optimization
```java
// Use custom queries instead of loading all entities
@Query("SELECT t FROM Transaction t WHERE t.user.id = :userId " +
       "ORDER BY t.transactionDate DESC")
List<Transaction> findByUserId(@Param("userId") Long userId);
```

### Caching
```java
@Cacheable("users")
public User getUserById(Long id) {
    return repository.findById(id).orElse(null);
}

@CacheEvict(value = "users", key = "#id")
public void updateUser(Long id, User user) {
    // Update logic
}
```

## Debugging Tips

### Enable SQL Logging
```properties
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
logging.level.org.hibernate.SQL=DEBUG
```

### Browser Debugging
```javascript
console.log('Debug info:', variable);
console.table(arrayOfObjects);
console.error('Error:', error);
```

### Network Debugging
1. Open DevTools (F12)
2. Go to Network tab
3. Look for failed requests
4. Check Response and Headers

## Common Issues & Solutions

### Issue: Entity not found exception
**Solution:** Add proper error handling
```java
return repository.findById(id)
    .orElseThrow(() -> new RuntimeException("Entity not found"));
```

### Issue: CORS errors in frontend
**Solution:** Verify CORS configuration in controller
```java
@CrossOrigin(origins = "*")
@RestController
public class MyController {}
```

### Issue: Data not updating in UI
**Solution:** Refresh from server
```javascript
fetch(url).then(res => res.json()).then(data => updateUI(data));
```

### Issue: Lazy loading exception
**Solution:** Configure in properties
```properties
spring.jpa.properties.hibernate.enable_lazy_load_no_trans=true
```

## Build & Deployment

### Build JAR
```bash
mvn clean package
```

### Run JAR
```bash
java -jar target/smart-expense-tracker-1.0.0.jar
```

### Run with specific profile
```bash
java -jar app.jar --spring.profiles.active=prod
```

## Development Workflow

1. **Create/Modify Files**
   - Entity
   - Repository
   - Service
   - Controller
   - DTO

2. **Test Locally**
   - Run `mvn spring-boot:run`
   - Test via browser or Postman
   - Check logs

3. **Commit Changes**
   - Add meaningful commit messages
   - Push to repository

4. **Deploy**
   - Build JAR
   - Deploy to server
   - Verify functionality

## Useful Commands

```bash
# Build project
mvn clean install

# Run application
mvn spring-boot:run

# Run tests
mvn test

# Skip tests during build
mvn clean install -DskipTests

# Check dependencies
mvn dependency:tree

# Format code
mvn formatter:format
```

## Resources

- Spring Boot Documentation: https://spring.io/projects/spring-boot
- JPA Documentation: https://spring.io/projects/spring-data-jpa
- MySQL Documentation: https://dev.mysql.com/doc/
- Maven Documentation: https://maven.apache.org/

---

**Happy coding! 👨‍💻**
