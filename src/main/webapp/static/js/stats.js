const modal = document.getElementById("modal");
const clearButton = document.getElementById("clear");
const cancelButton = document.getElementById("cancel");
clearButton.addEventListener("click", () => {modal.hidden = false});
cancelButton.addEventListener("click", () => {modal.hidden = true});
document.addEventListener("keydown", (event) => {
    if (event.key === "Escape") modal.hidden = true;
});
modal.addEventListener("click", (event) => {
    if (event.target === modal) {
        modal.hidden = true;
    }
});