// ======================================
// IECN Dashboard JavaScript
// ======================================


// ----------------------
// Live Clock
// ----------------------

function updateClock() {

    document.getElementById("clock").innerHTML =
        new Date().toLocaleTimeString();

}

setInterval(updateClock, 1000);

updateClock();


// ----------------------
// Load Dashboard
// ----------------------

function loadDashboard() {

    fetch("/api/emergency")

    .then(response => response.json())

    .then(messages => {

        // Total Messages
        document.getElementById("totalMessages").innerHTML =
            messages.length;

        let high = 0;
        let medium = 0;
        let low = 0;

        const table = document.getElementById("tableBody");
        table.innerHTML = "";

        const activity = document.getElementById("activity");
        activity.innerHTML = "";

        messages.forEach(message => {

            if (message.priority === "HIGH")
                high++;
            else if (message.priority === "MEDIUM")
                medium++;
            else
                low++;

            // Emergency Table
            table.innerHTML += `

            <tr>

			    <td>${message.id}</td>
			    <td>${message.sender}</td>
			    <td>${message.receiver}</td>
			    <td>${message.priority}</td>
			    <td>${message.location}</td>
			    <td>${message.title}</td>
			    <td>${message.description}</td>
			

            </tr>

            `;

            // Recent Activity
            activity.innerHTML += `

            <li>

            🚨 ${message.sender} reported
            "${message.title}"
            (${message.priority})

            </li>

            `;

        });

        // ----------------------
        // Statistics
        // ----------------------

        document.getElementById("highPriority").innerHTML = high;

        document.getElementById("queueSize").innerHTML =
            messages.length;

        // ----------------------
        // Latest Emergency
        // ----------------------

        if(messages.length > 0){

            const latest = messages[messages.length - 1];

            document.getElementById("sender").innerHTML =
                latest.sender;

            document.getElementById("receiver").innerHTML =
                latest.receiver;

            document.getElementById("priority").innerHTML =
                latest.priority;

            document.getElementById("location").innerHTML =
                latest.location;

            document.getElementById("title").innerHTML =
                latest.title;

            document.getElementById("description").innerHTML =
                latest.description;

            document.getElementById("time").innerHTML =
                new Date().toLocaleString();

        }

        // ----------------------
        // Progress Bars
        // ----------------------

        const total = messages.length;

        if(total > 0){

            document.getElementById("highBar").style.width =
                (high / total) * 100 + "%";

            document.getElementById("mediumBar").style.width =
                (medium / total) * 100 + "%";

            document.getElementById("lowBar").style.width =
                (low / total) * 100 + "%";

        }
        else{

            document.getElementById("highBar").style.width = "0%";
            document.getElementById("mediumBar").style.width = "0%";
            document.getElementById("lowBar").style.width = "0%";

        }

        // ----------------------
        // Emergency Level
        // ----------------------

        if (high >= 5) {

            document.getElementById("level").innerHTML =
                "🔴 CRITICAL";

        }

        else if (high >= 3) {

            document.getElementById("level").innerHTML =
                "🟠 HIGH";

        }

        else {

            document.getElementById("level").innerHTML =
                "🟢 NORMAL";

        }

    })

    .catch(error => {

        console.log("Unable to load emergency data");

        console.log(error);

    });

}


// ----------------------
// Initial Load
// ----------------------

loadDashboard();


// ----------------------
// Auto Refresh Every 5 Seconds
// ----------------------

setInterval(loadDashboard, 5000);