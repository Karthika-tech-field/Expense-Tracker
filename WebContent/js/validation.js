/* ============================================================
   validation.js - Client-side form validation & UI helpers
   
   NOTE: This validation runs in the browser for instant feedback.
   It does NOT replace server-side validation (done in Servlets) -
   both layers are needed for a secure application.
   ============================================================ */

// ---------- Sidebar toggle (mobile + desktop) ----------
document.addEventListener('DOMContentLoaded', function () {
    var toggleBtn = document.getElementById('sidebarToggle');
    var sidebar = document.querySelector('.sidebar');

    if (toggleBtn && sidebar) {
        toggleBtn.addEventListener('click', function () {
            if (window.innerWidth <= 768) {
                sidebar.classList.toggle('show');
            } else {
                sidebar.classList.toggle('collapsed');
            }
        });
    }

    // Auto-hide alert messages after 4 seconds
    var alerts = document.querySelectorAll('.alert-auto-hide');
    alerts.forEach(function (alert) {
        setTimeout(function () {
            alert.style.transition = 'opacity 0.5s ease';
            alert.style.opacity = '0';
            setTimeout(function () { alert.remove(); }, 500);
        }, 4000);
    });
});

// ---------- Registration Form Validation ----------
function validateRegisterForm() {
    var fullName = document.getElementById('fullName').value.trim();
    var email = document.getElementById('email').value.trim();
    var mobile = document.getElementById('mobile').value.trim();
    var username = document.getElementById('username').value.trim();
    var password = document.getElementById('password').value;
    var confirmPassword = document.getElementById('confirmPassword').value;

    var emailPattern = /^[\w.+-]+@[\w-]+\.[a-zA-Z]{2,}$/;
    var mobilePattern = /^[0-9]{10}$/;

    if (fullName === '') {
        showError('Full name is required.');
        return false;
    }
    if (!emailPattern.test(email)) {
        showError('Please enter a valid email address.');
        return false;
    }
    if (!mobilePattern.test(mobile)) {
        showError('Please enter a valid 10-digit mobile number.');
        return false;
    }
    if (username.length < 3) {
        showError('Username must be at least 3 characters.');
        return false;
    }
    if (password.length < 6) {
        showError('Password must be at least 6 characters.');
        return false;
    }
    if (password !== confirmPassword) {
        showError('Passwords do not match.');
        return false;
    }
    return true; // All checks passed - form can submit
}

// ---------- Login Form Validation ----------
function validateLoginForm() {
    var username = document.getElementById('username').value.trim();
    var password = document.getElementById('password').value;

    if (username === '' || password === '') {
        showError('Please enter both username and password.');
        return false;
    }
    return true;
}

// ---------- Income / Expense Form Validation ----------
function validateTransactionForm() {
    var title = document.getElementById('title').value.trim();
    var category = document.getElementById('category').value;
    var amount = document.getElementById('amount').value;
    var date = document.getElementById('transactionDate').value;

    if (title === '') {
        showError('Title is required.');
        return false;
    }
    if (category === '') {
        showError('Please select a category.');
        return false;
    }
    if (amount === '' || parseFloat(amount) <= 0) {
        showError('Please enter a valid amount greater than 0.');
        return false;
    }
    if (date === '') {
        showError('Please select a date.');
        return false;
    }
    return true;
}

// ---------- Change Password Validation ----------
function validatePasswordForm() {
    var oldPassword = document.getElementById('oldPassword').value;
    var newPassword = document.getElementById('newPassword').value;
    var confirmPassword = document.getElementById('confirmPassword').value;

    if (oldPassword === '') {
        showError('Please enter your current password.');
        return false;
    }
    if (newPassword.length < 6) {
        showError('New password must be at least 6 characters.');
        return false;
    }
    if (newPassword !== confirmPassword) {
        showError('New passwords do not match.');
        return false;
    }
    return true;
}

// ---------- Helper: show a temporary inline error message ----------
function showError(message) {
    var existing = document.getElementById('jsErrorAlert');
    if (existing) existing.remove();

    var alertDiv = document.createElement('div');
    alertDiv.id = 'jsErrorAlert';
    alertDiv.className = 'alert alert-danger alert-auto-hide mt-2';
    alertDiv.textContent = message;

    var form = document.querySelector('form');
    form.parentNode.insertBefore(alertDiv, form);

    setTimeout(function () {
        alertDiv.style.transition = 'opacity 0.5s ease';
        alertDiv.style.opacity = '0';
        setTimeout(function () { alertDiv.remove(); }, 500);
    }, 4000);
}

// ---------- Delete Confirmation ----------
function confirmDelete(itemName) {
    return confirm('Are you sure you want to delete "' + itemName + '"? This action cannot be undone.');
}

// ---------- Date Filter Quick-Select (Today / Week / Month) ----------
function setDateFilter(range) {
    var today = new Date();
    var fromInput = document.getElementById('fromDate');
    var toInput = document.getElementById('toDate');

    var toStr = formatDate(today);
    var fromDate = new Date();

    if (range === 'today') {
        fromDate = today;
    } else if (range === 'week') {
        fromDate.setDate(today.getDate() - 7);
    } else if (range === 'month') {
        fromDate.setDate(1); // first day of current month
    }

    fromInput.value = formatDate(fromDate);
    toInput.value = toStr;

    // Auto-submit the filter form
    document.getElementById('searchForm').submit();
}

// Format a JS Date object as YYYY-MM-DD (required for HTML date inputs)
function formatDate(date) {
    var year = date.getFullYear();
    var month = String(date.getMonth() + 1).padStart(2, '0');
    var day = String(date.getDate()).padStart(2, '0');
    return year + '-' + month + '-' + day;
}
