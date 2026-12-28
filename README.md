<p align="center"><img src=".github/assets/icon.png" width="96" alt="🦅 Slot for Elytra"></p>

<h1 align="center">🦅 Slot for Elytra</h1>

<p align="center"><b>Wear your chestplate and soar the skies at the same time!</b></p>

<p align="center">
  <img src="https://img.shields.io/badge/version-1.1.2-0A7BBB?style=flat-square&labelColor=555555" alt="version 1.1.2">
  <img src="https://img.shields.io/badge/Minecraft-26.3-62B47A?style=flat-square&labelColor=555555" alt="Minecraft 26.3">
  <img src="https://img.shields.io/badge/loader-Fabric-DBD0B4?style=flat-square&labelColor=38342A" alt="loader Fabric">
  <img src="https://img.shields.io/badge/Java-25-E76F00?style=flat-square&labelColor=555555&logo=openjdk&logoColor=white" alt="Java 25">
  <img src="https://img.shields.io/badge/license-MIT-F1C40F?style=flat-square&labelColor=555555" alt="license MIT">
  <a href="https://github.com/tariksharabaty/o-lib"><img src="https://img.shields.io/badge/requires-O%20Lib-8957E5?style=flat-square&labelColor=555555" alt="requires O Lib"></a>
  <a href="https://modrinth.com/organization/oidioomstudio"><img src="https://img.shields.io/badge/Modrinth-Oidioom%20Studio-1BD96A?style=flat-square&labelColor=555555&logo=modrinth&logoColor=white" alt="Modrinth Oidioom Studio"></a>
  <a href="https://oidioom.com"><img src="https://img.shields.io/badge/by-Oidioom-0D1117?style=flat-square&labelColor=555555" alt="by Oidioom"></a>
</p>

<p align="center"><a href="#-english">🇬🇧 English</a> · <a href="#-türkçe">🇹🇷 Türkçe</a></p>

---

## 🇬🇧 English

> [!IMPORTANT]
> Requires **[O Lib](https://github.com/tariksharabaty/o-lib)** and **Fabric API**.

No more painful compromises between armor defense and aerial mobility. **Slot for Elytra** adds a dedicated equipment slot directly to your survival and creative inventory, letting you wear a protective Chestplate while keeping your Elytra wings equipped and ready to take flight at any moment.

---

## ✨ Key Features

- 🦅 **Dedicated Elytra Slot:** A clean slot integrated into the player inventory side panel.
- 🛡️ **Full Armor Protection + Full Flight:** Keep your Netherite Chestplate on while seamlessly jumping into flight.
- 🧥 **Hide Cape Under Wings (Configurable):** Automatically tucks away your player cape when wings are equipped to prevent awkward model clipping.
- 💾 **Vanilla EquipmentSlot.BODY Integration:** Built seamlessly on top of modern Minecraft's native body slot architecture (`slot 41`) and modern `DataComponents.GLIDER`.
- 🔄 **Creative & Survival Sync:** Full support for quick-move (Shift-Click), hotbar swaps, and creative inventory tabs.
- ⚙️ **Configurable in O Lib:** Easily toggle the inventory slot panel and cape visibility live in-game.

---

## ⚙️ In-Game Configuration

Open settings via **ModMenu** or the **O Lib** hotkey:
- `showInventoryPanel`: Show/hide the extra Elytra slot on the inventory side panel.
- `hideCapeUnderElytra`: Hide the player cape when wearing wings in the dedicated slot.

---

## 📥 Installation

1. Install **Minecraft 26.3** with **Fabric Loader**.
2. Install **Fabric API**.
3. Install **O Lib** (required core library).
4. Drop `slot-for-elytra-1.1.2-mc26.3.jar` into your `mods` folder.

---

## ⬇️ Download

- **Modrinth:** [Oidioom Studio](https://modrinth.com/organization/oidioomstudio)
- **GitHub Releases:** [`slot-for-elytra-1.1.2-mc26.3.jar`](../../releases/latest)

## 🔨 Building from source

Requires **JDK 25**.

```bash
# 1) O Lib is a dependency — publish it to your local Maven first
git clone https://github.com/tariksharabaty/o-lib.git
(cd o-lib && ./gradlew publishToMavenLocal)

# 2) build this mod
./gradlew build
# output: build/libs/slot-for-elytra-1.1.2-mc26.3.jar
```

## 📄 License

[MIT](LICENSE) © 2026 Oidioom / Tarek Sharabaty

---

## 🇹🇷 Türkçe

**Göğüs zırhınızı giyin ve aynı anda gökyüzünde süzülün!**

> [!IMPORTANT]
> **[O Lib](https://github.com/tariksharabaty/o-lib)** ve **Fabric API** gerektirir.

### ✨ Özellikler

- Envanter yan panelinde özel Elytra slotu
- Tam zırh koruması + tam uçuş
- Kanatlar takılıyken pelerini gizleme (ayarlanabilir)
- Vanilla EquipmentSlot.BODY altyapısı üzerine kurulu
- Yaratıcı ve hayatta kalma modu senkronu, O Lib ile ayar

### 📥 Kurulum

1. **Minecraft 26.3** için **Fabric Loader** kurun.
2. **Fabric API** ve **O Lib** modlarını `mods` klasörüne ekleyin.
3. `slot-for-elytra-1.1.2-mc26.3.jar` dosyasını `mods` klasörüne atın ve oyunu başlatın.

### ⬇️ İndir

- **Modrinth:** [Oidioom Studio](https://modrinth.com/organization/oidioomstudio)
- **GitHub Releases:** [`slot-for-elytra-1.1.2-mc26.3.jar`](../../releases/latest)

### 📄 Lisans

[MIT](LICENSE) © 2026 Oidioom / Tarek Sharabaty

---

<p align="center"><a href="https://github.com/oidioom"><img src=".github/assets/oidioom-logo.svg" width="44" alt="Oidioom"></a></p>
<p align="center"><b>by <a href="https://github.com/oidioom">Oidioom</a> — <a href="https://l.oidioom.com/tariksby">Tarek Sharabaty</a></b><br>
<a href="https://oidioom.com">oidioom.com</a> · <a href="https://github.com/oidioom">@oidioom</a> · <a href="https://modrinth.com/organization/oidioomstudio">Modrinth</a> · <a href="https://gear.oidioom.com">Gear</a> · <a href="https://www.instagram.com/oidioom">Instagram</a> · <a href="https://l.oidioom.com/tariksby">Tarek Sharabaty</a></p>
