class Elements {
    backgroundImage = document.body.style.backgroundImage;

    createCharacterButton = document.querySelector("#createCharacterButton");
    enterNameBox = document.querySelector("#enterName");
    mainMenu = document.querySelector("#mainMenuDiv");
    startButton = document.querySelector("#startButton");

    gamePlayDiv = document.querySelector("#gamePlayDiv");

    levelText = document.querySelector("#levelText");
    enemiesKilledText = document.querySelector("#enemiesKilledText");

    playerDiv = document.querySelector("#playerDiv");
    playerName = document.querySelector("#playerName");
    playerImg = document.querySelector("#playerImg");
    playerHealthText = document.querySelector("#playerHealthText");
    playerResourceText = document.querySelector("#playerResourceText");
    playerTakeDamageText = document.querySelector("#playerTakeDamageText");

    enemyDiv = document.querySelector("#enemyDiv");
    enemyHealthText =  document.querySelector("#enemyHealthText");
    enemyName = document.querySelector("#enemyName");
    enemyImg = document.querySelector("#enemyImg");
    enemyTakeDamageText = document.querySelector("#enemyTakeDamageText");
}

const element = new Elements();

async function createCharacter() {
    element.createCharacterButton.remove();
    element.enterNameBox.classList.remove("hidden");
    element.startButton.classList.remove("hidden");
    element.playerDiv.classList.add("characters")
    element.playerDiv.classList.remove("hidden")
    element.enemyImg.src = "images/player/warrior.png"
    element.enemyDiv.classList.remove("hidden");
    element.enemyDiv.classList.add("characters")
    let name;
    element.startButton.addEventListener("click", () => {
        while (name == null) {
            name = element.startButton.textContent;
        }
    });

}

async function start() {
    await getPlayer();
    await getEnemy();
    await setBackground();
    element.gamePlayDiv.classList.remove("hidden")
    element.mainMenu.classList.add("hidden");
    element.startButton.classList.add("hidden");
    const response = await fetch("/update", {
        method: "POST",
        headers: {"Content-Type": "application/json"}
    });
    const data = await response.json();
    element.levelText.textContent = `Level: ${data.level}`;
    element.levelText.style.visibility = "visible";
    element.enemiesKilledText.textContent = `Enemies killed: ${data.killed}`;
    element.enemiesKilledText.style.visibility = "visible";
}

async function setBackground() {
    const response = await fetch("/background", {
        method: "POST",
        headers: {"Content-Type": "text/plain"}
    })
    const data = await response.text();
    element.backgroundImage = `url(${data})`;
}

async function update() {
    const response = await fetch("/update", {
        method: "POST",
        headers: {"Content-Type": "application/json"}
    });
    const data = await response.json();
    element.playerHealthText.textContent = `HP: ${data.playerHealth}/${data.playerMaxHealth}`;
    element.playerResourceText.textContent = `RP: ${data.playerResource}/${data.playerMaxResource}`;
    element.enemyHealthText.textContent = `HP: ${data.enemyHealth}/${data.enemyMaxHealth}`;
}

async function updateResource() {
    const response = await fetch("/update", {
        method: "POST",
        headers: {"Content-Type": "application/json"}
    });
    const data = await response.json();
    element.playerResourceText.textContent = `RP: ${data.playerResource}/${data.playerMaxResource}`;
}

async function getEnemy() {
    const response = await fetch("/enemy", {
        method: "POST",
        headers: {"Content-Type": "application/json"}
    });
    const data = await response.json();
    element.enemyName.textContent = data.enemyName;
    element.enemyImg.src = data.enemyImg;
    element.enemyHealthText.textContent = `HP: ${data.enemyHealth}/${data.enemyMaxHealth}`;
}

async function getPlayer() {
    const response = await fetch("/player", {
        method: "POST",
        headers: {"Content-Type": "application/json"}
    });
    const data = await response.json();
    element.playerName.textContent = data.playerName;
    element.playerImg.src = data.playerImg;
    element.playerHealthText.textContent = `HP: ${data.playerHealth}/${data.playerMaxHealth}`;
    element.playerResourceText.textContent = `RP: ${data.playerResource}/${data.playerMaxResource}`;
}

async function offensiveSpell() {
    const response = await fetch("/playerAction", {
        method: "POST",
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify({action: "offensive"})
    });
    const data = await response.json();

    if (data.spell === "Fireball") {
        await updateResource();
        const spellImg = document.createElement("img");
        spellImg.src = data.image;
        element.playerDiv.appendChild(spellImg);
        spellImg.classList.add("fireballTrigger");
        spellImg.addEventListener("animationend", () => {
            spellImg.classList.remove("fireballTrigger");
            element.playerDiv.removeChild(spellImg);
        });
    }

    setTimeout(() => {
        element.enemyTakeDamageText.textContent = `-${data.damage}`;
        element.enemyTakeDamageText.classList.add("damageTextAnimation");
        element.enemyTakeDamageText.addEventListener("animationend", () =>
            element.enemyTakeDamageText.classList.remove("damageTextAnimation"));
        setTimeout(() => {
            element.enemyTakeDamageText.textContent = "";
        }, 700);
        update();
        setTimeout(() => enemyAttack(), 700);
    }, 700);

}

async function defensiveSpell() {

}

async function giveUp() {

}

async function enemyAttack() {
    const response = await fetch("/enemyAction", {
        method: "POST",
        headers: {"Content-Type": "application/json"},
    });
    const data = await response.json();

    element.enemyDiv.style.zIndex = 1;
    element.enemyImg.classList.add("enemyAttackTrigger");
    element.enemyImg.addEventListener("animationend", () =>
        element.enemyImg.classList.remove("enemyAttackTrigger"));

    setTimeout(() => {
        element.playerTakeDamageText.textContent = `-${data.damage}`;
        element.playerTakeDamageText.classList.add("damageTextAnimation");
        element.playerTakeDamageText.addEventListener("animationend", () =>
            element.playerTakeDamageText.classList.remove("damageTextAnimation"));
        update();
        element.enemyDiv.style.zIndex = 0;
        setTimeout(() => {
            element.playerTakeDamageText.textContent = "";
        }, 700);
    }, 500);


}