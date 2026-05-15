# Smart Expense Tracker with Analytics

A modern, full-stack expense tracking application with advanced analytics features. Built with Spring Boot, MySQL, and vanilla JavaScript.

## Features

✅ **User Authentication**
- Secure registration and login
- Password encryption using BCrypt
- Session management

✅ **Income & Expense Tracking**
- Add income and expense transactions
- Categorize transactions
- Add descriptions and dates
- View transaction history

✅ **Category-wise Tracking**
- Multiple predefined categories
- Filter transactions by category
- Category-wise analytics

✅ **Monthly Analytics Charts**
- Income vs Expense comparison
- Category-wise distribution (Pie charts)
- Monthly trend analysis
- Budget progress visualization

✅ **Budget Alerts**
- Set monthly budget
- Track spending against budget
- Visual budget progress indicators
- Budget percentage tracking

✅ **Search & Filters**
- Search transactions by description or category
- Filter by transaction type
- Filter by month
- Advanced analytics filters

✅ **Responsive Dashboard**
- Mobile-friendly design
- Clean, modern UI
- Real-time data updates
- Interactive charts (Chart.js)

## Tech Stack

**Backend:**
- Java 21
- Spring Boot 3.2.0
- Spring Data JPA
- Spring Security
- MySQL 8.0

**Frontend:**
- HTML5
- CSS3
- JavaScript (Vanilla)
- Chart.js for analytics

**Database:**
- MySQL 8.0+

## Project Structure

```
smart-expense-tracker/
├── src/
│   ├── main/
│   │   ├── java/com/expensetracker/
│   │   │   ├── controller/          # REST Controllers
│   │   │   ├── service/             # Business Logic
│   │   │   ├── model/               # Entity Classes
│   │   │   ├── repository/          # Data Access Layer
│   │   │   ├── dto/                 # Data Transfer Objects
│   │   │   └── config/              # Configuration Classes
│   │   ├── resources/
│   │   │   └── application.properties  # Application config
│   │   └── webapp/
│   │       ├── index.html           # Main HTML
│   │       ├── css/
│   │       │   └── style.css        # Styling
│   │       └── js/
│   │           └── app.js           # Frontend Logic
│   └── test/
├── pom.xml                           # Maven Dependencies
└── README.md
```

## Prerequisites

1. **Java 21** - [Download](https://www.oracle.com/java/technologies/downloads/#java21)
2. **MySQL 8.0+** - [Download](https://dev.mysql.com/downloads/mysql/)
3. **Maven 3.8+** - [Download](https://maven.apache.org/download.cgi)

## Installation & Setup

### 1. Database Setup

Create the database and tables:

```sql
CREATE DATABASE expense_tracker_db;
USE expense_tracker_db;
```

The tables will be created automatically by Hibernate when you run the application.

### 2. Update Database Credentials

Edit `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/expense_tracker_db
spring.datasource.username=root
spring.datasource.password=your_mysql_password
```

### 3. Build the Project

```bash
cd smart-expense-tracker
mvn clean install
```

### 4. Run the Application

```bash
mvn spring-boot:run
```

Or run the JAR file:

```bash
mvn package
java -jar target/smart-expense-tracker-1.0.0.jar
```

The application will start on `http://localhost:8080`

## Usage

### 1. Register a New Account
- Open `http://localhost:8080` in your browser
- Click on "Register" tab
- Fill in your details and set your monthly budget
- Click "Register"

### 2. Login
- Enter your username and password
- Click "Login"

### 3. Add Transactions
- Click "Add Transaction" in the sidebar
- Select transaction type (Income/Expense)
- Choose a category
- Enter amount and description
- Click "Add Transaction"

### 4. View Dashboard
- Overview section shows key metrics
- Total Income, Expense, Balance, and Budget Status
- Visual charts for budget progress and income vs expense comparison

### 5. View Transactions
- Click "Transactions" to see all transactions
- Search transactions using the search bar
- Filter by month
- Delete transactions if needed

### 6. Analytics
- Click "Analytics" to view detailed analysis
- See category-wise distribution of income and expenses
- View monthly trends
- Select specific months for detailed analysis

## API Endpoints

### Authentication
- `POST /api/auth/register` - Register new user
- `POST /api/auth/login` - Login user

### Transactions
- `POST /api/transactions/add/{userId}` - Add transaction
- `GET /api/transactions/all/{userId}` - Get all transactions
- `GET /api/transactions/type/{userId}/{type}` - Get by type
- `GET /api/transactions/category/{userId}/{category}` - Get by category
- `GET /api/transactions/monthly/{userId}/{year}/{month}` - Get monthly
- `GET /api/transactions/search/{userId}?query=` - Search transactions
- `DELETE /api/transactions/delete/{transactionId}` - Delete transaction

### Analytics
- `GET /api/analytics/dashboard/{userId}` - Get dashboard data
- `GET /api/analytics/category/{userId}/{type}` - Get category analytics
- `GET /api/analytics/category-monthly/{userId}/{type}/{year}/{month}` - Get monthly category analytics
- `GET /api/analytics/trend/{userId}/{type}/{year}` - Get monthly trend

## Categories

### Income Categories
- Salary
- Freelance
- Investment
- Business
- Bonus
- Other

### Expense Categories
- Food
- Transport
- Entertainment
- Shopping
- Utilities
- Education
- Health
- Other

## Features in Detail

### Dashboard Overview
- Real-time statistics
- Income and expense totals
- Current balance
- Budget utilization percentage
- Visual indicators with color coding

### Transaction Management
- Add, view, and delete transactions
- Full transaction history
- Advanced filtering options
- Search functionality

### Analytics & Reports
- Pie charts for category distribution
- Bar charts for income vs expense
- Line charts for monthly trends
- Doughnut charts for budget progress

### Budget Tracking
- Set custom monthly budget
- Track spending against budget
- Visual progress indicators
- Percentage-based alerts

## Future Enhancements

- Recurring transactions
- Budget categories
- Export reports (PDF/Excel)
- Email notifications
- Multi-language support
- Dark mode
- Mobile app
- Expense predictions using ML

## Troubleshooting

### Connection Refused
- Ensure MySQL is running
- Check database credentials in `application.properties`
- Verify port 3306 is not blocked

### CORS Errors
- Backend has CORS enabled for all origins (*)
- Frontend API calls must use correct base URL

### Port Already in Use
- Change `server.port` in `application.properties`
- Or kill process using port 8080

## Security Notes

⚠️ **For Production:**
1. Change default database credentials
2. Enable HTTPS
3. Implement JWT tokens
4. Use environment variables for secrets
5. Implement role-based access control
6. Add input validation and sanitization
7. Implement rate limiting
8. Add comprehensive logging and monitoring

## License

This project is open source and available under the MIT License.

## Support

For issues or questions, please create an issue in the repository.

---

**Version:** 1.0.0  
**Last Updated:** 2026-05-14
