# Leveling - Sublimation of the Soul / レベリング - 魂の昇華

- [English](#english)
- [日本語](#日本語)

---

## English

### Overview
**Leveling - Sublimation of the Soul** is a lightweight, fully event-driven Minecraft 1.20.1 Forge mod. Defeating enemies grants **Soul Experience** (`sublimation_of_the_soul:soul_exp`) based on the enemy's maximum health. Whenever Soul Experience reaches 1,000, your **Sublimation Count** (`sublimation_of_the_soul:sublimation_count`) increases by 1 and any excess experience is discarded.

### Features
- **Soul Experience & Sublimation:**
  - Defeating a mob grants `Enemy Max Health × (1 / 2 ^ Sublimation Count)` Soul Experience.
  - Reaching `1000` Soul Experience resets Soul Experience to `0` (overflow is discarded) and increments **Sublimation Count** by `1`.
  - Gain rate scales down exponentially (`1.0`, `0.5`, `0.25`, `0.125`, ...) with each Sublimation.
- **Permanent Attribute Buffs per Sublimation:**
  - **Max Health:** `+4` (Flat) and `+5%` (`MULTIPLY_BASE`)
  - **Armor:** `+2` (Flat) and `+5%` (`MULTIPLY_BASE`)
  - **Armor Toughness:** `+1` (Flat) and `+2.5%` (`MULTIPLY_BASE`)
  - **Attack Damage:** `+0.5` (Flat) and `+4%` (`MULTIPLY_BASE`)
- **Zero-Tick Event-Driven Architecture:**
  - No per-tick attribute recalculation or threshold polling.
  - Modifiers are updated only on discrete events (mob kill sublimation, login, respawn, dimension change).
- **Status Command:**
  - Use `/sublimation status` to check your current Sublimation Count, Soul Experience, and EXP multiplier.

### License
GNU General Public License v3.0 (GPL-3.0-only).

### Installation
1. Install **Minecraft 1.20.1** and **Minecraft Forge 47.4.0+**.
2. Place the built `sublimation_of_the_soul-*.jar` into your `mods` folder.
3. Launch the game. Configuration can be adjusted in `config/sublimation_of_the_soul-common.toml` (see [CONFIG.md](CONFIG.md)).

---

## 日本語

### 概要
**Leveling - Sublimation of the Soul** は、軽量で完全イベント駆動型の Minecraft 1.20.1 Forge 用レベリングMODです。敵を倒すたびに、倒した敵の最大体力に応じた「**魂の経験値** (`sublimation_of_the_soul:soul_exp`)」を獲得します。魂の経験値が 1000 以上溜まるたび「**昇華回数** (`sublimation_of_the_soul:sublimation_count`)」が 1 上昇し、ステータスが永続的に強化されます。

### 特徴
- **魂の経験値と昇華システム:**
  - 敵を倒すと `敵の最大体力 × (1 / 2 ^ 昇華回数)` の「魂の経験値」を獲得します。
  - 魂の経験値が `1000` 以上になると「昇華回数」が `1` 増え、経験値は `0` にリセットされます（オーバーフローした分の経験値は破棄されます）。
  - 昇華回数が増えるにつれ、獲得経験値倍率は指数関数的に減少します（`1.0`, `0.5`, `0.25`, `0.125`, ...）。
- **昇華回数ごとの永続Attributeバフ:**
  - **最大HP:** `+4`（加算）および `+5%`（基礎倍率加算 `MULTIPLY_BASE`）
  - **防御力:** `+2`（加算）および `+5%`（基礎倍率加算 `MULTIPLY_BASE`）
  - **防具強度:** `+1`（加算）および `+2.5%`（基礎倍率加算 `MULTIPLY_BASE`）
  - **攻撃力:** `+0.5`（基礎攻撃力加算）および `+4%`（基礎倍率加算 `MULTIPLY_BASE`）
- **完全イベント駆動・低負荷設計:**
  - 毎ティックのバフ再計算や昇華判定を一切行いません。
  - 敵撃破による昇華時、ログイン時、リスポーン時、ディメンション移動時などの離散イベントでのみAttributeを更新します。
- **ステータス確認コマンド:**
  - `/sublimation status` で現在の昇華回数、魂の経験値、獲得経験値倍率を確認できます。

### ライセンス
GNU General Public License v3.0 (GPL-3.0-only)

### 導入方法
1. **Minecraft 1.20.1** および **Minecraft Forge 47.4.0以上** を導入します。
2. ビルドした `sublimation_of_the_soul-*.jar` を `mods` フォルダに配置します。
3. ゲームを起動します。詳細設定は `config/sublimation_of_the_soul-common.toml` から変更できます（詳細は [CONFIG.md](CONFIG.md) を参照）。
