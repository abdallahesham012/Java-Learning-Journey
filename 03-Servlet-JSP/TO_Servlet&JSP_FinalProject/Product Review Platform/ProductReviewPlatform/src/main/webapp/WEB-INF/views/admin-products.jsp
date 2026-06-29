<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<c:if test="${empty sessionScope.user || !sessionScope.user.admin}">
    <c:redirect url="/home" />
</c:if>

<c:set var="pageTitle" value="Admin Panel - ReviewHub" />
<jsp:include page="header.jsp" />

<div class="d-flex justify-content-between align-items-center mb-4">
    <h1>
        <i class="fas fa-cog text-warning me-2"></i>Admin Panel
    </h1>
    <span class="badge bg-danger fs-6">
        <i class="fas fa-user-shield me-1"></i>Administrator
    </span>
</div>

<!-- Stats -->
<div class="row mb-4">
    <div class="col-md-3">
        <div class="card bg-primary text-white">
            <div class="card-body">
                <div class="d-flex justify-content-between">
                    <div>
                        <h6 class="text-white-50">Total Products</h6>
                        <h3>${products.size()}</h3>
                    </div>
                    <i class="fas fa-box fa-2x opacity-50"></i>
                </div>
            </div>
        </div>
    </div>
    
    <div class="col-md-3">
        <div class="card bg-success text-white">
            <div class="card-body">
                <div class="d-flex justify-content-between">
                    <div>
                        <h6 class="text-white-50">Active Users</h6>
                        <h3>2</h3>
                    </div>
                    <i class="fas fa-users fa-2x opacity-50"></i>
                </div>
            </div>
        </div>
    </div>
    
    <div class="col-md-3">
        <div class="card bg-warning text-white">
            <div class="card-body">
                <div class="d-flex justify-content-between">
                    <div>
                        <h6 class="text-white-50">Categories</h6>
                        <h3>6</h3>
                    </div>
                    <i class="fas fa-tags fa-2x opacity-50"></i>
                </div>
            </div>
        </div>
    </div>
    
    <div class="col-md-3">
        <div class="card bg-info text-white">
            <div class="card-body">
                <div class="d-flex justify-content-between">
                    <div>
                        <h6 class="text-white-50">Reviews</h6>
                        <h3>0</h3>
                    </div>
                    <i class="fas fa-star fa-2x opacity-50"></i>
                </div>
            </div>
        </div>
    </div>
</div>

<!-- Products Management -->
<div class="card">
    <div class="card-body">
        <div class="d-flex justify-content-between align-items-center mb-4">
            <h4 class="card-title mb-0">
                <i class="fas fa-boxes me-2"></i>Manage Products
            </h4>
            <a href="${pageContext.request.contextPath}/add-product" class="btn btn-success">
                <i class="fas fa-plus me-1"></i>Add New Product
            </a>
        </div>
        
        <c:if test="${not empty success}">
            <div class="alert alert-success alert-dismissible fade show">
                <i class="fas fa-check-circle me-2"></i>${success}
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            </div>
        </c:if>
        
        <c:if test="${not empty error}">
            <div class="alert alert-danger alert-dismissible fade show">
                <i class="fas fa-exclamation-circle me-2"></i>${error}
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            </div>
        </c:if>
        
        <div class="table-responsive">
            <table class="table table-hover">
                <thead class="table-dark">
                    <tr>
                        <th>ID</th>
                        <th>Product Name</th>
                        <th>Price</th>
                        <th>Category</th>
                        <th>Added By</th>
                        <th>Created</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="product" items="${products}">
                        <tr>
                            <td>#${product.id}</td>
                            <td>
                                <a href="${pageContext.request.contextPath}/product-detail?id=${product.id}" 
                                   class="text-decoration-none">
                                    ${product.name}
                                </a>
                            </td>
                            <td>$${product.price}</td>
                            <td>
                                <span class="badge bg-secondary">
                                    <c:choose>
                                        <c:when test="${product.categoryId == 1}">Electronics</c:when>
                                        <c:when test="${product.categoryId == 2}">Books</c:when>
                                        <c:when test="${product.categoryId == 3}">Fashion</c:when>
                                        <c:otherwise>Other</c:otherwise>
                                    </c:choose>
                                </span>
                            </td>
                            <td>User #${product.userId}</td>
                            <td>${product.createdAt}</td>
                            <td>
                                <div class="btn-group btn-group-sm">
                                    <a href="${pageContext.request.contextPath}/product-detail?id=${product.id}" 
                                       class="btn btn-info">
                                        <i class="fas fa-eye"></i>
                                    </a>
                                    <form action="${pageContext.request.contextPath}/admin" method="post" 
                                          class="d-inline" onsubmit="return confirm('Delete product #${product.id}?')">
                                        <input type="hidden" name="action" value="delete">
                                        <input type="hidden" name="productId" value="${product.id}">
                                        <button type="submit" class="btn btn-danger">
                                            <i class="fas fa-trash"></i>
                                        </button>
                                    </form>
                                </div>
                            </td>
                        </tr>
                    </c:forEach>
                    
                    <c:if test="${empty products}">
                        <tr>
                            <td colspan="7" class="text-center py-4">
                                <i class="fas fa-box-open fa-2x text-muted mb-3"></i>
                                <h5>No products found</h5>
                                <p class="text-muted">Add your first product to get started</p>
                                <a href="${pageContext.request.contextPath}/add-product" class="btn btn-primary">
                                    <i class="fas fa-plus me-1"></i>Add Product
                                </a>
                            </td>
                        </tr>
                    </c:if>
                </tbody>
            </table>
        </div>
    </div>
</div>

<!-- Admin Quick Links -->
<div class="row mt-4">
    <div class="col-md-4">
        <div class="card">
            <div class="card-body text-center">
                <i class="fas fa-users-cog fa-3x text-primary mb-3"></i>
                <h5>User Management</h5>
                <p class="text-muted">Manage users and permissions</p>
                <button class="btn btn-outline-primary" disabled>Coming Soon</button>
            </div>
        </div>
    </div>
    
    <div class="col-md-4">
        <div class="card">
            <div class="card-body text-center">
                <i class="fas fa-chart-bar fa-3x text-success mb-3"></i>
                <h5>Analytics</h5>
                <p class="text-muted">View site statistics and reports</p>
                <button class="btn btn-outline-success" disabled>Coming Soon</button>
            </div>
        </div>
    </div>
    
    <div class="col-md-4">
        <div class="card">
            <div class="card-body text-center">
                <i class="fas fa-cogs fa-3x text-warning mb-3"></i>
                <h5>Settings</h5>
                <p class="text-muted">Configure system settings</p>
                <button class="btn btn-outline-warning" disabled>Coming Soon</button>
            </div>
        </div>
    </div>
</div>

<jsp:include page="footer.jsp" />