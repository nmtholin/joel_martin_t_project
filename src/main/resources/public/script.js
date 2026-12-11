class Elements {

    welcomeText = document.querySelector("#welcomeText");
    createCharacterButton = document.querySelector("#createCharacterButton");
    enterNameBox = document.querySelector("#enterName");
    mainMenu = document.querySelector("#mainMenuDiv");
    startButton = document.querySelector("#startButton");

    gamePlayDiv = document.querySelector("#gamePlayDiv");

    runInfoDiv = document.querySelector("#runInfoDiv");
    levelText = document.querySelector("#levelText");
    enemiesKilledText = document.querySelector("#enemiesKilledText");

    playerDiv = document.querySelector("#playerDiv");
    playerName = document.querySelector("#playerName");
    playerImg = document.querySelector("#playerImg");
    playerHealthText = document.querySelector("#playerHealthText");
    playerResourceText = document.querySelector("#playerResourceText");
    playerTakeDamageText = document.querySelector("#playerTakeDamageText");
    actionsDiv = document.querySelector("#actionsDiv");
    offensiveButton = document.querySelector("#offensiveButton");

    playerItemsDiv = document.querySelector("#playerItemsDiv");
    playerArmor = document.querySelector("#armorText");
    playerArmorHpIncrease = document.querySelector("#armorHpStatsText");
    playerArmorRpIncrease = document.querySelector("#armorRpStatsText");
    playerWeapon = document.querySelector("#weaponText");
    playerWeaponDamageRange = document.querySelector("#weaponDamageStatsText");
    playerPotionsDiv = document.querySelector("#playerPotionsDiv");

    enemyDiv = document.querySelector("#enemyDiv");
    enemyHealthText =  document.querySelector("#enemyHealthText");
    enemyName = document.querySelector("#enemyName");
    enemyImg = document.querySelector("#enemyImg");
    enemyTakeDamageText = document.querySelector("#enemyTakeDamageText");

    lootArea = document.querySelector("#lootArea");
    item1 = document.querySelector("#item1");
    item2 = document.querySelector("#item2");
    skipItem = document.querySelector("#skipItem");

    gameOverDiv = document.querySelector("#gameOverDiv");
    gameOverResultText = document.querySelector("#gameOverResultText");
    finalNormalKillsText = document.querySelector("#finalNormalKillsText");
    finalBossKillsText = document.querySelector("#finalBossKillsText");

}

const element = new Elements();
let enemyAlive;

async function call(path, content = null) {
    const response = await fetch(path, {
        method: "POST",
        headers: {"Content-Type": "application/json"},
        body: content
    });

    return await response.json();
}

async function createCharacter() {
    element.welcomeText.classList.add("hidden");
    element.createCharacterButton.remove();
    element.enterNameBox.classList.remove("hidden");
    element.startButton.classList.remove("hidden");
    element.playerDiv.classList.add("characters")
    element.playerDiv.classList.remove("hidden")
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
            body: JSON.stringify({"name": name})
        });

        await start();
    });
}

async function start() {
    await getPlayer();
    element.gamePlayDiv.classList.remove("hidden")
    element.mainMenu.classList.add("hidden");
    element.startButton.classList.add("hidden");
    element.actionsDiv.classList.remove("hidden");
    element.playerItemsDiv.classList.remove("hidden");
    element.enemyDiv.classList.remove("hidden");
    element.enemyDiv.classList.add("characters");
    element.runInfoDiv.classList.remove("hidden");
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
    const data = await call("/updateRunInfo");
    if (data.level === "3" && data.kills === "3") {
        await gameOver("victory");
    } else {
        if (data.kills === "3") {
            await lootDropEquipment();
        } else {
            const random1 = Math.random() * 10;
            if (random1 >= 8) {
                await lootDropEquipment();
            } else {
                await lootDropPotion();
            }
        }
    }
}

