package kr.co.farmstory.dao.file;

public enum UploadOption {
	
	PRODUCT_LIST_IMAGE("/product/list/"),
	PRODUCT_INFO_IMAGE("/product/Info/"),
	PRODUCT_DESCRIPTION_IMAGE("/product/description/"),
	POST("/post/");
	
	private String path;
	
	public String getPath() {
		return path;
	}
	
	private UploadOption(String path) {
		this.path = path;
	}
} 
