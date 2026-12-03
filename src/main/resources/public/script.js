class Elements {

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
    actionsDiv = document.querySelector("#actionsDiv");

    playerItemsDiv = document.querySelector("#playerItemsDiv");
    playerArmor = document.querySelector("#armorText");
    playerArmorHpIncrease = document.querySelector("#armorHpStatsText");
    playerArmorRpIncrease = document.querySelector("#armorRpStatsText");
    playerWeapon = document.querySelector("#weaponText");
    playerWeaponDamageRange = document.querySelector("#weaponDamageStatsText");
    playerWeaponRpIncreaseText = document.querySelector("#weaponRpStatsText");
    playerPotionsDiv = document.querySelector("#playerPotionsDiv");

    enemyDiv = document.querySelector("#enemyDiv");
    enemyHealthText =  document.querySelector("#enemyHealthText");
    enemyName = document.querySelector("#enemyName");
    enemyImg = document.querySelector("#enemyImg");
    enemyTakeDamageText = document.querySelector("#enemyTakeDamageText");

    lootArea = document.querySelector("#lootArea");
    lootLabel = document.querySelector("#lootLabel");
    item1 = document.querySelector("#item1");
    item2 = document.querySelector("#item2");
}

const element = new Elements();
let enemyAlive;
let playerAlive;

async function call(path, content = null) {
    const response = await fetch(path, {
        method: "POST",
        headers: {"Content-Type": "application/json"},
        body: content
    });

    return await response.json();
}

async function createCharacter() {
    element.createCharacterButton.remove();
    element.enterNameBox.classList.remove("hidden");
    element.startButton.classList.remove("hidden");
    element.playerDiv.classList.add("characters")
    element.playerDiv.classList.remove("hidden")
    element.enemyImg.src = "images/player/warrior.png"
    element.enemyDiv.classList.remove("hidden");
    element.enemyDiv.classList.add("characters")
    element.startButton.addEventListener("click", async () => {
        let name;
        if (element.enterNameBox.value !== "") {
            name = element.enterNameBox.value;
        } else {
            name = "The nameless";
        }
        await fetch("/createCharacter", {
            method: "POST",
            headers: {"Content-Type": "application/json"},
            body: JSON.stringify({"name": name, "class": "mage"})
        });

        // await call("/createCharacter", JSON.stringify({"name": name, "class": "mage"}));

        await start();
    });
}

async function start() {
    await getPlayer();
    playerAlive = true;
    element.gamePlayDiv.classList.remove("hidden")
    element.mainMenu.classList.add("hidden");
    element.startButton.classList.add("hidden");
    element.actionsDiv.classList.remove("hidden");
    element.playerItemsDiv.classList.remove("hidden");
    element.levelText.style.visibility = "visible";
    element.enemiesKilledText.style.visibility = "visible";
    await newEnemy();
    await update();
    await setBackground();
}

async function setBackground() {
    const data = await call("/background");
    document.body.style.backgroundImage = `url("${data.bgImg}")`;
}

async function update() {
    await updateRunInfo();
    await updatePlayerHealth();
    await updateResource();
    await updatePlayerArmor();
    await updatePlayerWeapon();
    await updateEnemyHealth();
}

async function defeatedEnemy() {
    const killData = await call("/updateRunInfo");
    const lootData = await call("/loot");

    if (killData.kills === "3") {
        const weapon = lootData.weapon;
        element.item1.textContent = `${weapon.name}: ${weapon.minDamage} - ${weapon.maxDamage} damage`;
        element.item1.style.backgroundColor = lootRarityColor(weapon.rarity);

        const armor = lootData.armor;
        element.item2.textContent = `${armor.name}: +${armor.healthIncrease} HP`;
        element.item2.style.backgroundColor = lootRarityColor(armor.rarity);

        element.lootArea.classList.remove("hidden");

        element.item1.addEventListener("click", async () => {
            await call("/chosenLoot", "weapon");
            await updatePlayerWeapon();
            element.lootArea.classList.add("hidden");
            await newEnemy();
            await setBackground();
        });

        element.item2.addEventListener("click", async () => {
            await call("/chosenLoot", "armor");
            await updatePlayerArmor();
            element.lootArea.classList.add("hidden");
            await newEnemy();
            await setBackground();
        });
    } else {
        const healthPotion = lootData.healthPotion;
        element.item1.textContent = `${healthPotion.name}(+${healthPotion.restoreAmount} HP)`;
        element.item1.style.backgroundColor = "red";

        const resourcePotion = lootData.resourcePotion;
        element.item2.textContent = `${resourcePotion.name}(+${resourcePotion.restoreAmount} RP)`;
        element.item2.style.backgroundColor = "blue";

        element.lootArea.classList.remove("hidden");

        element.item1.addEventListener("click", async () => {
            await call("/chosenLoot", "healthPotion");
            element.lootArea.classList.add("hidden");
            await updatePlayerPotions();
            await newEnemy();
            await setBackground();
        });

        element.item2.addEventListener("click", async () => {
            await call("/chosenLoot", "resourcePotion");
            element.lootArea.classList.add("hidden");
            await updatePlayerPotions();
            await newEnemy();
            await setBackground();
        });
    }
}

function lootRarityColor(rarity) {
    switch (rarity) {
        case "common":
            return "grey";
        case "uncommon":
            return "green";
        case "rare":
            return "yellow";
        case "epic":
            return "purple";
        case "legendary":
            return "orange";
        default:
            return "red";
    }
}

