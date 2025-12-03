// API Configuration
const API_CONFIG = {
    BASE_URL: 'http://localhost:8080/api',
    PRODUCTS_ENDPOINT: '/products',
    CATEGORIES_ENDPOINT: '/products/categories/all',
    AUTH_ENDPOINT: '/auth',
    TIMEOUT: 10000
};

// Get API URL with optional endpoint
function getApiUrl(endpoint) {
    return `${API_CONFIG.BASE_URL}${endpoint}`;
}
