package kr.co.farmstory.controller.post;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.co.farmstory.dto.CommentDTO;
import kr.co.farmstory.dto.UserDTO;
import kr.co.farmstory.service.AuthenticationService;
import kr.co.farmstory.service.CommentService;

@WebServlet("/post/commentRegister.do")
public class CommentRegisterController extends HttpServlet {
	
	private static final long serialVersionUID = 1L;
	private AuthenticationService authService = AuthenticationService.INSTANCE;
	private CommentService commentService = CommentService.INSTANCE;
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		String page = req.getParameter("page");
		String menu = req.getParameter("menu");
		String category = req.getParameter("category");
		String content = req.getParameter("content");
		String postId = req.getParameter("postId");
		
		UserDTO userDTO = authService.getLoginUser(req);
		
		CommentDTO dto = new CommentDTO();
		dto.setWriterId(userDTO.getId());
		dto.setPostId(Integer.parseInt(postId));
		dto.setContent(content);
		dto.setIpAddress(req.getRemoteAddr());
		
		commentService.register(dto);
		resp.sendRedirect(req.getContextPath() + "/post/view.do?menu=" + menu + "&category=" + category + "&id=" + postId + "&page=" + page);
	}
}
