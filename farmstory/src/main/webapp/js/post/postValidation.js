document.addEventListener('DOMContentLoaded', function(e) {
	const form = document.getElementsByClassName('post-form')[0];
	
	form.addEventListener('submit', e => {
		if ((form?.title?.value ?? "") == "") {
			alert('제목을 입력해주세요.');
			e.preventDefault();
			return;
		}
		
		if ((form?.content?.value ?? "") == "") {
			alert('내용을 입력해주세요.');
			e.preventDefault();
			return;
		}
	});
});