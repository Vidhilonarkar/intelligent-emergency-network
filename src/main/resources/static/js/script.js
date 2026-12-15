// =======================
// IECN Landing Page
// =======================

function startSimulation() {
    location.href = "/register";
}

// Animated Counters

let total=0;

let services=0;

let operators=0;

let timer=setInterval(function(){

    if(total<100){

        total++;

        document.getElementById("messages").innerHTML=total;

    }

    if(services<5){

        services++;

        document.getElementById("services").innerHTML=services;

    }

    if(operators<3){

        operators++;

        document.getElementById("operators").innerHTML=operators;

    }

    if(total==100){

        clearInterval(timer);

    }

},30);