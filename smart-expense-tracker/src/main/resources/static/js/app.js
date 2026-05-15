// API Base URL
const API_BASE = 'http://localhost:8080/api';

// Global Variables
let currentUserId = null;
let currentUsername = null;
let currentFullName = null;
let chartInstances = {};

// Category Options
const INCOME_CATEGORIES = ['Salary', 'Freelance', 'Investment', 'Business', 'Bonus', 'Other'];
const EXPENSE_CATEGORIES = ['Food', 'Transport', 'Entertainment', 'Shopping', 'Utilities', 'Education', 'Health', 'Other'];

// Initialize
document.addEventListener('DOMContentLoaded', () => {
    setDefaultDateTime();
    populateCategoryOptions();
    populateYears();
});

// Auth Functions
function switchTab(tab) {
    // kept for compatibility with existing code paths
    showPage(tab);
}

function register() {
    const username = document.getElementById('regUsername').value;
    const email = document.getElementById('regEmail').value;
    const password = document.getElementById('regPassword').value;
    const fullName = document.getElementById('regFullName').value;
    const budget = parseFloat(document.getElementById('regBudget').value);
    
    if (!username || !email || !password || !fullName || !budget) {
        showError('registerError', 'All fields are required');
        return;
    }
    
    const userData = {
        username,
        email,
        password,
        fullName,
        budget
    };
    
    fetch(`${API_BASE}/auth/register`, {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify(userData)
    })
    .then(res => res.json())
    .then(data => {
        if (data.data) {
            alert('Registration successful! Please login.');
            showPage('login');
            clearRegisterForm();
        } else {
            showError('registerError', data.message);
        }
    })
    .catch(err => showError('registerError', 'Registration failed: ' + err.message));
}

function login() {
    const username = document.getElementById('loginUsername').value;
    const password = document.getElementById('loginPassword').value;
    
    if (!username || !password) {
        showError('loginError', 'Username and password required');
        return;
    }
    
    const loginData = { username, password };
    
    fetch(`${API_BASE}/auth/login`, {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify(loginData)
    })
    .then(res => res.json())
    .then(data => {
        if (data.data && data.data.userId) {
            currentUserId = data.data.userId;
            currentUsername = data.data.username;
            currentFullName = data.data.fullName;
            
            document.getElementById('userGreeting').textContent = `Welcome, ${currentFullName}`;
            showPage('dashboard');
            loadDashboard();
        } else {
            showError('loginError', data.message);
        }
    })
    .catch(err => showError('loginError', 'Login failed: ' + err.message));
}

function logout() {
    currentUserId = null;
    currentUsername = null;
    currentFullName = null;
    
    document.getElementById('loginUsername').value = '';
    document.getElementById('loginPassword').value = '';
    
    showPage('login');
}

// Page Navigation
function showPage(pageName) {
    document.querySelectorAll('.page').forEach(page => page.classList.remove('active'));
    document.getElementById(pageName + 'Page').classList.add('active');
}

function showSection(sectionName) {
    document.querySelectorAll('.section').forEach(section => section.classList.remove('active'));
    document.getElementById(sectionName + 'Section').classList.add('active');
    
    document.querySelectorAll('.nav-item').forEach(item => item.classList.remove('active'));
    event.target.classList.add('active');
    
    if (sectionName === 'overview') {
        loadDashboard();
    } else if (sectionName === 'transactions') {
        loadTransactions();
    } else if (sectionName === 'analytics') {
        updateAnalytics();
    }
}

// Dashboard Functions
function loadDashboard() {
    fetch(`${API_BASE}/analytics/dashboard/${currentUserId}`)
    .then(res => res.json())
    .then(data => {
        if (data.data) {
            const dashboard = data.data;
            document.getElementById('totalIncomeDisplay').textContent = '₹' + dashboard.totalIncome.toFixed(2);
            document.getElementById('totalExpenseDisplay').textContent = '₹' + dashboard.totalExpense.toFixed(2);
            document.getElementById('balanceDisplay').textContent = '₹' + dashboard.balance.toFixed(2);
            document.getElementById('budgetPercentageDisplay').textContent = dashboard.budgetPercentage.toFixed(0) + '%';
            
            drawBudgetChart(dashboard.budgetPercentage);
            drawIncomeExpenseChart(dashboard.totalIncome, dashboard.totalExpense);
        }
    })
    .catch(err => console.error('Error loading dashboard:', err));
}

