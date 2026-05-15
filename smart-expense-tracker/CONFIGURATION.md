# Configuration Guide

## Application Configuration

### Main Configuration File: `application.properties`

```properties
# Application Name
spring.application.name=smart-expense-tracker
spring.profiles.active=dev

# ===== DATABASE CONFIGURATION =====
spring.datasource.url=jdbc:mysql://localhost:3306/expense_tracker_db
spring.datasource.username=root
spring.datasource.password=root
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# ===== JPA/HIBERNATE CONFIGURATION =====
spring.jpa.database-platform=org.hibernate.dialect.MySQL8Dialect
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=false
spring.jpa.properties.hibernate.format_sql=true

# ===== SERVER CONFIGURATION =====
server.port=8080
server.servlet.context-path=/api

# ===== LOGGING CONFIGURATION =====
logging.level.root=INFO
logging.level.com.expensetracker=DEBUG
logging.pattern.console=%d{yyyy-MM-dd HH:mm:ss} - %msg%n

# ===== CORS CONFIGURATION =====
spring.web.cors.allowed-origins=*
spring.web.cors.allowed-methods=GET,POST,PUT,DELETE,OPTIONS
spring.web.cors.allowed-headers=*
```

## Configuration Options Explained

### Database Configuration
| Property | Default | Description |
|----------|---------|-------------|
| `datasource.url` | `jdbc:mysql://localhost:3306/expense_tracker_db` | Database connection URL |
| `datasource.username` | `root` | MySQL username |
| `datasource.password` | `root` | MySQL password |
| `datasource.driver-class-name` | `com.mysql.cj.jdbc.Driver` | MySQL JDBC driver |

### JPA Configuration
| Property | Default | Description |
|----------|---------|-------------|
| `jpa.hibernate.ddl-auto` | `update` | Auto schema creation (validate/update/create/create-drop) |
| `jpa.show-sql` | `false` | Log SQL queries |
| `jpa.format_sql` | `true` | Format SQL logs |

### Server Configuration
| Property | Default | Description |
|----------|---------|-------------|
| `server.port` | `8080` | Application port |
| `server.servlet.context-path` | `/api` | Application context path |

### Logging Configuration
| Property | Default | Description |
|----------|---------|-------------|
| `logging.level.root` | `INFO` | Root logger level |
| `logging.level.com.expensetracker` | `DEBUG` | Application logger level |

## Environment-Specific Configurations

### Development (application-dev.properties)
```properties
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
logging.level.root=DEBUG
```

### Production (application-prod.properties)
```properties
spring.jpa.hibernate.ddl-auto=validate
spring.jpa.show-sql=false
logging.level.root=WARN
spring.datasource.hikari.maximum-pool-size=10
```

## Database Connection Troubleshooting

### If MySQL won't connect:

1. **Check MySQL is running:**
   ```bash
   # Windows
   net start MySQL80
   
   # Linux
   sudo systemctl status mysql
   
   # macOS
   brew services list | grep mysql
   ```

2. **Verify credentials:**
   ```sql
   mysql -u root -p
   ```

3. **Check database exists:**
   ```sql
   SHOW DATABASES;
   ```

4. **Create if missing:**
   ```sql
   CREATE DATABASE expense_tracker_db;
   ```

## Performance Tuning

### Database Connection Pool (application.properties)
```properties
spring.datasource.hikari.maximum-pool-size=10
spring.datasource.hikari.minimum-idle=5
spring.datasource.hikari.connection-timeout=20000
spring.datasource.hikari.idle-timeout=300000
```

### Lazy Loading
```properties
spring.jpa.properties.hibernate.enable_lazy_load_no_trans=true
```

### Query Timeout
```properties
spring.datasource.hikari.max-lifetime=1800000
```

## Security Configuration

### Current Security Settings:
- Password encoding: BCrypt
- CORS: Allowed for all origins (*)
- HTTPS: Not enabled by default

### For Production - Enable HTTPS:
```properties
server.ssl.key-store=classpath:keystore.p12
server.ssl.key-store-password=your_password
server.ssl.key-store-type=PKCS12
```

### Restrict CORS:
```properties
spring.web.cors.allowed-origins=https://yourdomain.com
spring.web.cors.allowed-methods=GET,POST,PUT,DELETE
spring.web.cors.allow-credentials=true
```

## Logging Configuration Details

### Change Log Level
```properties
# Application package
logging.level.com.expensetracker=DEBUG

# Spring Framework
logging.level.org.springframework=WARN
logging.level.org.springframework.web=INFO

# Hibernate
logging.level.org.hibernate=INFO
logging.level.org.hibernate.SQL=DEBUG

# Database Connection Pool
logging.level.com.zaxxer.hikari=INFO
```

### Log File Output
```properties
logging.file.name=logs/application.log
logging.file.max-size=10MB
logging.file.max-history=10
logging.pattern.file=%d{yyyy-MM-dd HH:mm:ss} [%thread] %-5level %logger{36} - %msg%n
```

## Frontend Configuration (js/app.js)

### API Base URL
```javascript
const API_BASE = 'http://localhost:8080/api';
```

If running on different port, update in `app.js`:
```javascript
const API_BASE = 'http://localhost:8081/api';  // Change 8080 to your port
```

## Maven Configuration (pom.xml)

### Change Java Version
In `pom.xml`, update:
```xml
<properties>
    <java.version>21</java.version>
</properties>
```

### Add Dependencies
Add to `<dependencies>`:
```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-mail</artifactId>
</dependency>
```

## Running with Different Profiles

```bash
# Development
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=dev"

# Production
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=prod"
```

## Common Configuration Issues

### Issue: "Unknown database 'expense_tracker_db'"
**Solution:** Create database first
```sql
CREATE DATABASE expense_tracker_db;
```

### Issue: "Access denied for user 'root'@'localhost'"
**Solution:** Update password in properties file
```properties
spring.datasource.password=your_correct_password
```

### Issue: "Port 8080 already in use"
**Solution:** Change port
```properties
server.port=8081
```

### Issue: "CORS error in browser console"
**Solution:** Verify API_BASE in app.js matches server URL and port

## Best Practices

1. **Never commit credentials** - Use environment variables:
   ```properties
   spring.datasource.password=${DB_PASSWORD}
   ```

2. **Use profiles** - Keep separate configs for dev/prod

3. **Log appropriately** - Use DEBUG in development, WARN in production

4. **Connection pooling** - Configure Hikari pool properly

5. **Database indexing** - Ensure proper indexes for queries

6. **CORS carefully** - Don't allow all origins in production

## Support

For configuration issues, check:
- `application.properties` file
- Browser console (F12) for frontend errors
- Application logs in console/log file
