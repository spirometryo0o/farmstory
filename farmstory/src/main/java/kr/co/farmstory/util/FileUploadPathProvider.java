package kr.co.farmstory.util;

import jakarta.servlet.http.HttpServletRequest;
import kr.co.farmstory.constant.Setting;

public class FileUploadPathProvider {
	
	public static String getRealPath(HttpServletRequest req) {
		return req.getServletContext().getRealPath(Setting.DEFAULT_UPLOAD_FILE_ROOT_PATH);
	}
	
	public static String getRealPath(HttpServletRequest req, String path) {
		return req.getServletContext().getRealPath(path);
	}
}
