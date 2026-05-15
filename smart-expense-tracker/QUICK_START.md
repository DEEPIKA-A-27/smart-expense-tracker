# Quick Start Guide

## 5-Minute Setup

### Step 1: Prerequisites Check
- Java 21 installed? → `java -version`
- MySQL 8.0+ running? → Check MySQL service
- Maven installed? → `mvn -version`

### Step 2: Database Setup
Open MySQL and run:

```bash
mysql -u root -p < database-setup.sql
```

Or manually:
```sql
CREATE DATABASE expense_tracker_db;
```

### Step 3: Configure Database Credentials

Edit: `src/main/resources/application.properties`

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/expense_tracker_db
spring.datasource.username=root
spring.datasource.password=your_password
```

### Step 4: Build and Run

```bash
mvn clean install
mvn spring-boot:run
```

### Step 5: Access Application

Open browser and go to: `http://localhost:8080`

## Demo Credentials

- **Username:** demo
- **Password:** password
- **Monthly Budget:** ₹50,000

## Troubleshooting

### MySQL Connection Failed
```bash
# Windows
net start MySQL80

# Linux
sudo systemctl start mysql

# macOS
brew services start mysql
```

### Port 8080 Already in Use
Edit `application.properties`:
```properties
server.port=8081
```

### No Database Selected Error
Ensure `application.properties` has correct database URL:
```
spring.datasource.url=jdbc:mysql://localhost:3306/expense_tracker_db
```

## Features Overview

| Feature | How to Use |
|---------|-----------|
| **Login** | Use demo credentials or register |
| **Add Transaction** | Click "Add Transaction", fill form, click "Add" |
| **View Dashboard** | All stats auto-update in real-time |
| **Search** | Use search bar in Transactions section |
| **Analytics** | Select year/month and view charts |
| **Budget Tracking** | Budget status shows in Dashboard |

## Project Files

```
smart-expense-tracker/
├── pom.xml                    # Maven configuration
├── database-setup.sql         # Database schema
├── src/main/
│   ├── java/com/expensetracker/
│   │   ├── ExpenseTrackerApplication.java
│   │   ├── controller/        # REST endpoints
│   │   ├── service/           # Business logic
│   │   ├── model/             # JPA entities
│   │   ├── repository/        # Data access
│   │   └── dto/               # Data objects
│   ├── resources/
│   │   └── application.properties
│   └── webapp/
│       ├── index.html
│       ├── css/style.css
│       └── js/app.js
└── README.md
```

## API Base URL
```
http://localhost:8080/api
```

## Next Steps

1. ✅ Register a new account
2. ✅ Set your monthly budget
3. ✅ Add some transactions (both income and expense)
4. ✅ View analytics and charts
5. ✅ Explore all features

## Need Help?

- Check `README.md` for detailed documentation
- Review API endpoints section
- Check browser console (F12) for errors
- Check application logs in console

---

**Happy Tracking! 💰**
