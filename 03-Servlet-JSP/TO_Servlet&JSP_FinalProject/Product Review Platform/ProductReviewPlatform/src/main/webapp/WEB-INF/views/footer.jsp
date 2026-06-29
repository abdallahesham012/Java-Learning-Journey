    </main>
    
    <!-- Footer -->
    <footer class="footer">
        <div class="container text-center">
            <p class="mb-0">
                &copy; 2026 Review Platform. All rights reserved.
                <br>
                <small class="text-muted">
                    <a href="${pageContext.request.contextPath}/home" class="text-muted me-3">Home</a> |
                    <a href="#" class="text-muted me-3">About</a> |
                    <a href="#" class="text-muted">Contact</a>
                </small>
            </p>
        </div>
    </footer>
    
    <!-- Scripts -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    <script>
        // Auto-hide alerts after 5 seconds
        setTimeout(() => {
            const alerts = document.querySelectorAll('.alert');
            alerts.forEach(alert => {
                new bootstrap.Alert(alert).close();
            });
        }, 5000);
    </script>
</body>
</html>