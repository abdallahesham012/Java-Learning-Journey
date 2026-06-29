# Java Servlet & JSP Learning Projects

A comprehensive collection of educational projects for learning **Servlets** and **JSP (JavaServer Pages)** with practical implementation of most important topics in this field.

---

## 📚 Projects Overview

### 1️⃣ **Calculator**
- **Topic**: Request/Response Handling and Basic Servlets
- **Description**: A simple calculator web application using Servlet
- **Skills Covered**:
  - Processing POST requests from HTML forms
  - Retrieving parameters from request objects
  - Handling mathematical operations (+, -, ×, ÷, %)
  - Error handling (e.g., division by zero)
  - Sending HTML responses to clients
- **Main File**: `CalculatorServlet.java`

---

### 2️⃣ **CRUDApp**
- **Topic**: Complete CRUD Application with SQL Server Database
- **Description**: A student management system with Create, Read, Update, Delete operations
- **Skills Covered**:
  - Database connection establishment
  - CRUD operations implementation
  - Dynamic data display using JSP
  - Working with multiple JSP pages (`student.jsp`, `editStudent.jsp`)
  - Dynamic data management
  - Data Access Objects (DAO) pattern
- **Database**: SQL Server (StudentDB)
- **Main Files**:
  - `DatabaseConnection.java` - Database connectivity
  - `MainTestQueries.java` - Test CRUD operations
  - `student.jsp` - Display students list
  - `editStudent.jsp` - Edit student details

---

### 3️⃣ **Dispatcher**
- **Topic**: Request Dispatcher and Request Forwarding
- **Description**: Application demonstrating request forwarding between multiple pages
- **Skills Covered**:
  - Using `RequestDispatcher.forward()` method
  - Data transfer between pages
  - Processing requests in Servlet and forwarding to JSP
  - Centralized request processing
- **Main Files**:
  - `Login.java` - Handles user login
  - `UserProfile.java` - Displays user profile
  - `index.html` - Main interface

---

### 4️⃣ **Filters**
- **Topic**: Servlet Filters and Request/Response Interception
- **Description**: Application demonstrating how to use filters for request and response processing
- **Skills Covered**:
  - Creating custom filters
  - Intercepting requests and responses before reaching Servlet
  - Controlling execution flow (Chain of Responsibility Pattern)
  - Data encryption and authentication
- **Filters Implemented**:
  - `AuthFilter.java` - Authentication filter
  - `AdminFilter.java` - Authorization/Role-based filter
  - `LoggingFilter.java` - Activity logging filter
  - `EncodingFilter.java` - Character encoding filter

---

### 5️⃣ **JSP-Full-Demo**
- **Topic**: JSP Fundamentals and Best Practices
- **Description**: Application covering basic JSP concepts and techniques
- **Skills Covered**:
  - Embedding Java code within HTML pages
  - Using Scriptlets (Java code in JSP)
  - Dynamic data processing
  - Code reusability with include directives
- **Main Files**:
  - `header.jsp` - Page header
  - `footer.jsp` - Page footer
  - `student.jsp` - Students page

---

### 6️⃣ **JSTL**
- **Topic**: JSP Standard Tag Library
- **Description**: Using JSTL to simplify JSP development without embedding raw Java code
- **Skills Covered**:
  - Control flow tags (`<c:if>`, `<c:choose>`, `<c:when>`, `<c:otherwise>`)
  - Loop tags (`<c:forEach>`)
  - Output tags (`<c:out>`)
  - String manipulation functions (`<fn:toUpperCase>`, `<fn:length>`)
  - Formatting and localization (`<fmt:formatNumber>`, `<fmt:formatDate>`)
  - Passing data from Servlet to JSP via Request attributes
- **Main File**: `users.jsp`

---

### 7️⃣ **sendRedirect**
- **Topic**: HTTP Redirect Response
- **Description**: Application demonstrating the difference between `forward()` and `sendRedirect()`
- **Skills Covered**:
  - Using `response.sendRedirect()` method
  - Redirecting to different pages
  - URL parameters passing
  - Understanding Dispatcher vs Redirect concepts
- **Main File**: `Search.java`

---

### 8️⃣ **ServletConfigAndContext**
- **Topic**: ServletConfig and ServletContext
- **Description**: Application explaining how to access servlet configuration and global context
- **Skills Covered**:
  - Accessing `ServletConfig` and init parameters
  - Accessing `ServletContext` for shared data
  - Storing shared data between servlets
  - Reading resource files
- **Main Files**:
  - `HomeServlet.java` - Home servlet handler
  - `ProfileServlet.java` - Profile servlet handler

---

### 9️⃣ **SessionAndCookie**
- **Topic**: Session Management and Cookie Handling
- **Description**: Complete login system with session and cookie management
- **Skills Covered**:
  - Creating and managing sessions (HttpSession)
  - Storing data in sessions
  - User authentication verification
  - Using Cookies for "Remember Me" functionality
  - Authentication filters
  - Protecting unauthorized access
