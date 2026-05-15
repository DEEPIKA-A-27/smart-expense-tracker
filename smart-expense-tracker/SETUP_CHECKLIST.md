# Setup & Verification Checklist

## ✅ Pre-Setup Requirements

- [ ] Java 21 installed
  ```bash
  java -version
  # Should show: 21.x.x
  ```

- [ ] MySQL 8.0+ installed and running
  ```bash
  mysql --version
  # Should show: 8.0.x or higher
  ```

- [ ] Maven 3.8+ installed
  ```bash
  mvn -version
  # Should show: 3.8.x or higher
  ```

- [ ] Git installed (optional, for version control)
  ```bash
  git --version
  ```

## ✅ Database Setup Checklist

### Create Database
- [ ] Start MySQL service
- [ ] Connect to MySQL
  ```bash
  mysql -u root -p
  ```
- [ ] Create database
  ```sql
  CREATE DATABASE expense_tracker_db;
  ```
- [ ] Verify creation
  ```sql
  SHOW DATABASES;
  ```

### Alternative: Using SQL Script
- [ ] Run database setup script
  ```bash
  mysql -u root -p < database-setup.sql
  ```

## ✅ Application Configuration

### Update credentials in `application.properties`
- [ ] Database URL: `spring.datasource.url`
- [ ] Database username: `spring.datasource.username`
- [ ] Database password: `spring.datasource.password`
- [ ] Server port: `server.port` (default: 8080)

### Verify File Location
- [ ] File path: `src/main/resources/application.properties`
- [ ] File exists and is readable

## ✅ Build Process

### Run Maven Build
- [ ] Navigate to project directory
  ```bash
  cd c:\Expense Tracker\smart-expense-tracker
  ```

- [ ] Clean previous builds
  ```bash
  mvn clean
  ```

- [ ] Install dependencies
  ```bash
  mvn install
  ```

- [ ] Build project
  ```bash
  mvn compile
  ```

### Check for Errors
- [ ] No compilation errors
- [ ] No dependency resolution errors
- [ ] BUILD SUCCESS message shown

## ✅ Run Application

### Start with Maven
- [ ] Run Spring Boot
  ```bash
  mvn spring-boot:run
  ```

- [ ] Wait for startup complete
- [ ] See message: "Started ExpenseTrackerApplication"
- [ ] Port 8080 accessible

### Alternative: Run JAR
- [ ] Build JAR
  ```bash
  mvn package
  ```

- [ ] Run JAR
  ```bash
  java -jar target/smart-expense-tracker-1.0.0.jar
  ```

## ✅ Verify Backend

- [ ] Application running on `http://localhost:8080`
- [ ] No errors in console
- [ ] Database connection established
- [ ] Test API endpoint:
  ```bash
  # Using curl or Postman
  GET http://localhost:8080/api/auth/login
  # Should return 405 (Method Not Allowed) or similar
  ```

## ✅ Access Frontend

- [ ] Open browser
- [ ] Navigate to: `http://localhost:8080`
- [ ] See login page
- [ ] Frontend loads without JavaScript errors (Check F12 console)

## ✅ Test Registration

- [ ] Click "Register" tab
- [ ] Fill registration form:
  - [ ] Username: `testuser`
  - [ ] Email: `test@example.com`
  - [ ] Password: `Test@123`
  - [ ] Full Name: `Test User`
  - [ ] Monthly Budget: `50000`
- [ ] Click "Register" button
- [ ] See success message or error details

## ✅ Test Login

### Using Demo Account
- [ ] Username: `demo`
- [ ] Password: `password`
- [ ] Click "Login"
- [ ] Should see dashboard

### Using New Account
- [ ] Use credentials from registration
- [ ] Login should succeed
- [ ] Redirect to dashboard

## ✅ Verify Dashboard

- [ ] Dashboard page loads
- [ ] See "Welcome" message with user name
- [ ] Sidebar visible with menu items
- [ ] Four stat cards visible:
  - [ ] Total Income: ₹0
  - [ ] Total Expense: ₹0
  - [ ] Balance: ₹0
  - [ ] Budget Status: 0%

## ✅ Test Core Features

### Add Transaction
- [ ] Click "Add Transaction"
- [ ] Select type (Income/Expense)
- [ ] Select category
- [ ] Enter amount
- [ ] Enter description
- [ ] Set date/time
- [ ] Click "Add Transaction"
- [ ] See success message
- [ ] Transaction appears in list

### View Transactions
- [ ] Click "Transactions"
- [ ] See all transactions in list
- [ ] Each transaction shows:
  - [ ] Category
  - [ ] Description
  - [ ] Amount
  - [ ] Delete button

### Search Functionality
- [ ] Enter search term
- [ ] Click "Search"
- [ ] See filtered results

### View Analytics
- [ ] Click "Analytics"
- [ ] Select year/month
- [ ] See charts loading
- [ ] Multiple chart types visible:
  - [ ] Pie chart
  - [ ] Bar chart
  - [ ] Line chart

## ✅ Test Responsive Design