async function gameOver(type) {
    if (type === "victory") {
        await call("/incrementKills");
        element.gameOverResultText.textContent = "You win!";
        element.gameOverDiv.style.backgroundColor = "green";
    } else {
        element.gameOverResultText.textContent = "You Died...";
        element.gameOverDiv.style.backgroundColor = "red";
    }
    const totalKills = await call("/totalKills");
    element.playerPotionsDiv.style.pointerEvents = "none";
    element.runInfoDiv.classList.add("hidden");
    element.actionsDiv.classList.add("hidden");
    element.gameOverDiv.classList.remove("hidden");
    element.finalNormalKillsText.textContent = `- Normal kills: ${totalKills.normal}`;
    element.finalBossKillsText.textContent = `- Boss kills: ${totalKills.boss}`;
}

async function lootDropEquipment() {
    const lootData = await call("/loot", "equipment");
    const weapon = lootData.weapon;
    element.item1.textContent = `${weapon.name}: ${weapon.minDamage} - ${weapon.maxDamage} damage`;
    element.item1.style.backgroundColor = lootRarityColor(weapon.rarity);

    const armor = lootData.armor;
    element.item2.textContent = `${armor.name}: +${armor.healthIncrease} HP`;
    if (armor.rarity === "legendary") {
        element.item2.textContent = `${armor.name}: +${armor.healthIncrease} HP, +${armor.resourceIncrease} RP`;
    }

    element.item2.style.backgroundColor = lootRarityColor(armor.rarity);

    element.lootArea.classList.remove("hidden");
    lootListeners(["weapon", weapon.rarity.toLocaleUpperCase()], ["armor", armor.rarity.toLocaleUpperCase()]);
}

async function lootDropPotion() {
    const lootData = await call("/loot", "potion");
    const healthPotion = lootData.healthPotion;
    element.item1.textContent = `${healthPotion.name}(+${healthPotion.restoreAmount} HP)`;
    element.item1.style.backgroundColor = "red";

    const resourcePotion = lootData.resourcePotion;
    element.item2.textContent = `${resourcePotion.name}(+${resourcePotion.restoreAmount} RP)`;
    element.item2.style.backgroundColor = "blue";

    element.lootArea.classList.remove("hidden");
    lootListeners("healthPotion", "resourcePotion");
}

function lootListeners(itemChoice1, itemChoice2) {
    const removeListeners = () => {
        element.item1.removeEventListener("click", onItem1Click);
        element.item2.removeEventListener("click", onItem2Click);
        element.skipItem.removeEventListener("click", onSkipClick);
    };

    const onItem1Click = async () => {
        removeListeners();
        await chooseLoot(itemChoice1);
    }

    const onItem2Click = async () => {
        removeListeners();
        await chooseLoot(itemChoice2);
    }

    const onSkipClick = async () => {
        removeListeners();
        await chooseLoot("skip");
    }

    element.item1.addEventListener("click", onItem1Click);
    element.item2.addEventListener("click", onItem2Click);
    element.skipItem.addEventListener("click", onSkipClick);

}

async function chooseLoot(chosenLoot) {
    await call("/chosenLoot", chosenLoot);
    element.lootArea.classList.add("hidden");
    await updatePlayerPotions();
    await updatePlayerArmor();
    await updatePlayerWeapon();
    await incrementKills();
    await newEnemy();
    await setBackground();
}

function lootRarityColor(rarity) {
    switch (rarity) {
        case "common":
            return "grey";
        case "uncommon":
            return "green";
        case "rare":
            return "purple";
        case "legendary":
            return "orange";
        default:
            return "red";
    }
}