function drawBudgetChart(percentage) {
    const ctx = document.getElementById('budgetChart').getContext('2d');
    
    if (chartInstances.budget) {
        chartInstances.budget.destroy();
    }
    
    chartInstances.budget = new Chart(ctx, {
        type: 'doughnut',
        data: {
            labels: ['Used', 'Remaining'],
            datasets: [{
                data: [percentage, 100 - percentage],
                backgroundColor: [
                    getPercentageColor(percentage),
                    '#e5e7eb'
                ],
                borderColor: 'white',
                borderWidth: 2
            }]
        },
        options: {
            responsive: true,
            maintainAspectRatio: true,
            plugins: {
                legend: {
                    position: 'bottom'
                }
            }
        }
    });
}

function drawIncomeExpenseChart(income, expense) {
    const ctx = document.getElementById('incomeExpenseChart').getContext('2d');
    
    if (chartInstances.incomeExpense) {
        chartInstances.incomeExpense.destroy();
    }
    
    chartInstances.incomeExpense = new Chart(ctx, {
        type: 'bar',
        data: {
            labels: ['Income', 'Expense'],
            datasets: [{
                label: 'Amount (₹)',
                data: [income, expense],
                backgroundColor: [
                    '#10b981',
                    '#ef4444'
                ],
                borderRadius: 6
            }]
        },
        options: {
            responsive: true,
            maintainAspectRatio: true,
            plugins: {
                legend: {
                    display: false
                }
            },
            scales: {
                y: {
                    beginAtZero: true
                }
            }
        }
    });
}

// Transaction Functions
function addTransaction() {
    const type = document.getElementById('transactionType').value;
    const category = document.getElementById('transactionCategory').value;
    const amount = parseFloat(document.getElementById('transactionAmount').value);
    const description = document.getElementById('transactionDescription').value;
    const date = document.getElementById('transactionDate').value;
    
    if (!category || !amount || !description || !date) {
        showError('addTransactionError', 'All fields are required');
        return;
    }
    
    const transactionData = {
        type,
        category,
        amount,
        description,
        transactionDate: new Date(date).toISOString()
    };
    
    fetch(`${API_BASE}/transactions/add/${currentUserId}`, {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify(transactionData)
    })
    .then(res => res.json())
    .then(data => {
        if (data.data) {
            showSuccess('addTransactionSuccess', 'Transaction added successfully!');
            clearTransactionForm();
            setTimeout(() => {
                loadDashboard();
                loadTransactions();
            }, 1000);
        } else {
            showError('addTransactionError', data.message);
        }
    })
    .catch(err => showError('addTransactionError', 'Error adding transaction: ' + err.message));
}

function loadTransactions() {
    fetch(`${API_BASE}/transactions/all/${currentUserId}`)
    .then(res => res.json())
    .then(data => {
        if (data.data) {
            displayTransactions(data.data);
        }
    })
    .catch(err => console.error('Error loading transactions:', err));
}

function displayTransactions(transactions) {
    const list = document.getElementById('transactionsList');
    
    if (transactions.length === 0) {
        list.innerHTML = '<div class="empty-state"><p>No transactions found</p></div>';
        return;
    }
    
    list.innerHTML = transactions.map(t => `
        <div class="transaction-item ${t.type.toLowerCase()}">
            <div class="transaction-info">
                <div class="transaction-category">${t.category}</div>
                <div class="transaction-description">${t.description}</div>
                <div class="transaction-date">${new Date(t.transactionDate).toLocaleDateString()}</div>
            </div>
            <div class="transaction-amount ${t.type.toLowerCase()}">
                ${t.type === 'INCOME' ? '+' : '-'} ₹${t.amount.toFixed(2)}
            </div>
            <button class="btn-delete" onclick="deleteTransaction(${t.id})">Delete</button>
        </div>
    `).join('');
}

function deleteTransaction(id) {
    if (confirm('Are you sure you want to delete this transaction?')) {
        fetch(`${API_BASE}/transactions/delete/${id}`, {
            method: 'DELETE'
        })
        .then(res => res.json())
        .then(data => {
            loadTransactions();
            loadDashboard();
        })
        .catch(err => console.error('Error deleting transaction:', err));
    }
}

