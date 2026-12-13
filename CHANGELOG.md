# Changelog / 変更履歴

## [1.0.0] - 2026-12-13

### English
- Official Release build (`1.0.0`) for Minecraft 1.20.1 Forge.
- Verified event-driven Soul Experience progression, exponential EXP multiplier (`1 / 2^count`), overflow discard at 1000 EXP, and permanent AttributeModifiers.

### 日本語
- Minecraft 1.20.1 Forge 向けの正式リリース版（`1.0.0`）を公開。
- イベント駆動型の魂の経験値獲得、指数関数的倍率（`1 / 2^昇華回数`）、1000到達時のオーバーフロー破棄、永続AttributeModifier付与を検証済み。

## [0.1.0-alpha] - 2026-12-12

### English
- Initial alpha release for Minecraft 1.20.1 Forge.
- Added custom player attributes `sublimation_of_the_soul:soul_exp` and `sublimation_of_the_soul:sublimation_count`.
- Implemented event-driven `LivingDeathEvent` progression with `1 / 2^count` EXP multiplier and 1000 EXP threshold (overflow discarded).
- Implemented event-driven AttributeModifiers for Max Health, Armor, Armor Toughness, and Attack Damage without tick polling.
- Added `/sublimation status` command, common configuration (`sublimation_of_the_soul-common.toml`), and English/Japanese localization.

### 日本語
- Minecraft 1.20.1 Forge 向けの初期アルファ版をリリース。
- カスタムプレイヤーAttribute `sublimation_of_the_soul:soul_exp`（魂の経験値）および `sublimation_of_the_soul:sublimation_count`（昇華回数）を追加。
- `1 / 2^昇華回数` の獲得経験値倍率と、1000到達ごとの昇華判定（オーバーフロー破棄）を `LivingDeathEvent` ベースで実装。
- 毎ティック処理を使わないイベント駆動型のAttributeModifier付与（最大HP・防御力・防具強度・攻撃力）を実装。
- `/sublimation status` コマンド、設定ファイル（`sublimation_of_the_soul-common.toml`）、日英ローカライズを追加。
