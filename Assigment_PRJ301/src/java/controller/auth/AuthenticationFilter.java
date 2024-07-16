package controller.auth;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.User;

import java.io.IOException;

@WebFilter("/*")
public class AuthenticationFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        // Các URL không yêu cầu xác thực
        String[] openURLs = {
            "/view/home/home.jsp",
            "/image/FPT.png",
            "/image/anhbia.jpg",
            "/login",
            
            
        };

        String path = req.getRequestURI().substring(req.getContextPath().length());

        boolean isOpenURL = false;
        for (String openURL : openURLs) {
            if (path.equals(openURL)) {
                isOpenURL = true;
                break;
            }
        }

        if (!isOpenURL) {
            User user = (User) req.getSession().getAttribute("user");
            if (user == null) {
                res.getWriter().println("Access denied!");
                return;
            }
        }

        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {
    }
}
