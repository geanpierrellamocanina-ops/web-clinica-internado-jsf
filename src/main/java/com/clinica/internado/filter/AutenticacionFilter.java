package com.clinica.internado.filter;

import com.clinica.internado.util.ConstantesApp;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

public class AutenticacionFilter implements Filter {

    private static final String LOGIN_PATH = "/login.xhtml";
    private static final String RESOURCE_PATH = "/jakarta.faces.resource/";

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        String servletPath = httpRequest.getServletPath();

        if (LOGIN_PATH.equals(servletPath) || servletPath.startsWith(RESOURCE_PATH)) {
            chain.doFilter(request, response);
            return;
        }

        HttpSession session = httpRequest.getSession(false);
        if (session != null && Boolean.TRUE.equals(session.getAttribute(ConstantesApp.SESION_AUTENTICADA))) {
            chain.doFilter(request, response);
            return;
        }

        String loginUrl = httpRequest.getContextPath() + LOGIN_PATH;
        httpResponse.sendRedirect(httpResponse.encodeRedirectURL(loginUrl));
    }
}
