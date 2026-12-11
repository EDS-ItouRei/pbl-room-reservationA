package servlet;

import java.io.IOException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


@WebFilter("/*")
public class LoginCheckFilter implements  Filter {

	@Override
	
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {
		// TODO Auto-generated method stub
		
		HttpServletRequest req = (HttpServletRequest) request;

        
        HttpServletResponse res =  (HttpServletResponse) response;
        
        String path = req.getRequestURI().substring(req.getContextPath().length());
        
        if(path.equals("/login") || path.startsWith("/css/") || path.startsWith("/js/")) {
        	chain.doFilter(request, response);
        	return;
        }
        
        HttpSession session = req.getSession(false);
        
        if(session == null || session.getAttribute("loginAccount") == null) {
        	
        	res.sendRedirect(req.getContextPath()+"/login");
        	return;
        }
        
        chain.doFilter(request, response);
        
        
		
	}
	
	
	
	
	
	

}
