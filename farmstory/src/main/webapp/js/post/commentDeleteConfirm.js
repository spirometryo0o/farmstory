document.addEventListener('DOMContentLoaded', function() {

    [...document.getElementsByClassName('comment-delete-button')].forEach(deleteBtn => {
		deleteBtn.addEventListener('click', e => {
			if (confirm('정말 댓글을 지우시겠습니까?')) return;
			
			e.preventDefault();
		});
	});
});