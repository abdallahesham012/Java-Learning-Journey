package com.abdallah.filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;

import java.io.IOException;
import java.time.LocalDateTime;

@WebFilter("/*")
public class LoggingFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response,
                         FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;

        System.out.println(
                "[LOG] IP=" + req.getRemoteAddr() +
                " | URL=" + req.getRequestURI() +
                " | Method=" + req.getMethod() +
                " | Time=" + LocalDateTime.now()
        );

        chain.doFilter(request, response);
    }
}
