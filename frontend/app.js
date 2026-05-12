/* ════════════════════════════════════════════════════════════
   PROPERTY HUB — Application Logic
   Mock data + Search/Filters + CRUD + Auth + Scroll Animations
   ════════════════════════════════════════════════════════════ */

// ─── MOCK DATA (Simulates Property Service Database) ────────
const PROPERTIES = [
    {
        id: 1, title: "2BHK Apartment near Andheri Station",
        description: "Spacious 2BHK with sea-facing balcony. 24/7 security, gym, and swimming pool. 5 min walk to Andheri metro station.",
        price: 7500000, city: "Mumbai", propertyType: "APARTMENT", bedrooms: 2,
        imageUrl: "https://images.unsplash.com/photo-1545324418-cc1a3fa10c00?w=600",
        agentName: "Rahul Mehta", agentEmail: "rahul@realestate.com", status: "ACTIVE"
    },
    {
        id: 2, title: "Luxury 4BHK Penthouse in Bandra",
        description: "Premium penthouse with private terrace, Italian marble flooring, and panoramic city views. Includes 2 covered parking spots.",
        price: 35000000, city: "Mumbai", propertyType: "APARTMENT", bedrooms: 4,
        imageUrl: "https://images.unsplash.com/photo-1512917774080-9991f1c4c750?w=600",
        agentName: "Priya Singh", agentEmail: "priya@realestate.com", status: "ACTIVE"
    },
    {
        id: 3, title: "3BHK Row House in Powai",
        description: "Independent row house with private garden, modular kitchen, and clubhouse access. Gated community near IIT Bombay.",
        price: 18000000, city: "Mumbai", propertyType: "HOUSE", bedrooms: 3,
        imageUrl: "https://images.unsplash.com/photo-1564013799919-ab600027ffc6?w=600",
        agentName: "Rahul Mehta", agentEmail: "rahul@realestate.com", status: "ACTIVE"
    },
    {
        id: 4, title: "Modern 3BHK in Dwarka Sector 21",
        description: "Newly constructed flat with smart home features. Walking distance to Dwarka Sector 21 metro. Schools and hospitals nearby.",
        price: 9500000, city: "Delhi", propertyType: "APARTMENT", bedrooms: 3,
        imageUrl: "https://images.unsplash.com/photo-1493809842364-78817add7ffb?w=600",
        agentName: "Amir Khan", agentEmail: "amir@realestate.com", status: "ACTIVE"
    },
    {
        id: 5, title: "Heritage Kothi in Civil Lines",
        description: "Renovated heritage bungalow with modern amenities. 4000 sq ft plot with mature garden. Perfect for large families.",
        price: 45000000, city: "Delhi", propertyType: "HOUSE", bedrooms: 5,
        imageUrl: "https://images.unsplash.com/photo-1600596542815-ffad4c1539a9?w=600",
        agentName: "Amir Khan", agentEmail: "amir@realestate.com", status: "ACTIVE"
    },
    {
        id: 6, title: "3BHK Villa in Whitefield",
        description: "Premium villa near ITPB Tech Park. Private garden, wooden flooring, and home office space. Perfect for IT professionals.",
        price: 15000000, city: "Bangalore", propertyType: "VILLA", bedrooms: 3,
        imageUrl: "https://images.unsplash.com/photo-1600585154340-be6161a56a0c?w=600",
        agentName: "Sneha Reddy", agentEmail: "sneha@realestate.com", status: "ACTIVE"
    },
    {
        id: 7, title: "2BHK in Electronic City Phase 1",
        description: "Affordable apartment in tech hub. Fully furnished with AC in all rooms. Excellent connectivity via NICE road.",
        price: 5500000, city: "Bangalore", propertyType: "APARTMENT", bedrooms: 2,
        imageUrl: "https://images.unsplash.com/photo-1502672260266-1c1ef2d93688?w=600",
        agentName: "Sneha Reddy", agentEmail: "sneha@realestate.com", status: "ACTIVE"
    },
    {
        id: 8, title: "Luxury 4BHK Villa in Sarjapur Road",
        description: "Gated community villa with private pool, home theater, and smart automation. Grand living room with double-height ceiling.",
        price: 28000000, city: "Bangalore", propertyType: "VILLA", bedrooms: 4,
        imageUrl: "https://images.unsplash.com/photo-1613490493576-7fde63acd811?w=600",
        agentName: "Sneha Reddy", agentEmail: "sneha@realestate.com", status: "ACTIVE"
    },
    {
        id: 9, title: "1BHK Studio in Hinjewadi Phase 3",
        description: "Compact studio apartment ideal for bachelors. Walking distance to Rajiv Gandhi Infotech Park. Fully furnished.",
        price: 3200000, city: "Pune", propertyType: "APARTMENT", bedrooms: 1,
        imageUrl: "https://images.unsplash.com/photo-1522708323590-d24dbb6b0267?w=600",
        agentName: "Vikram Patil", agentEmail: "vikram@realestate.com", status: "ACTIVE"
    },
    {
        id: 10, title: "3BHK Duplex in Koregaon Park",
        description: "Elegant duplex with rooftop terrace and city views. Premium locality with restaurants, cafes, and nightlife nearby.",
        price: 22000000, city: "Pune", propertyType: "HOUSE", bedrooms: 3,
        imageUrl: "https://images.unsplash.com/photo-1600607687939-ce8a6c25118c?w=600",
        agentName: "Vikram Patil", agentEmail: "vikram@realestate.com", status: "ACTIVE"
    },
    {
        id: 11, title: "2BHK in HITEC City",
        description: "Modern apartment in the heart of IT corridor. Close to shopping malls, hospitals, and international schools.",
        price: 6800000, city: "Hyderabad", propertyType: "APARTMENT", bedrooms: 2,
        imageUrl: "https://images.unsplash.com/photo-1560448204-e02f11c3d0e2?w=600",
        agentName: "Lakshmi Devi", agentEmail: "lakshmi@realestate.com", status: "ACTIVE"
    },
    {
        id: 12, title: "Residential Plot in Shamirpet",
        description: "200 sq yard plot in upcoming residential area. HMDA approved layout. Good investment opportunity near ORR.",
        price: 4500000, city: "Hyderabad", propertyType: "PLOT", bedrooms: null,
        imageUrl: "https://images.unsplash.com/photo-1500382017468-9049fed747ef?w=600",
        agentName: "Lakshmi Devi", agentEmail: "lakshmi@realestate.com", status: "ACTIVE"
    }
];

