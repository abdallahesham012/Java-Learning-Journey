<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<c:if test="${empty sessionScope.user}">
    <c:redirect url="/login" />
</c:if>

<c:set var="pageTitle" value="Add Product - ReviewHub" />
<jsp:include page="header.jsp" />

<div class="row justify-content-center">
    <div class="col-md-8 col-lg-7">
        <div class="card shadow">
            <div class="card-body p-4">
                <h2 class="text-center mb-4">
                    <i class="fas fa-plus-circle text-success"></i> Add New Product
                </h2>
                
                <c:if test="${not empty error}">
                    <div class="alert alert-danger alert-dismissible fade show">
                        <i class="fas fa-exclamation-circle me-2"></i>${error}
                        <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
                    </div>
                </c:if>
                
                <form action="${pageContext.request.contextPath}/add-product" method="post">
                    <div class="mb-3">
                        <label for="name" class="form-label">
                            <i class="fas fa-tag me-1"></i>Product Name *
                        </label>
                        <input type="text" class="form-control" id="name" 
                               name="name" required placeholder="Enter product name">
                    </div>
                    
                    <div class="mb-3">
                        <label for="description" class="form-label">
                            <i class="fas fa-align-left me-1"></i>Description *
                        </label>
                        <textarea class="form-control" id="description" 
                                  name="description" rows="4" required 
                                  placeholder="Describe the product..."></textarea>
                    </div>
                    
                    <div class="row">
                        <div class="col-md-6 mb-3">
                            <label for="price" class="form-label">
                                <i class="fas fa-dollar-sign me-1"></i>Price ($) *
                            </label>
                            <input type="number" step="0.01" class="form-control" 
                                   id="price" name="price" required 
                                   placeholder="0.00" min="0">
                        </div>
                        
                        <div class="col-md-6 mb-3">
                            <label for="categoryId" class="form-label">
                                <i class="fas fa-list me-1"></i>Category *
                            </label>
                            <select class="form-control" id="categoryId" name="categoryId" required>
                                <option value="">Select category</option>
                                <option value="1">📱 Electronics</option>
                                <option value="2">📚 Books</option>
                                <option value="3">👕 Fashion</option>
                                <option value="4">🏠 Home & Kitchen</option>
                                <option value="5">⚽ Sports</option>
                                <option value="6">💄 Beauty</option>
                            </select>
                        </div>
                    </div>
                    
                    <div class="d-grid gap-2 d-md-flex justify-content-md-end mt-4">
                        <a href="${pageContext.request.contextPath}/home" 
                           class="btn btn-secondary me-md-2">
                            <i class="fas fa-times me-1"></i>Cancel
                        </a>
                        <button type="submit" class="btn btn-success">
                            <i class="fas fa-check me-1"></i>Add Product
                        </button>
                    </div>
                </form>
            </div>
        </div>
    </div>
</div>

<jsp:include page="footer.jsp" />