async function updatePlayerHealth() {
    const data = await call("/updatePlayerHealth");
    element.playerHealthText.textContent = `HP ${data.currentHealth}/${data.maxHealth}`
    if (data.isAlive === "false") {
        playerAlive = false;
        // todo add death logic
    }
}

async function updateResource() {
    const data = await call("/updateResource");
    element.playerResourceText.textContent = `RP: ${data.currentResource}/${data.maxResource}`;
}

async function updatePlayerArmor() {
    const data = await call("/updatePlayerArmor");
    element.playerArmor.textContent = data.name;
    element.playerArmor.style.backgroundColor = lootRarityColor(data.rarity);
    const hpIncrease = data.healthIncrease;
    const rpIncrease = data.resourceIncrease;
    if (hpIncrease !== "0") {
        element.playerArmorHpIncrease.textContent = `+${hpIncrease} HP`;
    }
    if (rpIncrease !== "0") {
        element.playerArmorRpIncrease.textContent = `+${rpIncrease} RP`;
    }
}

async function updatePlayerWeapon() {
    const data = await call("/updatePlayerWeapon");
    element.playerWeapon.textContent = data.name;
    element.playerWeapon.style.backgroundColor = lootRarityColor(data.rarity);
    const minDamage = data.minDamage;
    const maxDamage = data.maxDamage;
    const rpIncrease = data.resourceIncrease;
    if (minDamage === maxDamage) {
        element.playerWeaponDamageRange.textContent = `+${minDamage} DMG`;
    } else {
        element.playerWeaponDamageRange.textContent = `+${minDamage}-${maxDamage} DMG`;
    }
    if (rpIncrease !== "0" && rpIncrease !== "null") {
        element.playerWeaponRpIncreaseText.textContent = `+${rpIncrease} RP`;
    }
}

async function updatePlayerPotions() {
    const data = await call("/updatePlayerPotions");
    const container = element.playerPotionsDiv;

    container.replaceChildren();

    for (const [name, amount] of Object.entries(data.healthPotions ?? {})) {
        const potionText = document.createElement("h3");
        potionText.textContent = `${name} x${amount}`;
        potionText.style.backgroundColor = "red";
        potionText.classList.add("potions");
        container.appendChild(potionText);
        potionText.addEventListener("click", async () => {
            await usePotion(name);
        });
    }

    for (const [name, amount] of Object.entries(data.resourcePotions ?? {})) {
        const potionText = document.createElement("h3");
        potionText.textContent = `${name} x${amount}`;
        potionText.style.backgroundColor = "blue";
        potionText.classList.add("potions");
        container.appendChild(potionText);
        potionText.addEventListener("click", async () => {
            await usePotion(name);
        });
    }
}

async function updateEnemyHealth() {
    const data = await call("/updateEnemyHealth");
    element.enemyHealthText.textContent = `HP ${data.currentHealth}/${data.maxHealth}`
    if (data.isAlive === "false") {
        enemyAlive = false;
    }
}

async function updateRunInfo() {
    const data = await call("/updateRunInfo");
    element.levelText.textContent = `Level: ${data.level}`;
    element.enemiesKilledText.textContent = `Enemies killed: ${data.kills}`;
}

async function newEnemy() {
    const data = await call("/newEnemy");
    element.enemyName.textContent = data.enemyName;
    element.enemyImg.src = data.enemyImg;
    element.enemyHealthText.textContent = `HP: ${data.enemyHealth}/${data.enemyMaxHealth}`;
    enemyAlive = true;
}

async function incrementKills() {
    const data = await call("/incrementKills");
}

async function getPlayer() {
    const data = await call("/player");
    element.playerName.textContent = data.playerName;
    element.playerImg.src = data.playerImg;
    element.playerHealthText.textContent = `HP: ${data.playerHealth}/${data.playerMaxHealth}`;
    element.playerResourceText.textContent = `RP: ${data.playerResource}/${data.playerMaxResource}`;
}

async function offensiveSpell() {
    const data = await call("/playerAction", JSON.stringify({action: "offensive"}))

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
        updateEnemyHealth();
        setTimeout(() => enemyAttack(), 700);
    }, 700);

}

async function defensiveSpell() {

}

async function usePotion(potion) {
    await call("/usePotion", potion);
    await updatePlayerPotions();
}

async function giveUp() {

}

async function enemyAttack() {
    if (enemyAlive) {
        const data = await call("/enemyAction")

        element.enemyDiv.style.zIndex = 1;
        element.enemyImg.classList.add("enemyAttackTrigger");
        element.enemyImg.addEventListener("animationend", () =>
            element.enemyImg.classList.remove("enemyAttackTrigger"));

        setTimeout(() => {
            element.playerTakeDamageText.textContent = `-${data.damage}`;
            element.playerTakeDamageText.classList.add("damageTextAnimation");
            element.playerTakeDamageText.addEventListener("animationend", () =>
                element.playerTakeDamageText.classList.remove("damageTextAnimation"));
            updatePlayerHealth();
            element.enemyDiv.style.zIndex = 0;
            setTimeout(() => {
                element.playerTakeDamageText.textContent = "";
            }, 700);
        }, 500);
    } else {
        element.enemyHealthText.textContent = "Dead";
        await defeatedEnemy();
        await incrementKills();
        await updateRunInfo();
    }
}