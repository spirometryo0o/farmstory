
document.addEventListener('DOMContentLoaded', function(e) {
	document.getElementsByClassName('delete-post-button')[0].addEventListener('click', e => {
		if (confirm('정말 삭제하시겠습니까?\n(이 작업은 되돌릴 수 없습니다.)')) return;
		
		e.preventDefault();
	});
});