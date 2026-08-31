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

@WebServlet("/post/commentModify.do")
public class CommentModifyController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	private CommentService service = CommentService.INSTANCE;
	AuthenticationService authService = AuthenticationService.INSTANCE;
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String commentId = req.getParameter("commentId");
		String content = req.getParameter("content");
		String postId = req.getParameter("postId");
		String menu = req.getParameter("menu");
		String category = req.getParameter("category");
		String page = req.getParameter("page");
		
		CommentDTO dto = new CommentDTO();
		dto.setId(commentId);
		dto.setContent(content);
		
		service.modify(dto);
		
		resp.sendRedirect(req.getContextPath() + "/post/view.do?menu=" + menu + "&category=" + category + "&id=" + postId + "&page=" + page);
	}
}
