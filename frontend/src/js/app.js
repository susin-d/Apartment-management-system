// API Base URL
const API_BASE = 'http://localhost:8080/api';

// Utility functions
function showError(elementId, message) {
    const element = document.getElementById(elementId);
    element.textContent = message;
    element.classList.remove('hidden');
}

function hideError(elementId) {
    const element = document.getElementById(elementId);
    element.classList.add('hidden');
}

function showSuccess(elementId, message) {
    const element = document.getElementById(elementId);
    element.textContent = message;
    element.classList.remove('hidden');
}

function hideSuccess(elementId) {
    const element = document.getElementById(elementId);
    element.classList.add('hidden');
}

// API functions
async function apiRequest(endpoint, options = {}) {
    const url = `${API_BASE}${endpoint}`;
    const config = {
        headers: {
            'Content-Type': 'application/json',
            ...options.headers
        },
        ...options
    };

    try {
        const response = await fetch(url, config);
        if (!response.ok) {
            throw new Error(`HTTP error! status: ${response.status}`);
        }
        return await response.json();
    } catch (error) {
        console.error('API request failed:', error);
        throw error;
    }
}

async function login(email, password) {
    const response = await fetch(`${API_BASE}/auth/login`, {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify({ email, password })
    });

    if (!response.ok) {
        throw new Error('Login failed');
    }

    const data = await response.json();
    localStorage.setItem('token', data.token);
    localStorage.setItem('user', JSON.stringify(data.user));
    return data;
}

async function getCurrentUser() {
    const token = localStorage.getItem('token');
    if (!token) return null;

    return await apiRequest('/users/me', {
        headers: {
            'Authorization': `Bearer ${token}`
        }
    });
}

async function getMaintenanceRequests() {
    const token = localStorage.getItem('token');
    return await apiRequest('/maintenance-requests', {
        headers: {
            'Authorization': `Bearer ${token}`
        }
    });
}

async function createMaintenanceRequest(request) {
    const token = localStorage.getItem('token');
    return await apiRequest('/maintenance-requests', {
        method: 'POST',
        headers: {
            'Authorization': `Bearer ${token}`
        },
        body: JSON.stringify(request)
    });
}

async function getComplaints() {
    const token = localStorage.getItem('token');
    return await apiRequest('/complaints', {
        headers: {
            'Authorization': `Bearer ${token}`
        }
    });
}

async function createComplaint(complaint) {
    const token = localStorage.getItem('token');
    return await apiRequest('/complaints', {
        method: 'POST',
        headers: {
            'Authorization': `Bearer ${token}`
        },
        body: JSON.stringify(complaint)
    });
}

// Form handling
function handleLogin(event) {
    event.preventDefault();
    const email = document.getElementById('email').value;
    const password = document.getElementById('password').value;

    login(email, password)
        .then(() => {
            window.location.href = 'dashboard.html';
        })
        .catch(error => {
            showError('errorMessage', 'Login failed. Please check your credentials.');
        });
}

function handleMaintenanceSubmit(event) {
    event.preventDefault();
    const title = document.getElementById('title').value;
    const description = document.getElementById('description').value;
    const priority = document.getElementById('priority').value;

    const request = {
        title,
        description,
        priority,
        status: 'PENDING'
    };

    createMaintenanceRequest(request)
        .then(() => {
            showSuccess('maintenanceSuccess', 'Maintenance request submitted successfully!');
            hideError('maintenanceError');
            document.getElementById('maintenanceForm').reset();
            loadMaintenanceRequests();
        })
        .catch(error => {
            showError('maintenanceError', 'Failed to submit maintenance request.');
            hideSuccess('maintenanceSuccess');
        });
}

function handleComplaintSubmit(event) {
    event.preventDefault();
    const title = document.getElementById('complaintTitle').value;
    const description = document.getElementById('complaintDescription').value;

    const complaint = {
        title,
        description,
        status: 'PENDING'
    };

    createComplaint(complaint)
        .then(() => {
            showSuccess('complaintSuccess', 'Complaint submitted successfully!');
            hideError('complaintError');
            document.getElementById('complaintForm').reset();
            loadComplaints();
        })
        .catch(error => {
            showError('complaintError', 'Failed to submit complaint.');
            hideSuccess('complaintSuccess');
        });
}

