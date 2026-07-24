async function reviewCode() {

    const code = document.getElementById("code").value;
    const language = document.getElementById("language").value;

    const response = await fetch("/ai/review", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({
            code: code,
            language: language
        })
    });

    if (!response.ok) {
        document.getElementById("result").textContent =
            "Error: " + response.status;
        return;
    }

    const data = await response.json();

    document.getElementById("result").textContent =
        data.review.replace(/\\n/g, "\n");
}