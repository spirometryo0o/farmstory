package kr.co.farmstory.service.file;

import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

import jakarta.servlet.ServletContext;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.Part;
import kr.co.farmstory.dao.file.FileDAO;
import kr.co.farmstory.dao.file.UploadOption;
import kr.co.farmstory.dto.FileDTO;
import kr.co.farmstory.service.file.task.FileUploadTask;

public enum FileService {
	INSTANCE;
	
	private FileDAO dao = FileDAO.INSTANCE;
	
	public FileDTO findById(String id) {
		return dao.selectById(id);
	}
	
	public FileDTO upload(FileUploadTask uploader) {
		FileDTO file = uploader.upload();
		file.setId(dao.insert(file));
		return file;
	}
	
	public void remove(FileDTO fileDTO) {
		
	    if (fileDTO != null) {

	        // 1. 물리 파일 삭제
	        File f = new File(fileDTO.getUploadPath() + fileDTO.getStoredName());
	        if (f.exists()) {
	            f.delete();
	        }

	        dao.delete(String.valueOf(fileDTO.getId()));
	    }
	}
}
