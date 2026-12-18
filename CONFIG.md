# Configuration Guide / コンフィグ設定ガイド

File path / ファイルパス: `config/sublimation_of_the_soul-common.toml`

---

## English

### `[progression]`
| Key | Type | Default | Description |
| :--- | :--- | :--- | :--- |
| `sublimationThreshold` | Double | `800.0` | Soul Experience required to trigger one Sublimation (excess EXP is discarded). |
| `onlyHostileMobs` | Boolean | `false` | If `true`, only hostile mobs (`Enemy`) grant Soul Experience. |
| `notifyOnSublimation` | Boolean | `true` | If `true`, displays an action bar notification and plays a sound on Sublimation. |
| `keepProgressOnDeath` | Boolean | `true` | If `true`, preserves Soul Experience and Sublimation Count across player death. |

### `[modifiers]`
| Key | Type | Default | Description |
| :--- | :--- | :--- | :--- |
| `maxHealthFlatPerSublimation` | Double | `10.0` | Flat Max Health bonus per Sublimation. |
| `maxHealthPercentPerSublimation` | Double | `0.20` | Percentage Max Health bonus (`MULTIPLY_BASE`) per Sublimation (`0.20` = +20%). |
| `armorFlatPerSublimation` | Double | `10.0` | Flat Armor bonus per Sublimation. |
| `armorPercentPerSublimation` | Double | `0.20` | Percentage Armor bonus (`MULTIPLY_BASE`) per Sublimation (`0.20` = +20%). |
| `armorToughnessFlatPerSublimation` | Double | `10.0` | Flat Armor Toughness bonus per Sublimation. |
| `armorToughnessPercentPerSublimation` | Double | `0.20` | Percentage Armor Toughness bonus (`MULTIPLY_BASE`) per Sublimation (`0.20` = +20%). |
| `attackDamageFlatPerSublimation` | Double | `5.0` | Flat Attack Damage bonus per Sublimation. |
| `attackDamagePercentPerSublimation` | Double | `0.20` | Percentage Attack Damage bonus (`MULTIPLY_BASE`) per Sublimation (`0.20` = +20%). |
| `allStatsTotalPercentPerSublimation` | Double | `0.10` | All-stats total percentage bonus (`MULTIPLY_TOTAL`) applied to Max Health, Armor, Armor Toughness, and Attack Damage per Sublimation (`0.10` = +10%). |

---

## 日本語

### `[progression]`
| 設定項目 | 型 | デフォルト値 | 説明 |
| :--- | :--- | :--- | :--- |
| `sublimationThreshold` | Double | `800.0` | 1回の昇華に必要な魂の経験値（超過分は破棄されます）。 |
| `onlyHostileMobs` | Boolean | `false` | `true` の場合、敵対モブ（`Enemy`）を倒した時のみ魂の経験値を獲得します。 |
| `notifyOnSublimation` | Boolean | `true` | `true` の場合、昇華時にアクションバー通知と効果音を再生します。 |
| `keepProgressOnDeath` | Boolean | `true` | `true` の場合、プレイヤー死亡後のリスポーン時も魂の経験値と昇華回数を保持します。 |

### `[modifiers]`
| 設定項目 | 型 | デフォルト値 | 説明 |
| :--- | :--- | :--- | :--- |
| `maxHealthFlatPerSublimation` | Double | `10.0` | 昇華1回あたりの最大HP加算値。 |
| `maxHealthPercentPerSublimation` | Double | `0.20` | 昇華1回あたりの最大HP割合加算値（`MULTIPLY_BASE`、`0.20` = +20%）。 |
| `armorFlatPerSublimation` | Double | `10.0` | 昇華1回あたりの防御力加算値。 |
| `armorPercentPerSublimation` | Double | `0.20` | 昇華1回あたりの防御力割合加算値（`MULTIPLY_BASE`、`0.20` = +20%）。 |
| `armorToughnessFlatPerSublimation` | Double | `10.0` | 昇華1回あたりの防具強度加算値。 |
| `armorToughnessPercentPerSublimation` | Double | `0.20` | 昇華1回あたりの防具強度割合加算値（`MULTIPLY_BASE`、`0.20` = +20%）。 |
| `attackDamageFlatPerSublimation` | Double | `5.0` | 昇華1回あたりの基礎攻撃力加算値。 |
| `attackDamagePercentPerSublimation` | Double | `0.20` | 昇華1回あたりの攻撃力割合加算値（`MULTIPLY_BASE`、`0.20` = +20%）。 |
| `allStatsTotalPercentPerSublimation` | Double | `0.10` | 昇華1回あたりに最大HP・防御力・防具強度・攻撃力の4ステータスへ付与する全ステータス乗算補正（`MULTIPLY_TOTAL`、`0.10` = +10%）。 |
