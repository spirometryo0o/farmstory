package kr.co.farmstory.controller.post;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.co.farmstory.service.AuthenticationService;
import kr.co.farmstory.service.CommentService;

@WebServlet("/post/commentDelete.do")
public class CommentDeleteController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	private CommentService service = CommentService.INSTANCE;

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String commentId = req.getParameter("commentId");
		String postId = req.getParameter("postId");
		String menu = req.getParameter("menu");
		String category = req.getParameter("category");
		String page = req.getParameter("page");
		
		service.remove(commentId);
		
		resp.sendRedirect(req.getContextPath() + "/post/view.do?menu=" + menu + "&category=" + category + "&id=" + postId + "&page=" + page);
	}
}
