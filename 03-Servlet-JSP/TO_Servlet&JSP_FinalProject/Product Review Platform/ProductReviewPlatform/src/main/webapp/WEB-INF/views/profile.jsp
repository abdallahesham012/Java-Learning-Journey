<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<c:if test="${empty sessionScope.user}">
    <c:redirect url="/login" />
</c:if>

<c:set var="pageTitle" value="My Profile - ReviewHub" />
<jsp:include page="header.jsp" />

<div class="row">
    <div class="col-md-4">
        <!-- Profile Card -->
        <div class="card mb-4">
            <div class="card-body text-center">
                <div class="mb-3">
                    <i class="fas fa-user-circle fa-5x text-primary"></i>
                </div>
                <h3>${sessionScope.username}</h3>
                <p class="text-muted">${sessionScope.user.email}</p>
                
                <div class="mb-3">
                    <span class="badge ${sessionScope.user.admin ? 'bg-danger' : 'bg-secondary'} fs-6">
                        <i class="fas fa-user-shield me-1"></i>
                        ${sessionScope.user.admin ? 'Administrator' : 'Member'}
                    </span>
                </div>
                
                <div class="list-group list-group-flush">
                    <a href="${pageContext.request.contextPath}/home" 
                       class="list-group-item list-group-item-action">
                        <i class="fas fa-home me-2"></i>Home
                    </a>
                    <a href="${pageContext.request.contextPath}/add-product" 
                       class="list-group-item list-group-item-action">
                        <i class="fas fa-plus-circle me-2"></i>Add Product
                    </a>
                    <c:if test="${sessionScope.user.admin}">
                        <a href="${pageContext.request.contextPath}/admin" 
                           class="list-group-item list-group-item-action">
                            <i class="fas fa-cog me-2"></i>Admin Panel
                        </a>
                    </c:if>
                    <a href="${pageContext.request.contextPath}/logout" 
                       class="list-group-item list-group-item-action text-danger">
                        <i class="fas fa-sign-out-alt me-2"></i>Logout
                    </a>
                </div>
            </div>
        </div>
    </div>
    
    <div class="col-md-8">
        <!-- Account Information -->
        <div class="card mb-4">
            <div class="card-body">
                <h4 class="card-title">
                    <i class="fas fa-user-cog me-2"></i>Account Information
                </h4>
                
                <div class="table-responsive">
                    <table class="table">
                        <tbody>
                            <tr>
                                <th><i class="fas fa-user me-2"></i>Username</th>
                                <td>${sessionScope.username}</td>
                            </tr>
                            <tr>
                                <th><i class="fas fa-envelope me-2"></i>Email</th>
                                <td>${sessionScope.user.email}</td>
                            </tr>
                            <tr>
                                <th><i class="fas fa-user-tag me-2"></i>Account Type</th>
                                <td>
                                    <span class="badge ${sessionScope.user.admin ? 'bg-danger' : 'bg-success'}">
                                        ${sessionScope.user.admin ? 'Administrator' : 'Standard User'}
                                    </span>
                                </td>
                            </tr>
                            <tr>
                                <th><i class="fas fa-calendar me-2"></i>Member Since</th>
                                <td>Today</td>
                            </tr>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
        
        <!-- Activity Summary -->
        <div class="card">
            <div class="card-body">
                <h4 class="card-title">
                    <i class="fas fa-chart-line me-2"></i>My Activity
                </h4>
                
                <div class="row text-center">
                    <div class="col-md-4 mb-3">
                        <div class="card bg-light">
                            <div class="card-body">
                                <i class="fas fa-box fa-2x text-primary mb-2"></i>
                                <h3>0</h3>
                                <p class="text-muted mb-0">Products Added</p>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-4 mb-3">
                        <div class="card bg-light">
                            <div class="card-body">
                                <i class="fas fa-star fa-2x text-warning mb-2"></i>
                                <h3>0</h3>
                                <p class="text-muted mb-0">Reviews Written</p>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-md-4 mb-3">
                        <div class="card bg-light">
                            <div class="card-body">
                                <i class="fas fa-eye fa-2x text-success mb-2"></i>
                                <h3>0</h3>
                                <p class="text-muted mb-0">Profile Views</p>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
</div>

<jsp:include page="footer.jsp" />