function searchTransactions() {
    const query = document.getElementById('searchQuery').value;
    if (!query) {
        loadTransactions();
        return;
    }
    
    fetch(`${API_BASE}/transactions/search/${currentUserId}?query=${encodeURIComponent(query)}`)
    .then(res => res.json())
    .then(data => {
        if (data.data) {
            displayTransactions(data.data);
        }
    })
    .catch(err => console.error('Error searching transactions:', err));
}

// Analytics Functions
function updateAnalytics() {
    const year = document.getElementById('analyticsYear').value;
    const month = document.getElementById('analyticsMonth').value;
    
    if (!year) return;
    
    if (month) {
        // Monthly analytics
        fetch(`${API_BASE}/analytics/category-monthly/${currentUserId}/EXPENSE/${year}/${month}`)
        .then(res => res.json())
        .then(data => {
            if (data.data) {
                drawExpenseCategoryChart(data.data);
            }
        })
        .catch(err => console.error('Error:', err));
        
        fetch(`${API_BASE}/analytics/category-monthly/${currentUserId}/INCOME/${year}/${month}`)
        .then(res => res.json())
        .then(data => {
            if (data.data) {
                drawIncomeCategoryChart(data.data);
            }
        })
        .catch(err => console.error('Error:', err));
    } else {
        // Yearly analytics
        fetch(`${API_BASE}/analytics/category/${currentUserId}/EXPENSE`)
        .then(res => res.json())
        .then(data => {
            if (data.data) {
                drawExpenseCategoryChart(data.data);
            }
        })
        .catch(err => console.error('Error:', err));
        
        fetch(`${API_BASE}/analytics/category/${currentUserId}/INCOME`)
        .then(res => res.json())
        .then(data => {
            if (data.data) {
                drawIncomeCategoryChart(data.data);
            }
        })
        .catch(err => console.error('Error:', err));
    }
    
    // Monthly Trend
    fetch(`${API_BASE}/analytics/trend/${currentUserId}/EXPENSE/${year}`)
    .then(res => res.json())
    .then(data => {
        if (data.data) {
            drawMonthlyTrendChart(data.data);
        }
    })
    .catch(err => console.error('Error:', err));
}

function drawExpenseCategoryChart(data) {
    const ctx = document.getElementById('expenseCategoryChart').getContext('2d');
    
    if (chartInstances.expenseCategory) {
        chartInstances.expenseCategory.destroy();
    }
    
    chartInstances.expenseCategory = new Chart(ctx, {
        type: 'pie',
        data: {
            labels: data.map(d => d.category),
            datasets: [{
                data: data.map(d => d.totalAmount),
                backgroundColor: [
                    '#ef4444',
                    '#f97316',
                    '#eab308',
                    '#22c55e',
                    '#06b6d4',
                    '#3b82f6',
                    '#8b5cf6'
                ]
            }]
        },
        options: {
            responsive: true,
            maintainAspectRatio: true,
            plugins: {
                legend: {
                    position: 'bottom'
                }
            }
        }
    });
}

function drawIncomeCategoryChart(data) {
    const ctx = document.getElementById('incomeCategoryChart').getContext('2d');
    
    if (chartInstances.incomeCategory) {
        chartInstances.incomeCategory.destroy();
    }
    
    chartInstances.incomeCategory = new Chart(ctx, {
        type: 'doughnut',
        data: {
            labels: data.map(d => d.category),
            datasets: [{
                data: data.map(d => d.totalAmount),
                backgroundColor: [
                    '#10b981',
                    '#14b8a6',
                    '#06b6d4',
                    '#3b82f6',
                    '#8b5cf6'
                ]
            }]
        },
        options: {
            responsive: true,
            maintainAspectRatio: true,
            plugins: {
                legend: {
                    position: 'bottom'
                }
            }
        }
    });
}

