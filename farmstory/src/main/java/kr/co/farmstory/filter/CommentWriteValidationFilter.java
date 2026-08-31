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

@WebFilter({"/post/commentRegister.do", "/post/commentModify.do"})
public class CommentWriteValidationFilter implements Filter {
	@Override
	public void doFilter(ServletRequest req, ServletResponse resp, FilterChain chain) throws IOException, ServletException {
		HttpServletRequest request = (HttpServletRequest)req;
		HttpServletResponse response = (HttpServletResponse)resp;
		
		String content = request.getParameter("content");
		String menu = request.getParameter("menu");
		String category = request.getParameter("category");
		
		if (content == null || content.isEmpty()) {
			response.sendRedirect(
					request.getContextPath() 
					+ "/post/list.do?menu="
					+ menu
					+ "&category="
					+ category);
			return;
		}
	
		chain.doFilter(req, resp);
	}
}