// Dynamic rendering
function renderMaintenanceRequests(requests) {
    const container = document.getElementById('maintenanceRequests');
    container.innerHTML = '';

    if (requests.length === 0) {
        container.innerHTML = '<p class="text-gray-500">No maintenance requests found.</p>';
        return;
    }

    requests.slice(0, 5).forEach(request => {
        const div = document.createElement('div');
        div.className = 'border-b pb-2';
        div.innerHTML = `
            <h4 class="font-semibold">${request.title}</h4>
            <p class="text-sm text-gray-600">${request.description}</p>
            <p class="text-xs text-gray-500">Status: ${request.status} | Priority: ${request.priority}</p>
        `;
        container.appendChild(div);
    });
}

function renderComplaints(complaints) {
    const container = document.getElementById('complaints');
    container.innerHTML = '';

    if (complaints.length === 0) {
        container.innerHTML = '<p class="text-gray-500">No complaints found.</p>';
        return;
    }

    complaints.slice(0, 5).forEach(complaint => {
        const div = document.createElement('div');
        div.className = 'border-b pb-2';
        div.innerHTML = `
            <h4 class="font-semibold">${complaint.title}</h4>
            <p class="text-sm text-gray-600">${complaint.description}</p>
            <p class="text-xs text-gray-500">Status: ${complaint.status}</p>
        `;
        container.appendChild(div);
    });
}

function renderMaintenanceList(requests) {
    const container = document.getElementById('maintenanceList');
    container.innerHTML = '';

    if (requests.length === 0) {
        container.innerHTML = '<p class="text-gray-500">No maintenance requests found.</p>';
        return;
    }

    requests.forEach(request => {
        const div = document.createElement('div');
        div.className = 'border rounded p-4';
        div.innerHTML = `
            <h4 class="font-semibold">${request.title}</h4>
            <p class="text-sm text-gray-600">${request.description}</p>
            <p class="text-xs text-gray-500">Status: ${request.status} | Priority: ${request.priority}</p>
        `;
        container.appendChild(div);
    });
}

function renderComplaintList(complaints) {
    const container = document.getElementById('complaintList');
    container.innerHTML = '';

    if (complaints.length === 0) {
        container.innerHTML = '<p class="text-gray-500">No complaints found.</p>';
        return;
    }

    complaints.forEach(complaint => {
        const div = document.createElement('div');
        div.className = 'border rounded p-4';
        div.innerHTML = `
            <h4 class="font-semibold">${complaint.title}</h4>
            <p class="text-sm text-gray-600">${complaint.description}</p>
            <p class="text-xs text-gray-500">Status: ${complaint.status}</p>
        `;
        container.appendChild(div);
    });
}

// Navigation and page loading
function logout() {
    localStorage.removeItem('token');
    localStorage.removeItem('user');
    window.location.href = 'login.html';
}

function checkAuth() {
    const token = localStorage.getItem('token');
    if (!token && window.location.pathname !== '/login.html') {
        window.location.href = 'login.html';
    }
}

function loadDashboard() {
    getCurrentUser().then(user => {
        if (user) {
            document.getElementById('userName').textContent = `Hello, ${user.firstName} ${user.lastName}`;
        }
    }).catch(() => {
        logout();
    });

    getMaintenanceRequests().then(requests => {
        renderMaintenanceRequests(requests);
    }).catch(console.error);

    getComplaints().then(complaints => {
        renderComplaints(complaints);
    }).catch(console.error);
}

function loadMaintenanceRequests() {
    getMaintenanceRequests().then(requests => {
        renderMaintenanceList(requests);
    }).catch(console.error);
}

function loadComplaints() {
    getComplaints().then(complaints => {
        renderComplaintList(complaints);
    }).catch(console.error);
}

// Event listeners
document.addEventListener('DOMContentLoaded', function() {
    // Login page
    const loginForm = document.getElementById('loginForm');
    if (loginForm) {
        loginForm.addEventListener('submit', handleLogin);
    }

    // Maintenance form
    const maintenanceForm = document.getElementById('maintenanceForm');
    if (maintenanceForm) {
        maintenanceForm.addEventListener('submit', handleMaintenanceSubmit);
    }

    // Complaint form
    const complaintForm = document.getElementById('complaintForm');
    if (complaintForm) {
        complaintForm.addEventListener('submit', handleComplaintSubmit);
    }

    // Logout buttons
    const logoutBtns = document.querySelectorAll('#logoutBtn');
    logoutBtns.forEach(btn => {
        btn.addEventListener('click', logout);
    });

    // Page-specific loading
    if (window.location.pathname.includes('dashboard.html')) {
        checkAuth();
        loadDashboard();
    } else if (window.location.pathname.includes('maintenance.html')) {
        checkAuth();
        loadMaintenanceRequests();
    } else if (window.location.pathname.includes('complaints.html')) {
        checkAuth();
        loadComplaints();
    }
});