const REVIEWS = [
    { id: 1, propertyId: 1, userName: "Arjun Patel", rating: 5, comment: "Great location near the metro and very responsive agent." },
    { id: 2, propertyId: 1, userName: "Neha Shah", rating: 4, comment: "Good amenities and clean society." },
    { id: 3, propertyId: 2, userName: "Karan Malhotra", rating: 5, comment: "Premium finish and excellent view from the terrace." },
    { id: 4, propertyId: 3, userName: "Meera Iyer", rating: 4, comment: "Quiet community and good space for families." },
    { id: 5, propertyId: 4, userName: "Rohit Verma", rating: 4, comment: "Smart home features are useful and connectivity is strong." },
    { id: 6, propertyId: 5, userName: "Ananya Rao", rating: 5, comment: "Beautiful heritage property with a large garden." },
    { id: 7, propertyId: 6, userName: "Vivek Nair", rating: 5, comment: "Perfect for working professionals in Whitefield." },
    { id: 8, propertyId: 7, userName: "Divya Menon", rating: 3, comment: "Compact but convenient for the price." },
    { id: 9, propertyId: 8, userName: "Sahil Gupta", rating: 5, comment: "The private pool and automation are impressive." },
    { id: 10, propertyId: 10, userName: "Isha Kulkarni", rating: 4, comment: "Excellent locality and rooftop space." },
    { id: 11, propertyId: 11, userName: "Nikhil Reddy", rating: 4, comment: "Good apartment in the IT corridor." },
    { id: 12, propertyId: 12, userName: "Amit Joshi", rating: 3, comment: "Interesting investment option near ORR." }
];

// ─── APPLICATION STATE ─────────────────────────────────────
let properties = [...PROPERTIES];
let filteredProperties = [...PROPERTIES];
let reviews = [...REVIEWS];
let currentUser = null;  // null = not logged in
let nextId = 13;
let nextReviewId = 13;

