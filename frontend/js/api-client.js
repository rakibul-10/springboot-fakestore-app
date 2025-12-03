// API Client Module
const ApiClient = {
    // Get Authorization Header
    getAuthHeader() {
        const token = localStorage.getItem('token');
        return token ? { 'Authorization': `Bearer ${token}` } : {};
    },

    // Generic fetch wrapper
    async request(url, options = {}) {
        const headers = {
            'Content-Type': 'application/json',
            ...this.getAuthHeader(),
            ...options.headers
        };

        try {
            const response = await fetch(url, {
                ...options,
                headers
            });

            if (!response.ok) {
                if (response.status === 401) {
                    localStorage.removeItem('token');
                    localStorage.removeItem('username');
                    localStorage.removeItem('role');
                    window.location.href = 'pages/login.html';
                }
                throw new Error(`HTTP Error: ${response.status}`);
            }

            const data = await response.json();
            return data;
        } catch (error) {
            console.error('API Error:', error);
            throw error;
        }
    },

    // GET request
    async get(endpoint) {
        return this.request(getApiUrl(endpoint), {
            method: 'GET'
        });
    },

    // POST request
    async post(endpoint, body) {
        return this.request(getApiUrl(endpoint), {
            method: 'POST',
            body: JSON.stringify(body)
        });
    },

    // PUT request
    async put(endpoint, body) {
        return this.request(getApiUrl(endpoint), {
            method: 'PUT',
            body: JSON.stringify(body)
        });
    },

    // DELETE request
    async delete(endpoint) {
        return this.request(getApiUrl(endpoint), {
            method: 'DELETE'
        });
    },

    // Product Methods
    async getAllProducts(page = 0, size = 10, search = '') {
        let endpoint = `/products?page=${page}&size=${size}`;
        if (search) {
            endpoint += `&search=${encodeURIComponent(search)}`;
        }
        return this.get(endpoint);
    },

    async getProductById(id) {
        return this.get(`/products/${id}`);
    },

    async getProductsByCategory(category) {
        return this.get(`/products/category/${category}`);
    },

    async getCategories() {
        return this.get('/products/categories/all');
    },

    async createProduct(productData) {
        return this.post('/products', productData);
    },

    async updateProduct(id, productData) {
        return this.put(`/products/${id}`, productData);
    },

    async deleteProduct(id) {
        return this.delete(`/products/${id}`);
    },

    // Auth Methods
    async login(username, password) {
        return this.post('/auth/login', { username, password });
    },

    async register(username, password, email, role = 'USER') {
        return this.post('/auth/register', { username, password, email, role });
    }
};
