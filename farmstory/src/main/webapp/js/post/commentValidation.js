function check(e, form) {
	if ((form?.content?.value ?? "") == "") {
		alert('내용을 입력해주세요.');
		e.preventDefault();
		return;
	}
}

document.addEventListener('DOMContentLoaded', function(e) {
	const form = document.getElementsByClassName('comment-form')[0];
	const commentEditForm = document.getElementsByClassName('comment-edit-form')[0];
	
	form.addEventListener('submit', e => check(e, form));
	commentEditForm.addEventListener('submit', e => check(e, commentEditForm));
});