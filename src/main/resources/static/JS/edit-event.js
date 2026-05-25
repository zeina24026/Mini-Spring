let eventIdToDelete = null;

function showDeleteConfirmModal() {
    eventIdToDelete = document.querySelector('input[name="id"]').value;
    document.getElementById('confirmDeleteModal').style.display = 'flex';
}

function confirmDeleteEvent() {
    if (eventIdToDelete) {
        window.location.href = '/event/delete/' + eventIdToDelete;
    }
}

function closeConfirmModal() {
    document.getElementById('confirmDeleteModal').style.display = 'none';
    eventIdToDelete = null;
}

// Fermer le modal en cliquant en dehors
window.onclick = function(event) {
    const modal = document.getElementById('confirmDeleteModal');
    if (event.target === modal) {
        closeConfirmModal();
    }
}

// Afficher un message de succès si redirect avec paramètre
window.onload = function() {
    const urlParams = new URLSearchParams(window.location.search);
    if (urlParams.get('success') === 'true') {
        document.getElementById('successMsg').style.display = 'block';
        setTimeout(() => {
            document.getElementById('successMsg').style.display = 'none';
        }, 3000);
    }
};

// Validation du formulaire
document.getElementById('editEventForm').addEventListener('submit', function(e) {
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

function showError(message) {
    const errorMsg = document.getElementById('errorMsg');
    errorMsg.textContent = message;
    errorMsg.style.display = 'block';
    setTimeout(() => {
        errorMsg.style.display = 'none';
    }, 3000);
}

// Attacher les événements après le chargement du DOM
document.addEventListener('DOMContentLoaded', function() {
    const deleteBtn = document.getElementById('deleteEventBtn');
    if (deleteBtn) {
        deleteBtn.addEventListener('click', showDeleteConfirmModal);
    }
    
    const confirmYes = document.getElementById('confirmDeleteYes');
    if (confirmYes) {
        confirmYes.addEventListener('click', confirmDeleteEvent);
    }
    
    const confirmNo = document.getElementById('confirmDeleteNo');
    if (confirmNo) {
        confirmNo.addEventListener('click', closeConfirmModal);
    }
});