// Page 2. Checks the form before it is sent and draws the area.
const R_MIN = 2;
const R_MAX = 5;
// a plain decimal number with at most 10 digits after the dot
const NUMBER = /^-?\d+(\.\d{1,10})?$/;

const form = document.getElementById("pointForm");
const yInput = document.getElementById("y");
const rInput = document.getElementById("r");
const canvas = document.getElementById("graph");
const ctx = canvas.getContext("2d");
const graphMessage = document.getElementById("graphMessage");

const SIZE = canvas.width;
const CENTER = SIZE / 2;

const SCALE = CENTER / 6;
const toPx = (x) => CENTER + x * SCALE;
const toPy = (y) => CENTER - y * SCALE;

let leaving = false;
window.addEventListener("pageshow", () => {
    leaving = false;
});

function readNumber(input, name, min, max) {
    const text = input.value.trim().replace(",", ".");
    if (!NUMBER.test(text)) {
        return { error: `${name} must be a number like 1.5, with at most 10 decimal places.` };
    }
    const value = Number(text);
    if (!(value > min && value < max)) {
        return { error: `${name} must be greater than ${min} and less than ${max}.` };
    }
    return { text, value };
}


form.addEventListener("submit", (event) => {
    const xChosen = form.querySelector('input[name="x"]:checked') !== null;
    const y = readNumber(yInput, "Y", -3, 3);
    const r = readNumber(rInput, "R", R_MIN, R_MAX);

    document.getElementById("errorX").textContent = xChosen ? "" : "Choose at least one X value.";
    document.getElementById("errorY").textContent = y.error ?? "";
    document.getElementById("errorR").textContent = r.error ?? "";
    yInput.classList.toggle("invalid", y.error !== undefined);
    rInput.classList.toggle("invalid", r.error !== undefined);

    if (leaving || !xChosen || y.error || r.error) {
        event.preventDefault();
        return;
    }
    yInput.value = y.text;
    rInput.value = r.text;
    leaving = true;
});


const points = Array.from(document.querySelectorAll("#results tr[data-x]"), (row) => ({
    x: Number(row.dataset.x),
    y: Number(row.dataset.y),
    r: Number(row.dataset.r),
    hit: row.dataset.hit === "true",
}));


const ratio = window.devicePixelRatio;
canvas.width = SIZE * ratio;
canvas.height = SIZE * ratio;
canvas.style.width = `${SIZE}px`;
canvas.style.height = `${SIZE}px`;
ctx.scale(ratio, ratio);

function drawArea(r) {
    const rPx = r * SCALE;
    ctx.fillStyle = "rgba(47, 91, 211, 0.3)";
    ctx.beginPath();
    // quadrant I, triangle.
    ctx.moveTo(CENTER, CENTER);
    ctx.lineTo(CENTER, CENTER - rPx);
    ctx.lineTo(CENTER + rPx / 2, CENTER);
    // quadrant III, quarter circle.
    ctx.moveTo(CENTER, CENTER);
    ctx.arc(CENTER, CENTER, rPx, Math.PI / 2, Math.PI);
    // quadrant IV,  square.
    ctx.rect(CENTER, CENTER, rPx, rPx);
    ctx.fill();
}

function drawAxes() {
    ctx.strokeStyle = "#1b1f24";
    ctx.fillStyle = "#1b1f24";
    ctx.font = "12px sans-serif";
    ctx.textAlign = "center";
    ctx.beginPath();
    ctx.moveTo(0, CENTER);
    ctx.lineTo(SIZE, CENTER);
    ctx.moveTo(CENTER, SIZE);
    ctx.lineTo(CENTER, 0);
    for (let i = -5; i <= 5; i++) {
        if (i === 0) {
            continue;
        }
        ctx.moveTo(toPx(i), CENTER - 4);
        ctx.lineTo(toPx(i), CENTER + 4);
        ctx.moveTo(CENTER - 4, toPy(i));
        ctx.lineTo(CENTER + 4, toPy(i));
        ctx.fillText(String(i), toPx(i), CENTER + 18);
        ctx.fillText(String(i), CENTER - 16, toPy(i) + 4);
    }
    ctx.stroke();
    ctx.fillText("x", SIZE - 8, CENTER - 10);
    ctx.fillText("y", CENTER + 12, 10);
}

function drawRLabels(r) {
    ctx.fillStyle = "#2f5bd3";
    for (const [value, text] of [[-r, "-R"], [-r / 2, "-R/2"], [r / 2, "R/2"], [r, "R"]]) {
        ctx.fillText(text, toPx(value), CENTER - 8);
        ctx.fillText(text, CENTER + 22, toPy(value) + 4);
    }
}

function drawPoints(r) {
    for (const point of points) {
        ctx.globalAlpha = r === undefined || point.r === r ? 1 : 0.3;
        ctx.fillStyle = point.hit ? "#1f7a45" : "#c0392b";
        ctx.beginPath();
        ctx.arc(toPx(point.x), toPy(point.y), 4, 0, 2 * Math.PI);
        ctx.fill();
    }
    ctx.globalAlpha = 1;
}

function redraw() {
    const r = readNumber(rInput, "R", R_MIN, R_MAX);
    ctx.clearRect(0, 0, SIZE, SIZE);
    if (!r.error) {
        drawArea(r.value);
    }
    drawAxes();
    if (!r.error) {
        drawRLabels(r.value);
    }
    drawPoints(r.value);
    graphMessage.textContent = r.error ? `Enter R between ${R_MIN} and ${R_MAX} to see the area.` : "";
}

const round2 = (value) => (Math.round(value * 100) / 100).toFixed(2);

canvas.addEventListener("click", (event) => {
    const r = readNumber(rInput, "R", R_MIN, R_MAX);
    if (r.error) {
        graphMessage.textContent = `Enter R between ${R_MIN} and ${R_MAX} before clicking the graph.`;
        return;
    }
    if (leaving) {
        return;
    }
    const url = new URL(canvas.dataset.clickUrl, window.location.href);
    url.searchParams.set("x", round2((event.offsetX - CENTER) / SCALE));
    url.searchParams.set("y", round2((CENTER - event.offsetY) / SCALE));
    url.searchParams.set("r", r.text);
    leaving = true;
    window.location.assign(url.href);
});

rInput.addEventListener("input", redraw);
redraw();