function drawMonthlyTrendChart(data) {
    const ctx = document.getElementById('monthlyTrendChart').getContext('2d');
    
    if (chartInstances.monthlyTrend) {
        chartInstances.monthlyTrend.destroy();
    }
    
    const monthNames = ['Jan', 'Feb', 'Mar', 'Apr', 'May', 'Jun', 'Jul', 'Aug', 'Sep', 'Oct', 'Nov', 'Dec'];
    
    chartInstances.monthlyTrend = new Chart(ctx, {
        type: 'line',
        data: {
            labels: monthNames,
            datasets: [{
                label: 'Expense (₹)',
                data: Object.values(data),
                borderColor: '#ef4444',
                backgroundColor: 'rgba(239, 68, 68, 0.1)',
                tension: 0.4,
                fill: true,
                pointBackgroundColor: '#ef4444',
                pointBorderColor: '#fff',
                pointBorderWidth: 2,
                pointRadius: 5
            }]
        },
        options: {
            responsive: true,
            maintainAspectRatio: true,
            plugins: {
                legend: {
                    display: true
                }
            },
            scales: {
                y: {
                    beginAtZero: true
                }
            }
        }
    });
}

// Helper Functions
function populateCategoryOptions() {
    const select = document.getElementById('transactionCategory');
    
    const transactionType = document.getElementById('transactionType');
    transactionType.addEventListener('change', () => {
        select.innerHTML = '<option value="">Select Category</option>';
        
        const categories = transactionType.value === 'INCOME' ? INCOME_CATEGORIES : EXPENSE_CATEGORIES;
        categories.forEach(cat => {
            const option = document.createElement('option');
            option.value = cat;
            option.textContent = cat;
            select.appendChild(option);
        });
    });
    
    // Initial load
    select.innerHTML = '<option value="">Select Category</option>';
    EXPENSE_CATEGORIES.forEach(cat => {
        const option = document.createElement('option');
        option.value = cat;
        option.textContent = cat;
        select.appendChild(option);
    });
}

function populateYears() {
    const select = document.getElementById('analyticsYear');
    const currentYear = new Date().getFullYear();
    
    for (let i = currentYear; i >= currentYear - 5; i--) {
        const option = document.createElement('option');
        option.value = i;
        option.textContent = i;
        select.appendChild(option);
    }
    
    select.value = currentYear;
    
    // Populate months
    populateMonths();
}

function populateMonths() {
    const select = document.getElementById('analyticsMonth');
    const monthNames = ['January', 'February', 'March', 'April', 'May', 'June', 
                       'July', 'August', 'September', 'October', 'November', 'December'];
    
    select.innerHTML = '<option value="">All Months</option>';
    monthNames.forEach((month, index) => {
        const option = document.createElement('option');
        option.value = index + 1;
        option.textContent = month;
        select.appendChild(option);
    });
}

function filterByMonth() {
    loadTransactions();
}

function setDefaultDateTime() {
    const now = new Date();
    const year = now.getFullYear();
    const month = String(now.getMonth() + 1).padStart(2, '0');
    const day = String(now.getDate()).padStart(2, '0');
    const hours = String(now.getHours()).padStart(2, '0');
    const minutes = String(now.getMinutes()).padStart(2, '0');
    
    document.getElementById('transactionDate').value = `${year}-${month}-${day}T${hours}:${minutes}`;
}

function clearTransactionForm() {
    document.getElementById('transactionType').value = 'INCOME';
    document.getElementById('transactionCategory').value = '';
    document.getElementById('transactionAmount').value = '';
    document.getElementById('transactionDescription').value = '';
    setDefaultDateTime();
    clearMessages('addTransactionError', 'addTransactionSuccess');
}

function clearRegisterForm() {
    document.getElementById('regUsername').value = '';
    document.getElementById('regEmail').value = '';
    document.getElementById('regPassword').value = '';
    document.getElementById('regFullName').value = '';
    document.getElementById('regBudget').value = '';
}

function showError(elementId, message) {
    const element = document.getElementById(elementId);
    element.textContent = message;
    element.classList.add('show');
}

function showSuccess(elementId, message) {
    const element = document.getElementById(elementId);
    element.textContent = message;
    element.classList.add('show');
}

function clearMessages(errorId, successId) {
    const errorElement = document.getElementById(errorId);
    const successElement = document.getElementById(successId);
    
    errorElement.classList.remove('show');
    successElement.classList.remove('show');
    
    setTimeout(() => {
        errorElement.classList.remove('show');
        successElement.classList.remove('show');
    }, 3000);
}

function getPercentageColor(percentage) {
    if (percentage <= 50) return '#10b981';
    if (percentage <= 80) return '#f59e0b';
    return '#ef4444';
}