- **Main Files**:
  - `login.jsp` - Login form page
  - `dashboard.jsp` - Dashboard after login
  - `profile.jsp` - User profile page
- **Filters**: Authentication verification filters

---

## 🛠️ Technologies & Tools

### Backend
- **Java Servlets** (Jakarta EE)
- **JSP (JavaServer Pages)**
- **Filters & Interceptors**
- **Session & Cookie Management**

### Frontend
- **HTML**
- **CSS** (via JSP)
- **JavaScript**

### Database
- **SQL Server**
- **JDBC** for database connectivity

### Web Server
- **Apache Tomcat** (or any compatible Web Container)

---

## 📋 Topics Coverage Matrix

| Topic | Project | Description |
|-------|---------|-------------|
| Basic Servlets | Calculator | Simple POST request handling |
| Request/Response | Calculator | Processing input and generating output |
| Database Connection | CRUDApp | Connecting to SQL Server |
| CRUD Operations | CRUDApp | Create, Read, Update, Delete database records |
| Request Dispatcher | Dispatcher | Forwarding requests between resources |
| Servlet Filters | Filters | Request/Response interceptors |
| JSP Basics | JSP-Full-Demo | Embedding Java in HTML |
| JSTL Tags | JSTL | Standard tag library for simplified JSP |
| HTTP Redirect | sendRedirect | Client-side redirection |
| ServletConfig | ServletConfigAndContext | Servlet configuration parameters |
| ServletContext | ServletConfigAndContext | Application-level shared context |
| HttpSession | SessionAndCookie | User session management |
| Cookies | SessionAndCookie | Client-side data persistence |
| Authentication | SessionAndCookie, Filters | User authentication and authorization |

---

## 🚀 Getting Started

### Prerequisites
- Java Development Kit (JDK) 11 or higher
- Apache Tomcat 10 or compatible servlet container
- SQL Server (for database-dependent projects)
- IDE such as Eclipse, IntelliJ IDEA, or VS Code

### Installation & Deployment Steps

1. **Clone or Extract the Project**
   ```bash
   cd Eclipse\ Project
   ```

2. **Build the Projects**
   - In Eclipse: Right-click project → Build Project
   - Or use Maven/Gradle if configured

3. **Deploy to Tomcat**
   - Copy WAR files to `webapps` folder in Tomcat installation
   - Or use IDE's Deploy feature

4. **Start Tomcat Server**
   ```bash
   cd CATALINA_HOME/bin
   startup.bat
   ```

5. **Access Applications in Browser**
   - Calculator: `http://localhost:8080/Calculator`
   - CRUDApp: `http://localhost:8080/CRUDApp`
   - SessionAndCookie: `http://localhost:8080/SessionAndCookie`
   - Other projects at similar URLs

---

## 📝 Important Notes

### For Database-Dependent Projects (CRUDApp)
- Ensure SQL Server is installed and running
- Create/import the `StudentDB` database
- Update connection credentials in `DatabaseConnection.java` if needed
- Execute `SQLQuery1.sql` to create required tables

### For Other Projects
- Most projects do not require external databases
- Can be deployed and run immediately after building

---

## 📚 Additional Learning Resources

- [Official Servlet Documentation](https://docs.oracle.com/javaee/7/tutorial/servlets.htm)
- [JSP Guide & Specification](https://www.oracle.com/java/technologies/jsp.html)
- [JSTL Standard Tags](https://jakarta.ee/specifications/tags/1.2/)
- [Apache Tomcat Documentation](https://tomcat.apache.org/)
- [Java EE Tutorial](https://eclipse-ee4j.github.io/jakartaee-tutorial/)

---

## 🎓 Learning Path

**Recommended order to study these projects**:

1. **Start with Calculator** → Understand basic Servlet structure and request handling
2. **Study Dispatcher** → Understand request forwarding
3. **Learn sendRedirect** → Understand response redirection
4. **Master SessionAndCookie** → Implement user authentication
5. **Study ServletConfigAndContext** → Learn servlet lifecycle and configuration
6. **Move to JSP-Full-Demo** → Learn how to combine HTML with Java code
7. **Learn JSTL** → Simplify JSP development with standard tags
8. **Explore Filters** → Implement cross-cutting concerns
9. **Study CRUDApp** → Work with databases and real-world scenarios

---

## 👨‍💻 Author

**Abdallah Hesham** - Educational projects in Servlet and JSP development

---

## 📄 License

These projects are free to use for educational purposes.

---

## ✨ Summary

This project collection provides a solid foundation for understanding:

✅ How Servlets work and handle HTTP requests/responses  
✅ Creating dynamic web pages using JSP  
✅ Connecting to databases and performing CRUD operations  
✅ Managing user sessions and authentication  
✅ Using filters for common web application concerns  
✅ Best practices in web application development  
✅ Request forwarding and redirection mechanisms  
✅ Using JSTL for cleaner JSP code  

**Get Started**: Begin with the Calculator project to understand the basics, then progressively move through more complex projects to master Servlet and JSP development!

---

**Happy Learning!** 🚀
