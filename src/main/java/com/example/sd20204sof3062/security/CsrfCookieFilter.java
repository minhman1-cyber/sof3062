package com.example.sd20204sof3062.security;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import org.springframework.security.web.csrf.CsrfToken;
import java.io.IOException;

public class CsrfCookieFilter implements Filter {
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        CsrfToken token = (CsrfToken) request.getAttribute(CsrfToken.class.getName());
        if (token != null) {
            // ép token xuất hiện (Spring sẽ thêm vào cookie)
            token.getToken();
        }
        chain.doFilter(request, response);
    }
}
