document.addEventListener("DOMContentLoaded", function () {
    const modalState = document.getElementById("modalState");
    const modalId = modalState?.dataset.openModal;

    if (modalId) {
        const modalElement = document.getElementById(modalId);

        if (modalElement) {
            bootstrap.Modal.getOrCreateInstance(modalElement).show();
        }
    }
});