document.addEventListener('DOMContentLoaded', function() {

    const comments = [...document.getElementsByClassName('comment-content')];

    comments.forEach(comment => {

		const commentModifyConfirmBtn = comment.getElementsByClassName('comment-modify-confirm-button')[0];
        const commentModifyBtn = comment.getElementsByClassName('comment-modify-button')[0];
        const commentText = comment.getElementsByClassName('comment-text')[0];
        const commentEditForm = comment.getElementsByClassName('comment-edit-form')[0];
        const commentModifyCancelBtn = comment.getElementsByClassName('comment-modify-cancel-button')[0];
        const commentModifyText = comment.getElementsByClassName('comment-modify-text')[0];
        const defaultBtns = comment.getElementsByClassName('default-buttons')[0];

		commentModifyConfirmBtn.addEventListener('click', e => {
			if (confirm(`정말로 댓글을 수정하시겠습니까?\n\'${commentText.value}\'->\'${commentModifyText.value}\'`)) return;
			
			e.preventDefault();
		});
		
        commentModifyBtn.addEventListener('click', e => {
            comments.forEach(c => {
                const text = c.getElementsByClassName('comment-text')[0];
                const form = c.getElementsByClassName('comment-edit-form')[0];
                const btns = c.getElementsByClassName('default-buttons')[0];

                text.style.display = 'block';
                form.style.display = 'none';
                btns.style.display = '';
            });

            defaultBtns.style.display = 'none';
            commentText.style.display = 'none';
            commentEditForm.style.display = 'block';
        });

        commentModifyCancelBtn.addEventListener('click', e => {
            commentModifyText.value = commentText.innerText;

            commentText.style.display = 'block';
            commentEditForm.style.display = 'none';
            defaultBtns.style.display = '';
        });
    });
});