package kr.co.farmstory.service;

import java.util.List;

import kr.co.farmstory.dao.ProductDAO;
import kr.co.farmstory.dao.file.UploadOption;
import kr.co.farmstory.dto.FileDTO;
import kr.co.farmstory.dto.ProductDTO;
import kr.co.farmstory.service.file.FileService;
import kr.co.farmstory.service.file.task.FileUploadTask;
import kr.co.farmstory.service.file.task.ServletPartFileUploadTask;
import kr.co.farmstory.util.FileUploadPathProvider;

public enum ProductService {
	
	// 열거 상수 객체(싱글톤)
	INSTANCE;
	
	// DAO 가져오기
	private ProductDAO dao = ProductDAO.getInstance();
	private FileService fileService = FileService.INSTANCE;
	
	// 전체 상품 목록 조회
	public List<ProductDTO> findAll() {
		return dao.selectAll();
	}
	
	public ProductDTO findById(String prodId) {
		return dao.select(prodId);
	}
		
	// 상품 등록
	public void register(ProductDTO dto, FileUploadTask listImageTask, FileUploadTask infoImageTask, FileUploadTask descriptionImageTask) {
		
		FileDTO listImageFileDTO = fileService.upload(listImageTask);
		FileDTO infoImageFileDTO = fileService.upload(infoImageTask);
		FileDTO descriptionImageFileDTO = fileService.upload(descriptionImageTask);
		
		dto.setProdListImageFileId(listImageFileDTO.getId());
		dto.setProdInfoImageFileId(infoImageFileDTO.getId());
		dto.setProdDescriptionImageFileId(descriptionImageFileDTO.getId());
		
		dao.insert(dto);
	}		
}
