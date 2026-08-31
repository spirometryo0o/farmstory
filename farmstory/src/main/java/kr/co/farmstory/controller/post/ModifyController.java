package kr.co.farmstory.controller.post;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import kr.co.farmstory.dao.file.UploadOption;
import kr.co.farmstory.dto.PostDTO;
import kr.co.farmstory.dto.PostFileDTO;
import kr.co.farmstory.service.PostFileService;
import kr.co.farmstory.service.PostService;
import kr.co.farmstory.service.file.FileService;
import kr.co.farmstory.service.file.task.ServletPartFileUploadTask;
import kr.co.farmstory.util.FileUploadPathProvider;

@WebServlet("/post/modify.do")
public class ModifyController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private PostService service = PostService.getInstance();
	private PostFileService postFileService = PostFileService.INSTANCE;
	private FileService fileService = FileService.INSTANCE;
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String page = req.getParameter("page");
		String id = req.getParameter("id");
		
		PostDTO postDTO = service.findById(id);
		
		System.out.println(postDTO);
		
		req.setAttribute("page", page);
		req.setAttribute("postDTO", postDTO);
		
		RequestDispatcher dispatcher = req.getRequestDispatcher("/WEB-INF/views/post/post-modify.jsp");
		dispatcher.forward(req, resp);
	}
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String page = req.getParameter("page");
		String id = req.getParameter("id");
		String category = req.getParameter("category");
		String menu = req.getParameter("menu");
		String title = req.getParameter("title");
		String content = req.getParameter("content");
		String writerId = req.getParameter("writerId");
		String ipAddress = req.getRemoteAddr();
		
		PostDTO postDTO = new PostDTO();
		postDTO.setId(Integer.parseInt(id));
		postDTO.setTitle(title);
		postDTO.setCategory(category);
		postDTO.setWriterId(writerId);
		postDTO.setContent(content);
		postDTO.setIpAddress(ipAddress);
		
		List<Part> parts = req
				.getParts()
				.stream()
				.filter(p -> p.getSubmittedFileName() != null)
				.toList();
		
		List<PostFileDTO> files = postFileService.findByPostId(id);
		
		for(int i = 0; i < parts.size() && i < files.size(); i++) {
			if (parts.get(i).getSubmittedFileName().isBlank()) continue;
			
			postFileService.remove(String.valueOf(files.get(i).getId()));
			fileService.remove(files.get(i).getFile());
		}
		
		String uploadPath = FileUploadPathProvider.getRealPath(req) 
				+ UploadOption.POST.getPath();
		
		service.modify(postDTO, parts
				.stream()
				.filter(part -> !part.getSubmittedFileName().isBlank())
				.map(part -> new ServletPartFileUploadTask(part, uploadPath))
				.toList());
		
		resp.sendRedirect("/farmstory/post/view.do?menu=" 
			+ menu 
			+ "&category=" 
			+ category 
			+ "&id=" 
			+ id
			+ "&page="
			+ page
			+ "&modify=success");
	}
}
