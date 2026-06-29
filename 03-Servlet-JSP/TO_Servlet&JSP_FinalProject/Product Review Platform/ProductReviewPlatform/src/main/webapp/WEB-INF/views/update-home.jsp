<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<c:set var="pageTitle" value="Home" />
<jsp:include page="header.jsp" />

<h1 class="mb-4">Welcome to ReviewHub</h1>

<c:if test="${not empty sessionScope.user}">
    <div class="alert alert-info">
        Welcome back, <strong>${sessionScope.username}</strong>!
        <c:if test="${sessionScope.user.admin}">
            <span class="badge bg-warning ms-2">Admin</span>
        </c:if>
    </div>
    
    <div class="row mb-4">
        <div class="col-md-3">
            <div class="card text-center">
                <div class="card-body">
                    <h5>My Profile</h5>
                    <a href="${pageContext.request.contextPath}/profile" class="btn btn-outline-primary">View Profile</a>
                </div>
            </div>
        </div>
        
        <div class="col-md-3">
            <div class="card text-center">
                <div class="card-body">
                    <h5>Add Product</h5>
                    <a href="${pageContext.request.contextPath}/products" class="btn btn-outline-success">Add New</a>
                </div>
            </div>
        </div>
        
        <c:if test="${sessionScope.user.admin}">
            <div class="col-md-3">
                <div class="card text-center">
                    <div class="card-body">
                        <h5>Manage Products</h5>
                        <a href="${pageContext.request.contextPath}/admin/products" class="btn btn-outline-warning">Manage</a>
                    </div>
                </div>
            </div>
        </c:if>
    </div>
</c:if>

<h2 class="mb-4">Products</h2>

<c:if test="${empty products}">
    <div class="alert alert-info">No products available. 
        <c:if test="${not empty sessionScope.user}">
            <a href="${pageContext.request.contextPath}/products" class="alert-link">Add the first product!</a>
        </c:if>
    </div>
</c:if>

<div class="row">
    <c:forEach var="product" items="${products}">
        <div class="col-md-4 mb-4">
            <div class="card h-100">
                <div class="card-body">
                    <h5 class="card-title">${product.name}</h5>
                    <p class="card-text text-truncate">${product.description}</p>
                    <p class="text-primary fw-bold">$${product.price}</p>
                    
                    <div class="d-flex justify-content-between">
                        <a href="${pageContext.request.contextPath}/product?id=${product.id}" 
                           class="btn btn-sm btn-outline-primary">View Details & Reviews</a>
                        
                        <c:if test="${sessionScope.user.admin}">
                            <span class="badge bg-warning">Admin</span>
                        </c:if>
                    </div>
                </div>
                <div class="card-footer text-muted">
                    Added: ${product.createdAt}
                </div>
            </div>
        </div>
    </c:forEach>
</div>

<jsp:include page="footer.jsp" />