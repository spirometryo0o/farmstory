package kr.co.farmstory.filter;

import java.io.IOException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebFilter({"/post/write.do", "/post/modify.do"})
public class PostWriteValidationFilter implements Filter {
	@Override
	public void doFilter(ServletRequest req, ServletResponse resp, FilterChain chain) throws IOException, ServletException {
		HttpServletRequest request = (HttpServletRequest)req;
		HttpServletResponse response = (HttpServletResponse)resp;
		
		if ("POST".equalsIgnoreCase(request.getMethod())) {
			String title = request.getParameter("title");
			String content = request.getParameter("content");
			String menu = request.getParameter("menu");
			String category = request.getParameter("category");
			
			if (title == null || title.isEmpty() || content == null || content.isEmpty()) {
				response.sendRedirect(
						request.getContextPath() 
						+ "/post/list.do?menu="
						+ menu
						+ "&category="
						+ category);
				return;
			}
		}
		
		chain.doFilter(req, resp);
	}
}
