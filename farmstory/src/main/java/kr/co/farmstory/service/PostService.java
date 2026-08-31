package kr.co.farmstory.service;

import java.util.List;

import kr.co.farmstory.dao.PostDAO;
import kr.co.farmstory.dto.CommentDTO;
import kr.co.farmstory.dto.FileDTO;
import kr.co.farmstory.dto.PageGroupDTO;
import kr.co.farmstory.dto.PostDTO;
import kr.co.farmstory.dto.PostFileDTO;
import kr.co.farmstory.service.CommentService;
import kr.co.farmstory.service.PostFileService;
import kr.co.farmstory.service.file.FileService;
import kr.co.farmstory.service.file.task.FileUploadTask;

public class PostService {
	private static PostService instance = new PostService();
	private PostService() {}
	public static PostService getInstance() { return instance; }
	
	private PostDAO dao = PostDAO.getInstance();
	private FileService fileService = FileService.INSTANCE;
	private PostFileService postFileService = PostFileService.INSTANCE;
	private CommentService commentService = CommentService.INSTANCE;
	
	public void writePost(PostDTO dto, List<? extends FileUploadTask> fileUploaders) {
		
		// 파일 업로드
		List<FileDTO> fileList = fileUploaders
				.stream()
				.map(fileService::upload)
				.toList();
		
		int postId = dao.insert(dto);
		
		for(FileDTO fileDTO : fileList) {
			PostFileDTO postFileDTO = new PostFileDTO();
			postFileDTO.setPostId(postId);
			postFileDTO.setFileId(fileDTO.getId());
			postFileService.register(postFileDTO);
		}
	}
	
	public void modify(PostDTO dto, List<? extends FileUploadTask> fileUploaders) {
		
		List<FileDTO> fileList = fileUploaders
				.stream()
				.map(fileService::upload)
				.toList();
		
		dao.update(dto);
		
		for(FileDTO fileDTO : fileList) {
			PostFileDTO postFileDTO = new PostFileDTO();
			postFileDTO.setPostId(dto.getId());
			postFileDTO.setFileId(fileDTO.getId());
			postFileService.register(postFileDTO);
		}
	}
	
	public int getCurrentPage(String page) {
		return page != null ? Integer.parseInt(page) : 1;
	}
	
	public int getLastPageNum(int total) {
		return (int)Math.ceil(total / 10.0);
	}
	
	public int getOffset(int currentPage) {
		return (currentPage - 1) * 10;
	}
	
	public int getCurrentStartNum(int total, int currentPage) {
		return total - (currentPage - 1) * 10;
	}
	
	public PageGroupDTO getCurrentPageGroup(int currentPage, int lastPageNum) {
		int currentPageGroup = (int)Math.ceil(currentPage / 10.0);
		
		return new PageGroupDTO(
				(currentPageGroup - 1) * 10 + 1, 
				Math.min(currentPageGroup * 10,  lastPageNum));
	}
	
	public int getCount(String category) {
		return dao.selectCount(category);
	}
	
	public int getCountByKeyword(String category, String keyword) {
		return dao.selectCountByKeyword(category, keyword);
	}
	
	public PostDTO findById(String id) {
		PostDTO dto = dao.select(id);
		if (dto != null) {
			dto.setFiles(PostFileService.INSTANCE.findByPostId(id));
			dto.setComments(CommentService.INSTANCE.findAll(id));
		}
		return dto;
	}
	
	public List<PostDTO> findAllForList(int offset, String category) {
		return dao.selectAllForList(offset, category);
	}
	
	public List<PostDTO> findAllForListByKeyword(int offset, String category, String keyword) {
		return dao.selectAllForListByKeyword(offset, category, keyword);
	}
	
	public void increaseViewCount(String id) {
		dao.updateViewCount(id);
	}
	
	public void remove(String id) {
		
		List<PostFileDTO> postFiles = postFileService.findByPostId(id);
		List<FileDTO> files = postFiles
			.stream()
			.map(postFileDTO -> fileService.findById(String.valueOf(postFileDTO.getFileId())))
			.toList();
		
		postFileService.removeByPostId(id);
		files.forEach(fileService::remove);
		commentService.removeByPostId(id);
		
		dao.delete(id);
	}
}
