let taskIdToDelete = null;

function showDeleteConfirmModal() {
    taskIdToDelete = document.querySelector('input[name="id"]').value;
    document.getElementById('confirmDeleteModal').style.display = 'flex';
}

function confirmDeleteTask() {
    if (taskIdToDelete) {
        window.location.href = '/task/delete/' + taskIdToDelete;
    }
}

function closeConfirmModal() {
    document.getElementById('confirmDeleteModal').style.display = 'none';
    taskIdToDelete = null;
}

// Fermer le modal en cliquant en dehors
window.onclick = function(event) {
    const modal = document.getElementById('confirmDeleteModal');
    if (event.target === modal) {
        closeConfirmModal();
    }
}

// Afficher un message de succès
window.onload = function() {
    const urlParams = new URLSearchParams(window.location.search);
    if (urlParams.get('success') === 'true') {
        const successMsg = document.getElementById('successMsg');
        if (successMsg) {
            successMsg.style.display = 'block';
            setTimeout(() => {
                successMsg.style.display = 'none';
            }, 3000);
        }
    }
};

// Validation du formulaire
const form = document.getElementById('editTaskForm');
if (form) {
    form.addEventListener('submit', function(e) {
        const title = document.querySelector('input[name="title"]').value.trim();
        const date = document.querySelector('input[name="date"]').value;
        
        if (!title) {
            e.preventDefault();
            showError('Please enter a title');
            return false;
        }
        
        if (!date) {
            e.preventDefault();
            showError('Please select a date');
            return false;
        }
        
        return true;
    });
}

function showError(message) {
    const errorMsg = document.getElementById('errorMsg');
    if (errorMsg) {
        errorMsg.textContent = message;
        errorMsg.style.display = 'block';
        setTimeout(() => {
            errorMsg.style.display = 'none';
        }, 3000);
    }
}

// Attacher les événements après le chargement du DOM
document.addEventListener('DOMContentLoaded', function() {
    const deleteBtn = document.getElementById('deleteTaskBtn');
    if (deleteBtn) {
        deleteBtn.addEventListener('click', showDeleteConfirmModal);
    }
    
    const confirmYes = document.getElementById('confirmDeleteYes');
    if (confirmYes) {
        confirmYes.addEventListener('click', confirmDeleteTask);
    }
    
    const confirmNo = document.getElementById('confirmDeleteNo');
    if (confirmNo) {
        confirmNo.addEventListener('click', closeConfirmModal);
    }
});