const modal = document.getElementById("modal");
const openButton = document.getElementById("clear");
const cancelButton = document.getElementById("cancel");


const background = Array.from(document.body.children).filter((element) => element !== modal);

function openModal() {
    modal.hidden = false;
    background.forEach((element) => {
        element.inert = true;
    });
    cancelButton.focus();
}

function closeModal() {
    if (modal.hidden) {
        return;
    }
    modal.hidden = true;
    background.forEach((element) => {
        element.inert = false;
    });
    openButton.focus();
}

openButton.addEventListener("click", openModal);
cancelButton.addEventListener("click", closeModal);

document.addEventListener("keydown", (event) => {
    if (event.key === "Escape") {
        closeModal();
    }
});

modal.addEventListener("mousedown", (event) => {
    if (event.target === modal) {
        closeModal();
    }
});

// the Back button can bring the page back with the window still open
window.addEventListener("pageshow", closeModal);