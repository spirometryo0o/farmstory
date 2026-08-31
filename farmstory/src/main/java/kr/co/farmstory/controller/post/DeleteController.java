package kr.co.farmstory.controller.post;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.co.farmstory.service.PostService;

@WebServlet("/post/delete.do")
public class DeleteController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private PostService service = PostService.getInstance();
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String postId = req.getParameter("postId");
		String menu = req.getParameter("menu");
		String category = req.getParameter("category");
		String page = req.getParameter("page");
		
		service.remove(postId);
		
		resp.sendRedirect(req.getContextPath() + "/post/list.do?menu=" + menu + "&category=" + category + "&page=" + page);
	}
}