// ─── INITIALIZATION ────────────────────────────────────────
document.addEventListener('DOMContentLoaded', () => {
    renderProperties(filteredProperties);
    updatePriceLabel();
    initScrollAnimations();
    initNavbarScroll();
});

// ════════════════════════════════════════════════════════════
//  SCROLL ANIMATIONS (Intersection Observer API)
// ════════════════════════════════════════════════════════════
// Elements with [data-animate] attribute will animate when
// they scroll into view. This is much better than scroll
// event listeners — it's performant and battery friendly.
function initScrollAnimations() {
    // Add data-animate to all animatable elements
    const animatableSelectors = [
        '.section-header',
        '.filter-bar',
        '.property-card',
        '.arch-box',
        '.principle-card',
        '.flow-step',
        '.tech-card',
        '.comparison-section',
        '.api-indicator',
        '.arch-arrow',
        '.flow-tabs',
        '.hero-stats .stat',
    ];

    // Mark all elements for animation
    animatableSelectors.forEach(selector => {
        document.querySelectorAll(selector).forEach((el, index) => {
            el.classList.add('scroll-animate');
            el.style.transitionDelay = `${index * 0.06}s`;
        });
    });

    // Create Intersection Observer
    const observerOptions = {
        root: null,           // viewport
        rootMargin: '0px 0px -60px 0px',  // trigger slightly before full visibility
        threshold: 0.1        // trigger when 10% visible
    };

    const observer = new IntersectionObserver((entries) => {
        entries.forEach(entry => {
            if (entry.isIntersecting) {
                entry.target.classList.add('scroll-visible');
                // Optional: unobserve after animation (for performance)
                // observer.unobserve(entry.target);
            } else {
                // Remove class to re-animate on scroll back
                entry.target.classList.remove('scroll-visible');
            }
        });
    }, observerOptions);

    // Observe all marked elements
    document.querySelectorAll('.scroll-animate').forEach(el => observer.observe(el));

    // Also observe dynamically-created elements (property cards)
    window._scrollObserver = observer;
}

// Re-observe newly added property cards after render
function observeNewCards() {
    if (!window._scrollObserver) return;
    document.querySelectorAll('.property-card.scroll-animate:not(.scroll-visible)').forEach(el => {
        window._scrollObserver.observe(el);
    });
}

// ─── NAVBAR SCROLL EFFECT ───────────────────────────────────
function initNavbarScroll() {
    const navbar = document.getElementById('navbar');
    let lastScroll = 0;

    window.addEventListener('scroll', () => {
        const currentScroll = window.scrollY;
        if (currentScroll > 100) {
            navbar.style.background = 'rgba(10, 15, 28, 0.95)';
            navbar.style.boxShadow = '0 4px 20px rgba(0,0,0,0.3)';
        } else {
            navbar.style.background = 'rgba(10, 15, 28, 0.85)';
            navbar.style.boxShadow = 'none';
        }
        lastScroll = currentScroll;
    }, { passive: true });
}

// Smooth scroll parallax for hero shapes
window.addEventListener('scroll', () => {
    const scrollY = window.scrollY;
    const shapes = document.querySelectorAll('.shape');
    shapes.forEach((shape, i) => {
        const speed = 0.15 + (i * 0.1);
        shape.style.transform = `translate(0, ${scrollY * speed}px)`;
    });
}, { passive: true });

