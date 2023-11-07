package servlet;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

@WebFilter(
        urlPatterns = "/*"
)
public class AuthFilter implements Filter {
    private static final Logger LOG = LoggerFactory.getLogger(CarListingServlet.class);

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        Filter.super.init(filterConfig);
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest httpRequest;
        if (request instanceof HttpServletRequest) {
            httpRequest = (HttpServletRequest) request;
        } else {
            throw new IllegalArgumentException("The request is not a type of HttpServletRequest");
        }
        HttpServletResponse httpResponse;
        if (response instanceof HttpServletResponse) {
            httpResponse = (HttpServletResponse) response;
        } else {
            throw new IllegalArgumentException("The response is not a type of HttpServletResponse");
        }

        HttpSession session = httpRequest.getSession(false);

        // Check if the request is for the login page or if a session exists
        if (httpRequest.getRequestURI().endsWith("/login") || session != null) {
            LOG.info("LogIn Omitted");
            // Request for login or session exists, allow the request to proceed

            chain.doFilter(request, response);
        } else {
            // If no session is found, redirect to the login page
            LOG.info("LogIn Obligatory");
            httpResponse.sendRedirect(httpRequest.getContextPath() + "/login");
        }
    }

    @Override
    public void destroy() {
        Filter.super.destroy();
    }
}
