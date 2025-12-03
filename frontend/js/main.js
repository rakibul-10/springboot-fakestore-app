// Global Variables
let currentPage = 0;
const PAGE_SIZE = 12;
let currentCategory = '';
let currentSearch = '';
let allProducts = [];

// Initialize on page load
document.addEventListener('DOMContentLoaded', () => {
    updateUserInfo();
    loadCategories();
    loadProducts();
});

// Update user info display
function updateUserInfo() {
    const username = localStorage.getItem('username');
    const userInfoDiv = document.getElementById('user-info');
    
    if (username) {
        userInfoDiv.innerHTML = `👤 ${username}`;
    } else {
        userInfoDiv.innerHTML = '<a href="pages/login.html" class="nav-link">Login</a>';
    }
}

// Load categories
async function loadCategories() {
    try {
        const response = await ApiClient.getCategories();
        const categories = response.data || [];
        const categoriesList = document.getElementById('categories-list');
        categoriesList.innerHTML = '';

        // Add "All Products" option
        const allCategoriesBtn = document.createElement('div');
        allCategoriesBtn.className = 'category-item active';
        allCategoriesBtn.textContent = 'All Products';
        allCategoriesBtn.onclick = () => filterByCategory('');
        categoriesList.appendChild(allCategoriesBtn);

        // Add other categories
        categories.forEach(category => {
            const categoryBtn = document.createElement('div');
            categoryBtn.className = 'category-item';
            categoryBtn.textContent = category.charAt(0).toUpperCase() + category.slice(1);
            categoryBtn.onclick = () => filterByCategory(category);
            categoriesList.appendChild(categoryBtn);
        });
    } catch (error) {
        console.error('Error loading categories:', error);
        showAlert('Failed to load categories', 'error');
    }
}

// Filter by category
function filterByCategory(category) {
    currentCategory = category;
    currentPage = 0;
    currentSearch = '';
    document.getElementById('searchInput').value = '';
    
    // Update active button
    document.querySelectorAll('.category-item').forEach(btn => {
        btn.classList.remove('active');
    });
    event.target.classList.add('active');
    
    loadProducts();
}

// Search products
function searchProducts() {
    const searchValue = document.getElementById('searchInput').value.trim();
    currentSearch = searchValue;
    currentCategory = '';
    currentPage = 0;
    
    // Remove active category
    document.querySelectorAll('.category-item').forEach(btn => {
        btn.classList.remove('active');
    });
    document.querySelector('.category-item').classList.add('active');
    
    loadProducts();
}

// Reset filters
function resetFilters() {
    currentPage = 0;
    currentCategory = '';
    currentSearch = '';
    document.getElementById('searchInput').value = '';
    
    document.querySelectorAll('.category-item').forEach(btn => {
        btn.classList.remove('active');
    });
    document.querySelector('.category-item').classList.add('active');
    
    loadProducts();
}

// Load products
async function loadProducts() {
    const productsGrid = document.getElementById('products-grid');
    productsGrid.innerHTML = '<div class="loading">Loading products...</div>';

    try {
        let response;

        if (currentCategory) {
            // Load products by category
            response = await ApiClient.getProductsByCategory(currentCategory);
            const products = response.data || [];
            
            // Implement client-side pagination for category filter
            const totalPages = Math.ceil(products.length / PAGE_SIZE);
            const start = currentPage * PAGE_SIZE;
            const end = start + PAGE_SIZE;
            const pageProducts = products.slice(start, end);
            
            displayProducts(pageProducts);
            updatePagination(currentPage, totalPages, products.length);
        } else if (currentSearch) {
            // Load products with search
            response = await ApiClient.getAllProducts(currentPage, PAGE_SIZE, currentSearch);
            displayProducts(response.data.content);
            updatePagination(response.data.page, response.data.totalPages, response.data.totalElements);
        } else {
            // Load all products with pagination
            response = await ApiClient.getAllProducts(currentPage, PAGE_SIZE);
            displayProducts(response.data.content);
            updatePagination(response.data.page, response.data.totalPages, response.data.totalElements);
        }
    } catch (error) {
        console.error('Error loading products:', error);
        productsGrid.innerHTML = '<div class="empty-state"><h3>Failed to load products</h3><p>Please try again later</p></div>';
        showAlert('Failed to load products', 'error');
    }
}

