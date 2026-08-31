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
import kr.co.farmstory.dto.UserDTO;
import kr.co.farmstory.service.AuthenticationService;

@WebFilter({"/post/modify.do", "/post/delete.do", "/post/commentModify.do", "/post/commentDelete.do"})
public class WriterVerificationFilter implements Filter {
	
	AuthenticationService service = AuthenticationService.INSTANCE;
	
	@Override
	public void doFilter(ServletRequest req, ServletResponse resp, FilterChain chain) throws IOException, ServletException {
		HttpServletRequest request = (HttpServletRequest)req;
		String writerId = request.getParameter("writerId");
		UserDTO user = service.getLoginUser(request);
		
		if (user == null || writerId == null || !writerId.equals(user.getId())) {
			((HttpServletResponse)resp).sendRedirect(request.getContextPath() + "/main/main.do");
			return;
		}
		
		chain.doFilter(req, resp);
	}
}
