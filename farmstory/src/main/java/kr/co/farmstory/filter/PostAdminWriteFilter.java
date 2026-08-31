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
import kr.co.farmstory.service.AuthorizationService;

@WebFilter("/post/write.do")
public class PostAdminWriteFilter implements Filter {

    @Override
    public void doFilter(ServletRequest req, ServletResponse resp, FilterChain chain) throws IOException, ServletException {

        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) resp;

        String category = request.getParameter("category");

        if("NOTICE".equals(category) || "QNA".equals(category) || "FAQ".equals(category)) {

            UserDTO user = AuthenticationService.INSTANCE.getLoginUser(request);

            if(!AuthorizationService.INSTANCE.isAdmin(user)) {

                response.sendRedirect(request.getContextPath() + "/main/main.do");
                return;
            }
        }

        chain.doFilter(req, resp);
    }
}
