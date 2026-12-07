
package com.helpdesk.jwt;

import java.io.IOException;

import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import io.jsonwebtoken.Claims;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtUtil jwtUtil;

    public JwtAuthenticationFilter(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Override
    protected void doFilterInternal(
        HttpServletRequest request,
        HttpServletResponse response,
        FilterChain filterChain)
        throws ServletException, IOException {

        String authHeader = request.getHeader("Authorization");
        String requestURI = request.getRequestURI();

        boolean isAdminAPI = requestURI.startsWith("/api/admin/");
        boolean isEngineerAPI = requestURI.startsWith("/api/engineer/");
        boolean isEmployeeAPI = requestURI.startsWith("/api/employee/");

        // Check whether a protected API has a token
        if ((isAdminAPI || isEngineerAPI || isEmployeeAPI) &&
                (authHeader == null || !authHeader.startsWith("Bearer "))) {

            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Please login first");
            return;
        }

        // Allow requests to public APIs without a token
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        String token = authHeader.substring(7);

        // Validate token
        if (!jwtUtil.validateToken(token)) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Invalid or Expired Token");
            return;
        }

        Claims claims = jwtUtil.extractClaims(token);

        int userId = claims.get("userId", Integer.class);
        String username = claims.getSubject();
        String role = claims.get("role", String.class);

        // Admin API authorization
        if (isAdminAPI && !role.equals("ADMIN")) {
            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
            response.getWriter().write("Access Denied: Admin Only");
            return;
        }

        // Engineer API authorization
        if (isEngineerAPI && !role.equals("ENGINEER")) {
            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
            response.getWriter().write("Access Denied: Engineer Only");
            return;
        }

        // Employee API authorization
        if (isEmployeeAPI && !role.equals("EMPLOYEE")) {
            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
            response.getWriter().write("Access Denied: Employee Only");
            return;
        }

        // Pass logged-in user details to the controller
        request.setAttribute("userId", userId);
        request.setAttribute("username", username);
        request.setAttribute("role", role);

        filterChain.doFilter(request, response);
    }
}