// ════════════════════════════════════════════════════════════
//  PROPERTY RENDERING
// ════════════════════════════════════════════════════════════
function renderProperties(props) {
    const grid = document.getElementById('propertyGrid');
    const empty = document.getElementById('emptyState');
    const results = document.getElementById('apiResults');

    if (props.length === 0) {
        grid.innerHTML = '';
        empty.style.display = 'block';
        results.textContent = '0 results';
        return;
    }

    empty.style.display = 'none';
    results.textContent = `${props.length} result${props.length !== 1 ? 's' : ''} • ~300ms`;

    grid.innerHTML = props.map((p, i) => `
        <div class="property-card scroll-animate" style="animation-delay: ${i * 0.08}s" onclick="viewProperty(${p.id})">
            <div class="card-image">
                <img src="${p.imageUrl}" alt="${p.title}" loading="lazy" onerror="this.src='https://images.unsplash.com/photo-1560518883-ce09059eeffa?w=600'">
                <span class="card-badge">${p.propertyType}</span>
                <span class="card-price">${formatPrice(p.price)}</span>
            </div>
            <div class="card-body">
                ${renderRatingSummary(p.id, 'card')}
                <h3 class="card-title">${p.title}</h3>
                <div class="card-location">📍 ${p.city}</div>
                <div class="card-features">
                    ${p.bedrooms ? `<span class="card-feature">🛏️ ${p.bedrooms} BHK</span>` : ''}
                    <span class="card-feature">👤 ${p.agentName}</span>
                    <span class="card-feature">✅ ${p.status}</span>
                </div>
                <div class="card-actions">
                    <button class="card-action-btn" onclick="event.stopPropagation(); viewProperty(${p.id})">View Reviews</button>
                </div>
                ${currentUser && currentUser.role === 'AGENT' ? `
                <div class="card-actions">
                    <button class="card-action-btn" onclick="event.stopPropagation(); viewProperty(${p.id})">👁️ View</button>
                    <button class="card-action-btn delete" onclick="event.stopPropagation(); deleteProperty(${p.id})">🗑️ Delete</button>
                </div>
                ` : ''}
            </div>
        </div>
    `).join('');

    // Observe new cards for scroll animations
    observeNewCards();
}

// ════════════════════════════════════════════════════════════
//  SEARCH & FILTER ENGINE
// ════════════════════════════════════════════════════════════
function applyFilters() {
    const city = document.getElementById('filterCity').value;
    const type = document.getElementById('filterType').value;
    const maxPrice = parseInt(document.getElementById('filterPrice').value);
    const bedrooms = document.getElementById('filterBedrooms').value;

    // Build API path for display
    let apiPath = '/api/properties/search?';
    const params = [];
    if (city) params.push(`city=${city}`);
    if (type) params.push(`type=${type}`);
    if (maxPrice < 50000000) params.push(`maxPrice=${maxPrice}`);
    if (bedrooms) params.push(`bedrooms=${bedrooms}`);

    document.getElementById('apiPath').textContent =
        params.length > 0 ? `/api/properties/search?${params.join('&')}` : '/api/properties';

    // Apply filters
    filteredProperties = properties.filter(p => {
        if (p.status !== 'ACTIVE') return false;
        if (city && p.city !== city) return false;
        if (type && p.propertyType !== type) return false;
        if (maxPrice < 50000000 && p.price > maxPrice) return false;
        if (bedrooms && p.bedrooms !== parseInt(bedrooms)) return false;
        return true;
    });

    renderProperties(filteredProperties);
}

function handleHeroSearch(value) {
    const city = value.trim();
    if (city) {
        document.getElementById('filterCity').value = '';
        filteredProperties = properties.filter(p =>
            p.status === 'ACTIVE' &&
            (p.city.toLowerCase().includes(city.toLowerCase()) ||
             p.title.toLowerCase().includes(city.toLowerCase()))
        );
        document.getElementById('apiPath').textContent = `/api/properties/search?city=${city}`;
    } else {
        filteredProperties = properties.filter(p => p.status === 'ACTIVE');
        document.getElementById('apiPath').textContent = '/api/properties';
    }
    renderProperties(filteredProperties);
}

function resetFilters() {
    document.getElementById('filterCity').value = '';
    document.getElementById('filterType').value = '';
    document.getElementById('filterPrice').value = 50000000;
    document.getElementById('filterBedrooms').value = '';
    document.getElementById('heroSearch').value = '';
    updatePriceLabel();
    filteredProperties = properties.filter(p => p.status === 'ACTIVE');
    document.getElementById('apiPath').textContent = '/api/properties';
    renderProperties(filteredProperties);
    showToast('info', 'Filters Reset', 'Showing all properties');
}

function updatePriceLabel() {
    const val = parseInt(document.getElementById('filterPrice').value);
    const label = document.getElementById('priceLabel');
    if (val >= 10000000) {
        label.textContent = `₹${(val / 10000000).toFixed(1)} Cr`;
    } else {
        label.textContent = `₹${(val / 100000).toFixed(0)} L`;
    }
}

