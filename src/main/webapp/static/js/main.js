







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
