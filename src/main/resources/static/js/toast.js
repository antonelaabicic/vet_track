document.addEventListener("DOMContentLoaded", function () {
    const toastElements = document.querySelectorAll(".toast-container .toast");

    toastElements.forEach(function (element) {
        bootstrap.Toast.getOrCreateInstance(element).show();
    });
});