function scrollToProperties() {
    const heroSearch = document.getElementById('heroSearch').value;
    if (heroSearch) handleHeroSearch(heroSearch);
    document.getElementById('properties').scrollIntoView({ behavior: 'smooth' });
}

// ════════════════════════════════════════════════════════════
//  PROPERTY CRUD
// ════════════════════════════════════════════════════════════
function viewProperty(id) {
    const property = properties.find(p => p.id === id);
    if (!property) return;

    const propertyReviews = getPropertyReviews(property.id);
    const rating = getRatingStats(property.id);
    const content = document.getElementById('detailContent');
    content.innerHTML = `
        <img src="${property.imageUrl}" alt="${property.title}" class="detail-image"
             onerror="this.src='https://images.unsplash.com/photo-1560518883-ce09059eeffa?w=600'">
        <div class="detail-header">
            <h2 class="detail-title">${property.title}</h2>
            ${renderRatingSummary(property.id, 'detail')}
            <div class="detail-meta">
                <span class="detail-tag">📍 ${property.city}</span>
                <span class="detail-tag">🏠 ${property.propertyType}</span>
                ${property.bedrooms ? `<span class="detail-tag">🛏️ ${property.bedrooms} BHK</span>` : ''}
                <span class="detail-tag">✅ ${property.status}</span>
            </div>
            <div class="detail-price">${formatPrice(property.price)}</div>
            <p class="detail-desc">${property.description}</p>
            <div class="detail-agent">
                <h4>Listed by</h4>
                <p>👤 ${property.agentName} • ✉️ ${property.agentEmail}</p>
            </div>
        </div>
    `;
    content.querySelector('.detail-header').insertAdjacentHTML('beforeend', renderReviewPanel(property, propertyReviews, rating));
    openModal('detailModal');
    setTimeout(() => {
        const reviewPanel = content.querySelector('.review-panel');
        if (reviewPanel) {
            reviewPanel.scrollIntoView({ behavior: 'smooth', block: 'nearest' });
        }
    }, 150);

    // Simulate API call toast
    showToast('info', 'GET /api/properties/' + id, 'Property Service (8081) → 200 OK');
}

function handleAddReview(event, propertyId) {
    event.preventDefault();

    const nameInput = document.getElementById(`reviewName-${propertyId}`);
    const ratingInput = document.getElementById(`reviewRating-${propertyId}`);
    const commentInput = document.getElementById(`reviewComment-${propertyId}`);

    reviews.unshift({
        id: nextReviewId++,
        propertyId,
        userName: nameInput.value,
        rating: parseInt(ratingInput.value),
        comment: commentInput.value
    });

    viewProperty(propertyId);
    renderProperties(filteredProperties);
    showToast('success', 'Review Added', 'POST /api/reviews -> 201 Created');
}

function deleteProperty(id) {
    const property = properties.find(p => p.id === id);
    if (!property) return;

    if (!confirm(`Delete "${property.title}"?`)) return;

    property.status = 'DELETED';
    applyFilters();

    // Simulate Kafka event
    showToast('kafka', '📡 Kafka Event', `property.deleted → "${property.title}"`);
    showToast('success', 'Property Deleted', 'DELETE /api/properties/' + id + ' → 200 OK');
}

function handleAddProperty(e) {
    e.preventDefault();

    const newProperty = {
        id: nextId++,
        title: document.getElementById('propTitle').value,
        description: document.getElementById('propDesc').value || 'No description provided.',
        price: parseInt(document.getElementById('propPrice').value),
        city: document.getElementById('propCity').value,
        propertyType: document.getElementById('propType').value,
        bedrooms: parseInt(document.getElementById('propBedrooms').value) || null,
        imageUrl: getRandomImage(),
        agentName: currentUser ? currentUser.name : 'Guest Agent',
        agentEmail: currentUser ? currentUser.email : 'agent@guest.com',
        status: 'ACTIVE'
    };

    properties.unshift(newProperty);
    applyFilters();
    closeModal('addPropertyModal');

    // Update counter
    document.getElementById('totalProperties').textContent = properties.filter(p => p.status === 'ACTIVE').length;

    // Reset form
    e.target.reset();

    // Simulate Kafka events
    showToast('success', 'Property Created', `POST /api/properties → 201 Created`);
    setTimeout(() => {
        showToast('kafka', '📡 Kafka Event Published', `property.added → "${newProperty.title}"`);
    }, 800);
    setTimeout(() => {
        showToast('info', '📧 Notification Service', `Email sent to ${newProperty.agentEmail}: "Your property is now live!"`);
    }, 1600);
}