### Desktop View
- [ ] All elements visible
- [ ] Layout looks good
- [ ] Charts render properly
- [ ] No horizontal scroll

### Tablet View
- [ ] Press F12 (DevTools)
- [ ] Set viewport to 768x1024
- [ ] Sidebar collapses or adjusts
- [ ] Content still readable

### Mobile View
- [ ] Set viewport to 375x667
- [ ] Navigation stacks vertically
- [ ] Charts stack vertically
- [ ] Touch-friendly buttons
- [ ] No overflow issues

## ✅ API Testing (Optional)

### Test Authentication
- [ ] POST `/api/auth/register`
  ```json
  {
    "username": "testapi",
    "email": "api@test.com",
    "password": "Test@123",
    "fullName": "API Tester",
    "budget": 50000
  }
  ```

- [ ] POST `/api/auth/login`
  ```json
  {
    "username": "demo",
    "password": "password"
  }
  ```

### Test Transactions
- [ ] GET `/api/transactions/all/{userId}`
- [ ] POST `/api/transactions/add/{userId}`
- [ ] GET `/api/transactions/monthly/{userId}/{year}/{month}`

### Test Analytics
- [ ] GET `/api/analytics/dashboard/{userId}`
- [ ] GET `/api/analytics/category/{userId}/{type}`
- [ ] GET `/api/analytics/trend/{userId}/{type}/{year}`

## ✅ Browser Console Check

### Verify No Errors
- [ ] Press F12 to open DevTools
- [ ] Go to "Console" tab
- [ ] Should see no red error messages
- [ ] Only informational or warning messages acceptable

### Check Network Tab
- [ ] Go to "Network" tab
- [ ] Reload page
- [ ] All requests should complete (200 status)
- [ ] No failed requests (4xx, 5xx status)

## ✅ Database Verification

### Connect to MySQL
- [ ] Open MySQL client
- [ ] Connect: `mysql -u root -p`
- [ ] Use database: `USE expense_tracker_db;`

### Check Tables
- [ ] `SHOW TABLES;` - Should show:
  - [ ] users
  - [ ] transactions
  - [ ] budget_alerts

### Verify Data
- [ ] `SELECT COUNT(*) FROM users;`
- [ ] `SELECT COUNT(*) FROM transactions;`
- [ ] Data matches application

## ✅ Documentation Verification

- [ ] README.md exists and readable
- [ ] QUICK_START.md accessible
- [ ] CONFIGURATION.md present
- [ ] DEVELOPER_GUIDE.md available
- [ ] DATABASE.md explains schema
- [ ] All links work correctly

## ✅ Performance Check

- [ ] Dashboard loads in < 2 seconds
- [ ] Charts render in < 1 second
- [ ] Search results instant
- [ ] No UI freezing
- [ ] Smooth navigation

## ✅ Security Verification

- [ ] Passwords not visible in network tab
- [ ] No sensitive data in console
- [ ] No API keys exposed
- [ ] CORS configured properly
- [ ] No security warnings

## ✅ Final Testing

### Complete User Journey
1. [ ] Start fresh session
2. [ ] Register new account
3. [ ] Login with credentials
4. [ ] See dashboard
5. [ ] Add 5 transactions (mix of income/expense)
6. [ ] View transactions list
7. [ ] Search for transaction
8. [ ] View analytics
9. [ ] Check charts update
10. [ ] Logout

### Error Handling
- [ ] Try invalid login - see error message
- [ ] Try duplicate username - see error
- [ ] Try empty form fields - see validation
- [ ] Try invalid amount - see error
- [ ] Delete transaction - confirm dialog appears

## ✅ Troubleshooting Completed

### If any issues:
- [ ] Check QUICK_START.md troubleshooting section
- [ ] Check CONFIGURATION.md for settings
- [ ] Review console error messages
- [ ] Check network tab for failed requests
- [ ] Review database connection

## ✅ Production Ready Checklist

- [ ] Change default database password
- [ ] Update security configurations
- [ ] Enable HTTPS
- [ ] Set appropriate log levels
- [ ] Configure backups
- [ ] Test under load
- [ ] Document deployment steps
- [ ] Create backup strategy

## ✅ Deployment Ready

- [ ] All tests passing
- [ ] No known issues
- [ ] Documentation complete
- [ ] Code reviewed
- [ ] Performance acceptable
- [ ] Security verified
- [ ] Database optimized
- [ ] Ready for production

## ✅ Post-Deployment

- [ ] Monitor application performance
- [ ] Check error logs regularly
- [ ] Verify data integrity
- [ ] Test backups
- [ ] Monitor database size
- [ ] Plan for scaling
- [ ] Regular security updates

---

## 📝 Notes Section

### Issues Encountered:
```
[Note: Record any issues found during setup]
```

### Solutions Applied:
```
[Note: Record solutions for future reference]
```

### Customizations Made:
```
[Note: Record any customizations to the project]
```

---

**Setup Date:** ________________  
**Verified By:** ________________  
**Status:** ☐ READY FOR USE | ☐ ISSUES FOUND

**Last Verified:** May 14, 2026  
**Next Review Date:** ________________