async function updatePlayerHealth() {
    const data = await call("/updatePlayerHealth");
    element.playerHealthText.textContent = `HP: ${data.currentHealth}/${data.maxHealth}`
    if (data.isAlive === "false") {
        await gameOver("defeat");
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
    await updatePlayerHealth();
}

async function updatePlayerWeapon() {
    const data = await call("/updatePlayerWeapon");
    element.playerWeapon.textContent = data.name;
    element.playerWeapon.style.backgroundColor = lootRarityColor(data.rarity);
    const minDamage = data.minDamage;
    const maxDamage = data.maxDamage;
    if (minDamage === maxDamage) {
        element.playerWeaponDamageRange.textContent = `+${minDamage} DMG`;
    } else {
        element.playerWeaponDamageRange.textContent = `+${minDamage}-${maxDamage} DMG`;
    }
}

async function updatePlayerPotions() {
    const data = await call("/updatePlayerPotions");
    const potionsDiv = element.playerPotionsDiv;

    potionsDiv.replaceChildren();

    for (const [name, amount] of Object.entries(data.healthPotions ?? {})) {
        const potionText = document.createElement("h3");
        potionText.textContent = `${name} x${amount}`;
        potionText.style.backgroundColor = "red";
        potionText.classList.add("potions");
        potionsDiv.appendChild(potionText);
        potionText.addEventListener("click", async () => {
            await usePotion(name);
        });
    }

    for (const [name, amount] of Object.entries(data.resourcePotions ?? {})) {
        const potionText = document.createElement("h3");
        potionText.textContent = `${name} x${amount}`;
        potionText.style.backgroundColor = "blue";
        potionText.classList.add("potions");
        potionsDiv.appendChild(potionText);
        potionText.addEventListener("click", async () => {
            await usePotion(name);
        });
    }
}

async function updateEnemyHealth() {
    const data = await call("/updateEnemyHealth");
    element.enemyHealthText.textContent = `HP: ${data.currentHealth}/${data.maxHealth}`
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
    await adjustEnemyImg();
    element.enemyHealthText.textContent = `HP: ${data.enemyHealth}/${data.enemyMaxHealth}`;
    enemyAlive = true;
    await updatePlayerHealth();
    await updateResource();
}

async function adjustEnemyImg() {
    const runInfo = await call("/updateRunInfo");
    element.enemyImg.style.minHeight = "auto";
    element.enemyImg.style.transform = "translateY(0px)translateX(0px)";
    element.enemyImg.style.position = "fixed";
    switch (runInfo.level) {
        case "1": {
            if (runInfo.kills !== "3") {
                element.enemyImg.style.transform = "translateY(10vh)translateX(6vw)";
                element.enemyImg.style.position = "relative";
            } else {
                element.enemyImg.style.minHeight = "70vh";
            }
            break;
        }
        case "2": {
            if (runInfo.kills !== "3") {
                element.enemyImg.style.transform = "translateX(-20px)";
            }
            break;
        }
        case "3": {
            if (runInfo.kills === "3") {
                element.enemyImg.style.minHeight = "70vh";
                element.enemyImg.style.transform = "translateX(-5vw)";
            }
        }
    }
}

async function incrementKills() {
    await call("/incrementKills");
    await updateRunInfo();
}

async function getPlayer() {
    const data = await call("/player");
    element.playerName.textContent = data.playerName;
    element.playerImg.src = data.playerImg;
    element.playerHealthText.textContent = `HP: ${data.playerHealth}/${data.playerMaxHealth}`;
    element.playerResourceText.textContent = `RP: ${data.playerResource}/${data.playerMaxResource}`;
}

async function playerAttack() {
    const data = await call("/playerAction", JSON.stringify({action: "offensive"}));

    element.offensiveButton.classList.add("hidden");

    await updateResource();
    const spellImg = document.createElement("img");
    spellImg.src = data.image;
    element.playerDiv.appendChild(spellImg);
    spellImg.classList.add("fireballTrigger");
    spellImg.addEventListener("animationend", () => {
        spellImg.classList.remove("fireballTrigger");
        element.playerDiv.removeChild(spellImg);
    });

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

    setTimeout(() => {
        element.offensiveButton.classList.remove("hidden");
    }, 2600)

}

async function usePotion(potion) {
    await call("/usePotion", potion);
    await updatePlayerHealth();
    await updateResource();
    await updatePlayerPotions();
}

async function giveUp() {
    await gameOver("defeat");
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
    }
}

async function playAgain() {
    element.gameOverDiv.classList.add("hidden");
    element.gamePlayDiv.classList.add("hidden");
    element.mainMenu.classList.remove("hidden");
    element.playerPotionsDiv.innerHTML = "";
    element.playerPotionsDiv.style.pointerEvents = "auto";
    document.body.style.backgroundImage = `url("images/backgrounds/windows.jpg")`;
    await call("/playAgain");
    await createCharacter();
}