// ════════════════════════════════════════════════════════════
//  AUTHENTICATION (Simulated JWT)
// ════════════════════════════════════════════════════════════
function handleLogin(e) {
    e.preventDefault();

    const email = document.getElementById('loginEmail').value;
    const password = document.getElementById('loginPassword').value;

    // Simulated auth check
    const users = {
        'rahul@realestate.com': { password: 'agent123', name: 'Rahul Mehta', role: 'AGENT' },
        'priya@realestate.com': { password: 'agent123', name: 'Priya Singh', role: 'AGENT' },
        'arjun@gmail.com': { password: 'user123', name: 'Arjun Patel', role: 'USER' }
    };

    const user = users[email];
    if (!user || user.password !== password) {
        showToast('kafka', 'Login Failed', 'Invalid email or password');
        return;
    }

    // Simulate JWT token generation
    const fakeJwt = 'eyJhbGciOiJIUzI1NiJ9.' +
        btoa(JSON.stringify({ email, name: user.name, role: user.role })) +
        '.signature';

    currentUser = { email, name: user.name, role: user.role, token: fakeJwt };

    // Update UI
    const loginBtn = document.getElementById('loginBtn');
    loginBtn.textContent = `👤 ${user.name}`;
    loginBtn.onclick = handleLogout;

    if (user.role === 'AGENT') {
        document.getElementById('addPropertyBtn').style.display = 'inline-flex';
    }

    closeModal('loginModal');
    renderProperties(filteredProperties);

    // Toast notifications
    showToast('success', 'Login Successful', `POST /api/auth/login → JWT token generated`);
    setTimeout(() => {
        showToast('info', '🔑 JWT Token', `Role: ${user.role} | Expires: 24h`);
    }, 600);
}

function handleLogout() {
    currentUser = null;
    const loginBtn = document.getElementById('loginBtn');
    loginBtn.textContent = '🔑 Agent Login';
    loginBtn.onclick = () => openModal('loginModal');
    document.getElementById('addPropertyBtn').style.display = 'none';
    renderProperties(filteredProperties);
    showToast('info', 'Logged Out', 'JWT token cleared');
}

// ════════════════════════════════════════════════════════════
//  REQUEST FLOW VISUALIZER
// ════════════════════════════════════════════════════════════
function switchFlow(type) {
    document.querySelectorAll('.flow-tab').forEach(t => t.classList.remove('active'));
    event.target.classList.add('active');

    document.getElementById('searchFlow').style.display = type === 'search' ? 'block' : 'none';
    document.getElementById('addFlow').style.display = type === 'add' ? 'block' : 'none';
}

function activateStep(el) {
    const container = el.closest('.flow-container');
    container.querySelectorAll('.flow-step').forEach(s => s.classList.remove('active'));
    el.classList.add('active');
}

// ════════════════════════════════════════════════════════════
//  MODALS
// ════════════════════════════════════════════════════════════
function openModal(id) {
    document.getElementById(id).classList.add('open');
    document.body.style.overflow = 'hidden';
}

function closeModal(id) {
    document.getElementById(id).classList.remove('open');
    document.body.style.overflow = '';
}

function closeModalOutside(event, id) {
    if (event.target === event.currentTarget) closeModal(id);
}

// ════════════════════════════════════════════════════════════
//  MOBILE MENU
// ════════════════════════════════════════════════════════════
function toggleMobileMenu() {
    document.getElementById('mobileMenu').classList.toggle('open');
}

// ════════════════════════════════════════════════════════════
//  TOAST NOTIFICATIONS
// ════════════════════════════════════════════════════════════
function showToast(type, title, message) {
    const container = document.getElementById('toastContainer');
    const icons = { success: '✅', info: 'ℹ️', kafka: '📡' };

    const toast = document.createElement('div');
    toast.className = `toast toast-${type}`;
    toast.innerHTML = `
        <span class="toast-icon">${icons[type] || 'ℹ️'}</span>
        <div class="toast-body">
            <div class="toast-title">${title}</div>
            <div class="toast-message">${message}</div>
        </div>
    `;

    container.appendChild(toast);

    // Remove after animation
    setTimeout(() => toast.remove(), 4500);
}

