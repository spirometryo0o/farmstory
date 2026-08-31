package kr.co.farmstory.service.file.task;

import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

import jakarta.servlet.http.Part;
import kr.co.farmstory.dto.FileDTO;

public class ServletPartFileUploadTask implements FileUploadTask {

	private Part part;
	private String uploadPath;

	@Override
	public FileDTO upload() {
		// 반환용 파일 리스트
		FileDTO dto = null;
		System.out.println("ServletPartFileUploadTask.upload() 진입");

		// 해당 디렉터리가 존재하지 않으면 신규생성
		File uploadDir = new File(uploadPath);

		if (!uploadDir.exists()) {
			uploadDir.mkdirs();
		}

		try {
			// 원본 파일명 구하기
			String ofName = part.getSubmittedFileName();

			if (ofName != null && !ofName.isEmpty()) {
				System.out.println("ofName : " + ofName);
				
				// 저장 파일명 구하기
				int idx = ofName.lastIndexOf(".");
				String ext = ofName.substring(idx);
				String sfName = UUID.randomUUID().toString() + ext;

				// 파일 저장
				part.write(uploadPath + File.separator + sfName);

				// 반환용 FileDTO 생성 및 리스트 저장
				dto = new FileDTO();
				dto.setOriginalName(ofName);
				dto.setStoredName(sfName);
				dto.setUploadPath(uploadPath);
			}
		} catch (Exception e) {
			throw new RuntimeException("파일 업로드 실패", e);
		}

		return dto;
	}

	public Part getPart() {
		return part;
	}

	public String getUploadPath() {
		return uploadPath;
	}

	public ServletPartFileUploadTask(Part part, String uploadPath) {
		this.part = part;
		this.uploadPath = uploadPath;
	}
}
