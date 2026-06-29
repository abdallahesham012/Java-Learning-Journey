<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<c:if test="${empty product}">
    <c:redirect url="/home" />
</c:if>

<c:set var="pageTitle" value="${product.name} - ReviewHub" />
<jsp:include page="header.jsp" />

<div class="row">
    <!-- Product Info -->
    <div class="col-md-8">
        <div class="card mb-4">
            <div class="card-body">
                <div class="d-flex justify-content-between align-items-start mb-3">
                    <div>
                        <h1 class="card-title mb-1">${product.name}</h1>
                        <div class="text-muted mb-3">
                            <i class="fas fa-user me-1"></i>Added by User #${product.userId} |
                            <i class="fas fa-calendar me-1 ms-3"></i>${product.createdAt}
                        </div>
                    </div>
                    
                    <span class="badge bg-primary fs-6">
                        <c:choose>
                            <c:when test="${product.categoryId == 1}">📱 Electronics</c:when>
                            <c:when test="${product.categoryId == 2}">📚 Books</c:when>
                            <c:when test="${product.categoryId == 3}">👕 Fashion</c:when>
                            <c:otherwise>🏷️ Other</c:otherwise>
                        </c:choose>
                    </span>
                </div>
                
                <div class="mb-4">
                    <h3 class="text-primary">
                        <i class="fas fa-dollar-sign"></i> $${product.price}
                    </h3>
                </div>
                
                <div class="mb-4">
                    <h4><i class="fas fa-align-left me-2"></i>Description</h4>
                    <p class="lead">${product.description}</p>
                </div>
                
                <div class="d-flex gap-2">
                    <a href="${pageContext.request.contextPath}/home" 
                       class="btn btn-outline-secondary">
                        <i class="fas fa-arrow-left me-1"></i>Back to Products
                    </a>
                    
                    <c:if test="${sessionScope.user.admin}">
                        <form action="${pageContext.request.contextPath}/admin" method="post" 
                              class="d-inline" onsubmit="return confirm('Delete this product?')">
                            <input type="hidden" name="action" value="delete">
                            <input type="hidden" name="productId" value="${product.id}">
                            <button type="submit" class="btn btn-danger">
                                <i class="fas fa-trash me-1"></i>Delete Product
                            </button>
                        </form>
                    </c:if>
                </div>
            </div>
        </div>
        
        <!-- Reviews Section -->
        <div class="card">
            <div class="card-body">
                <h3 class="card-title mb-4">
                    <i class="fas fa-star text-warning me-2"></i>Customer Reviews
                    <span class="badge bg-secondary">${reviews.size()}</span>
                </h3>
                
                <!-- Add Review Form -->
                <c:if test="${not empty sessionScope.user}">
                    <div class="card mb-4">
                        <div class="card-body">
                            <h5><i class="fas fa-pen me-2"></i>Write Your Review</h5>
                            <form action="${pageContext.request.contextPath}/product-detail" method="post">
                                <input type="hidden" name="productId" value="${product.id}">
                                
                                <div class="mb-3">
                                    <label class="form-label">Rating</label>
                                    <div class="star-rating fs-3">
                                        <c:forEach begin="1" end="5" var="star">
                                            <div class="form-check form-check-inline">
                                                <input class="form-check-input" type="radio" 
                                                       name="rating" id="star${star}" value="${star}" required>
                                                <label class="form-check-label" for="star${star}">
                                                    <c:forEach begin="1" end="${star}">★</c:forEach>
                                                    <c:forEach begin="${star+1}" end="5">☆</c:forEach>
                                                </label>
                                            </div>
                                        </c:forEach>
                                    </div>
                                </div>
                                
                                <div class="mb-3">
                                    <label for="comment" class="form-label">Your Review</label>
                                    <textarea class="form-control" id="comment" name="comment" 
                                              rows="3" required placeholder="Share your experience..."></textarea>
                                </div>
                                
                                <button type="submit" class="btn btn-primary">
                                    <i class="fas fa-paper-plane me-1"></i>Submit Review
                                </button>
                            </form>
                        </div>
                    </div>
                </c:if>
                
                <!-- Reviews List -->
                <c:choose>
                    <c:when test="${empty reviews}">
                        <div class="text-center py-4">
                            <i class="fas fa-comment-slash fa-3x text-muted mb-3"></i>
                            <h5>No reviews yet</h5>
                            <p class="text-muted">Be the first to review this product!</p>
                        </div>
                    </c:when>
                    
                    <c:otherwise>
                        <c:forEach var="review" items="${reviews}">
                            <div class="card mb-3">
                                <div class="card-body">
                                    <div class="d-flex justify-content-between mb-2">
                                        <div>
                                            <strong>${review.username}</strong>
                                            <small class="text-muted ms-2">
                                                <i class="fas fa-clock"></i> ${review.createdAt}
                                            </small>
                                        </div>
                                        <div class="star-rating text-warning">
                                            <c:forEach begin="1" end="${review.rating}">★</c:forEach>
                                            <c:forEach begin="${review.rating+1}" end="5">☆</c:forEach>
                                        </div>
                                    </div>
                                    <p class="mb-0">${review.comment}</p>
                                </div>
                            </div>
                        </c:forEach>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>
    </div>
    
    <!-- Sidebar -->
    <div class="col-md-4">
        <div class="card mb-4">
            <div class="card-body">
                <h5 class="card-title">
                    <i class="fas fa-info-circle me-2"></i>Product Info
                </h5>
                <ul class="list-unstyled">
                    <li class="mb-2">
                        <i class="fas fa-hashtag text-muted me-2"></i>
                        <strong>ID:</strong> #${product.id}
                    </li>
                    <li class="mb-2">
                        <i class="fas fa-layer-group text-muted me-2"></i>
                        <strong>Category:</strong> 
                        <c:choose>
                            <c:when test="${product.categoryId == 1}">Electronics</c:when>
                            <c:when test="${product.categoryId == 2}">Books</c:when>
                            <c:when test="${product.categoryId == 3}">Fashion</c:when>
                            <c:otherwise>Other</c:otherwise>
                        </c:choose>
                    </li>
                    <li class="mb-2">
                        <i class="fas fa-user text-muted me-2"></i>
                        <strong>Added by:</strong> User #${product.userId}
                    </li>
                    <li class="mb-2">
                        <i class="fas fa-calendar text-muted me-2"></i>
                        <strong>Added on:</strong> ${product.createdAt}
                    </li>
                    <li>
                        <i class="fas fa-star text-muted me-2"></i>
                        <strong>Reviews:</strong> ${reviews.size()} reviews
                    </li>
                </ul>
            </div>
        </div>
        
        <!-- Quick Actions -->
        <div class="card">
            <div class="card-body">
                <h5 class="card-title">
                    <i class="fas fa-bolt me-2"></i>Quick Actions
                </h5>
                <div class="d-grid gap-2">
                    <a href="${pageContext.request.contextPath}/add-product" 
                       class="btn btn-outline-success">
                        <i class="fas fa-plus me-1"></i>Add Another Product
                    </a>
                    <a href="${pageContext.request.contextPath}/home" 
                       class="btn btn-outline-primary">
                        <i class="fas fa-list me-1"></i>Browse All Products
                    </a>
                </div>
            </div>
        </div>
    </div>
</div>

<jsp:include page="footer.jsp" />