// Display products in grid
function displayProducts(products) {
    const productsGrid = document.getElementById('products-grid');
    
    if (!products || products.length === 0) {
        productsGrid.innerHTML = '<div class="empty-state"><h3>No products found</h3><p>Try adjusting your search or filters</p></div>';
        return;
    }

    productsGrid.innerHTML = products.map(product => `
        <div class="product-card">
            <img src="${product.image || 'https://via.placeholder.com/250x200?text=No+Image'}" alt="${product.title}" class="product-image" onerror="this.src='https://via.placeholder.com/250x200?text=No+Image'">
            <div class="product-info">
                <span class="product-category">${product.category || 'Uncategorized'}</span>
                <h3 class="product-title">${product.title}</h3>
                ${product.rating ? `
                    <div class="product-rating">
                        <span class="stars">⭐ ${product.rating.rate}</span>
                        <span class="rating-count">(${product.rating.count} reviews)</span>
                    </div>
                ` : ''}
                <div class="product-price">$${product.price.toFixed(2)}</div>
                <div class="product-actions">
                    <a href="pages/product-detail.html?id=${product.id}" class="btn-primary">View Details</a>
                    <a href="pages/edit-product.html?id=${product.id}" class="btn-secondary">Edit</a>
                    <button onclick="deleteProduct(${product.id})" class="btn-danger">Delete</button>
                </div>
            </div>
        </div>
    `).join('');
}

// Update pagination controls
function updatePagination(page, totalPages, totalElements) {
    document.getElementById('page-info').textContent = `Page ${page + 1} of ${totalPages}`;
    document.getElementById('pagination-text').textContent = `Showing ${(page * PAGE_SIZE) + 1} to ${Math.min((page + 1) * PAGE_SIZE, totalElements)} of ${totalElements} products`;
    
    document.getElementById('prev-btn').disabled = page === 0;
    document.getElementById('next-btn').disabled = page >= totalPages - 1;
}

// Pagination functions
function nextPage() {
    currentPage++;
    loadProducts();
    window.scrollTo(0, 0);
}

function previousPage() {
    if (currentPage > 0) {
        currentPage--;
        loadProducts();
        window.scrollTo(0, 0);
    }
}

// Delete product
async function deleteProduct(id) {
    if (confirm('Are you sure you want to delete this product?')) {
        try {
            await ApiClient.deleteProduct(id);
            showAlert('Product deleted successfully', 'success');
            loadProducts();
        } catch (error) {
            console.error('Error deleting product:', error);
            showAlert('Failed to delete product', 'error');
        }
    }
}

// Logout function
function logout() {
    localStorage.removeItem('token');
    localStorage.removeItem('username');
    localStorage.removeItem('role');
    window.location.href = 'pages/login.html';
}

// Show alert message
function showAlert(message, type = 'success') {
    // Create alert element if it doesn't exist
    let alertDiv = document.getElementById('alert-container');
    if (!alertDiv) {
        alertDiv = document.createElement('div');
        alertDiv.id = 'alert-container';
        alertDiv.style.position = 'fixed';
        alertDiv.style.top = '20px';
        alertDiv.style.right = '20px';
        alertDiv.style.zIndex = '2000';
        document.body.appendChild(alertDiv);
    }

    const alert = document.createElement('div');
    alert.className = `alert alert-${type} show`;
    alert.style.minWidth = '300px';
    alert.textContent = message;
    alertDiv.appendChild(alert);

    setTimeout(() => {
        alert.remove();
    }, 3000);
}

// Enter key search
document.addEventListener('DOMContentLoaded', () => {
    const searchInput = document.getElementById('searchInput');
    if (searchInput) {
        searchInput.addEventListener('keypress', (e) => {
            if (e.key === 'Enter') {
                searchProducts();
            }
        });
    }
});
