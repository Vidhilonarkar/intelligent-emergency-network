document.getElementById("emergencyForm").addEventListener("submit", function(e) {

    e.preventDefault();

    const emergency = {

        sender: document.getElementById("sender").value,
        receiver: document.getElementById("receiver").value,
        priority: document.getElementById("priority").value,
        location: document.getElementById("location").value,
        title: document.getElementById("title").value,
        description: document.getElementById("description").value

    };

    fetch("/api/emergency", {

        method: "POST",

        headers: {
            "Content-Type": "application/json"
        },

        body: JSON.stringify(emergency)

    })

    .then(response => {

        if (!response.ok) {
            throw new Error("Failed to submit");
        }

        return response.json();

    })

    .then(data => {

        alert("Emergency submitted successfully!");

        window.location.href = "/dashboard";

    })

    .catch(error => {

        console.error(error);

        alert("Unable to submit emergency.");

    });

});