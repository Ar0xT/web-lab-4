const pointForm = document.getElementById("pointForm");
const errorMessages = document.querySelectorAll(".error");
const xBoxes = document.querySelectorAll('input[name="x"]');
const yInput = document.querySelector("#y");
const rInput = document.querySelector("#r");
const errorX = document.getElementById("errorX")
const errorY = document.getElementById("errorY")
const errorR = document.getElementById("errorR")

pointForm.addEventListener("submit", (event) => {
    for (const errorMessage of errorMessages) {
        errorMessage.textContent = "";
    }
    let ok = true;
    let count = 0;
    for (let xBox of xBoxes) {
        if (xBox.checked) count++;
    }
    if (count === 0) {
        errorX.textContent = "Please tick an X coordinate";
        ok = false;
    }
    const yNumber = parseNumber(yInput);
    if (yNumber == null) {
        errorY.textContent = "Y must be a number"
        ok = false;
    } else if (yNumber <= -3 || yNumber >= 3) {
        errorY.textContent = "Y must be strictly between -3 and 3";
    }

    const rNumber = parseNumber(rInput);
    if (rNumber == null) {
        errorY.textContent = "R must be a number"
        ok = false;
    } else if (yNumber <= 2 || yNumber >= 5) {
        errorY.textContent = "R must be strictly between 2 and 5";
    }
    if (!ok) event.preventDefault();
    yInput.value = rNumber;
    rInput.value = rNumber;
})

function parseNumber(text) {
    if (typeof text !== "string") {
        return null;
    }
    text = text.trim().replace(",", ".");
    if (!/^-?\d+(\.\d+)?$/.test(text)) {
        return null;
    }
    return parseFloat(text);
}
