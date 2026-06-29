<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<c:set var="pageTitle" value="Home - ReviewHub" />
<jsp:include page="header.jsp" />

<!-- Welcome Message -->
<c:if test="${not empty sessionScope.user}">
    <div class="alert alert-info">
        <i class="fas fa-user-circle me-2"></i>
        Welcome back, <strong>${sessionScope.username}</strong>!
        <c:if test="${sessionScope.user.admin}">
            <span class="badge bg-danger ms-2">Administrator</span>
        </c:if>
    </div>
</c:if>

<!-- Quick Actions -->
<c:if test="${not empty sessionScope.user}">
    <div class="row mb-4">
        <div class="col-md-4">
            <div class="card text-center h-100">
                <div class="card-body">
                    <i class="fas fa-plus-circle fa-3x text-primary mb-3"></i>
                    <h5>Add Product</h5>
                    <p>Share a new product with the community</p>
                    <a href="${pageContext.request.contextPath}/add-product" class="btn btn-primary">
                        <i class="fas fa-plus me-1"></i> Add New
                    </a>
                </div>
            </div>
        </div>
        
        <div class="col-md-4">
            <div class="card text-center h-100">
                <div class="card-body">
                    <i class="fas fa-user-circle fa-3x text-success mb-3"></i>
                    <h5>My Profile</h5>
                    <p>View and manage your account</p>
                    <a href="${pageContext.request.contextPath}/profile" class="btn btn-success">
                        <i class="fas fa-user me-1"></i> View Profile
                    </a>
                </div>
            </div>
        </div>
        
        <c:if test="${sessionScope.user.admin}">
            <div class="col-md-4">
                <div class="card text-center h-100">
                    <div class="card-body">
                        <i class="fas fa-cog fa-3x text-warning mb-3"></i>
                        <h5>Admin Panel</h5>
                        <p>Manage products and users</p>
                        <a href="${pageContext.request.contextPath}/admin" class="btn btn-warning">
                            <i class="fas fa-cog me-1"></i> Admin Panel
                        </a>
                    </div>
                </div>
            </div>
        </c:if>
    </div>
</c:if>

<!-- Products Section -->
<h2 class="mb-4">Latest Products</h2>

<c:if test="${empty products}">
    <div class="alert alert-warning">
        <i class="fas fa-exclamation-circle me-2"></i>
        No products available yet.
        <c:if test="${not empty sessionScope.user}">
            <a href="${pageContext.request.contextPath}/add-product" class="alert-link">Be the first to add one!</a>
        </c:if>
    </div>
</c:if>

<div class="row">
    <c:forEach var="product" items="${products}">
        <div class="col-md-4 mb-4">
            <div class="card h-100">
                <div class="card-body">
                    <h5 class="card-title">${product.name}</h5>
                    <p class="card-text text-muted">
                        ${product.description.length() > 100 ? 
                          product.description.substring(0, 100) + '...' : 
                          product.description}
                    </p>
                    
                    <div class="d-flex justify-content-between align-items-center mb-3">
                        <span class="h4 text-primary">$${product.price}</span>
                        <span class="badge bg-secondary">
                            <c:choose>
                                <c:when test="${product.categoryId == 1}">Electronics</c:when>
                                <c:when test="${product.categoryId == 2}">Books</c:when>
                                <c:when test="${product.categoryId == 3}">Fashion</c:when>
                                <c:otherwise>Other</c:otherwise>
                            </c:choose>
                        </span>
                    </div>
                    
                    <div class="d-grid">
                        <a href="${pageContext.request.contextPath}/product-detail?id=${product.id}" 
                           class="btn btn-outline-primary">
                            <i class="fas fa-eye me-1"></i> View Details & Reviews
                        </a>
                    </div>
                </div>
                <div class="card-footer text-muted">
                    <small>
                        <i class="fas fa-calendar me-1"></i>
                        Added: ${product.createdAt}
                    </small>
                </div>
            </div>
        </div>
    </c:forEach>
</div>

<jsp:include page="footer.jsp" />