// ════════════════════════════════════════════════════════════
//  UTILITIES
// ════════════════════════════════════════════════════════════
function getPropertyReviews(propertyId) {
    return reviews.filter(review => review.propertyId === propertyId);
}

function getRatingStats(propertyId) {
    const propertyReviews = getPropertyReviews(propertyId);
    if (propertyReviews.length === 0) {
        return { average: 0, count: 0 };
    }

    const total = propertyReviews.reduce((sum, review) => sum + review.rating, 0);
    return {
        average: total / propertyReviews.length,
        count: propertyReviews.length
    };
}

function renderStars(value) {
    const rounded = Math.round(value);
    return Array.from({ length: 5 }, (_, index) => index < rounded ? '★' : '☆').join('');
}

function renderRatingSummary(propertyId, variant = 'card') {
    const rating = getRatingStats(propertyId);
    const label = rating.count === 0 ? 'No reviews yet' : `${rating.average.toFixed(1)} (${rating.count})`;
    return `
        <div class="rating-summary rating-summary-${variant}">
            <span class="rating-stars">${renderStars(rating.average)}</span>
            <span class="rating-label">${label}</span>
        </div>
    `;
}

function renderReviewPanel(property, propertyReviews, rating) {
    return `
        <div class="review-panel">
            <div class="review-panel-header">
                <h4>Ratings & Reviews</h4>
                <span>GET /api/reviews/rating/${property.id}</span>
            </div>
            <div class="rating-breakdown">
                <div class="rating-score">${rating.average.toFixed(1)}</div>
                <div>
                    <div class="rating-stars">${renderStars(rating.average)}</div>
                    <div class="rating-count">${rating.count} review${rating.count !== 1 ? 's' : ''}</div>
                </div>
            </div>
            <div class="review-list">
                ${propertyReviews.length ? propertyReviews.map(review => `
                    <div class="review-item">
                        <div class="review-topline">
                            <strong>${review.userName}</strong>
                            <span>${renderStars(review.rating)}</span>
                        </div>
                        <p>${review.comment}</p>
                    </div>
                `).join('') : '<p class="review-empty">No reviews yet. Be the first to rate this property.</p>'}
            </div>
            <form class="review-form" onsubmit="handleAddReview(event, ${property.id})">
                <div class="form-row">
                    <div class="form-group">
                        <label>Your Name</label>
                        <input type="text" id="reviewName-${property.id}" value="${currentUser ? currentUser.name : ''}" placeholder="Your name" required>
                    </div>
                    <div class="form-group">
                        <label>Rating</label>
                        <select id="reviewRating-${property.id}" required>
                            <option value="5">5 - Excellent</option>
                            <option value="4">4 - Good</option>
                            <option value="3">3 - Average</option>
                            <option value="2">2 - Poor</option>
                            <option value="1">1 - Bad</option>
                        </select>
                    </div>
                </div>
                <div class="form-group">
                    <label>Review</label>
                    <textarea id="reviewComment-${property.id}" rows="3" placeholder="Share your experience..." required></textarea>
                </div>
                <button type="submit" class="form-submit">Submit Review</button>
            </form>
        </div>
    `;
}

function formatPrice(price) {
    if (price >= 10000000) return `₹${(price / 10000000).toFixed(1)} Cr`;
    if (price >= 100000) return `₹${(price / 100000).toFixed(0)} L`;
    return `₹${price.toLocaleString('en-IN')}`;
}

function getRandomImage() {
    const images = [
        'https://images.unsplash.com/photo-1560518883-ce09059eeffa?w=600',
        'https://images.unsplash.com/photo-1554995207-c18c203602cb?w=600',
        'https://images.unsplash.com/photo-1583608205776-bfd35f0d9f83?w=600',
        'https://images.unsplash.com/photo-1568605114967-8130f3a36994?w=600',
    ];
    return images[Math.floor(Math.random() * images.length)];
}
