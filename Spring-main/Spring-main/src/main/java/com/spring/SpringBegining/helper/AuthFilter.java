package com.spring.SpringBegining.helper;

import jakarta.servlet.*;

import java.io.IOException;

public class AuthFilter implements Filter {

//    @Override
//    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
//
//    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {

        System.out.println("Request is in Filter ");
    }
}
