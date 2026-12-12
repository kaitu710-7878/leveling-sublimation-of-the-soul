# Configuration Guide / コンフィグ設定ガイド

File path / ファイルパス: `config/sublimation_of_the_soul-common.toml`

---

## English

### `[progression]`
| Key | Type | Default | Description |
| :--- | :--- | :--- | :--- |
| `sublimationThreshold` | Double | `1000.0` | Soul Experience required to trigger one Sublimation (excess EXP is discarded). |
| `onlyHostileMobs` | Boolean | `false` | If `true`, only hostile mobs (`Enemy`) grant Soul Experience. |
| `notifyOnSublimation` | Boolean | `true` | If `true`, displays an action bar notification and plays a sound on Sublimation. |
| `keepProgressOnDeath` | Boolean | `true` | If `true`, preserves Soul Experience and Sublimation Count across player death. |

### `[modifiers]`
| Key | Type | Default | Description |
| :--- | :--- | :--- | :--- |
| `maxHealthFlatPerSublimation` | Double | `4.0` | Flat Max Health bonus per Sublimation. |
| `maxHealthPercentPerSublimation` | Double | `0.05` | Percentage Max Health bonus (`MULTIPLY_BASE`) per Sublimation (`0.05` = +5%). |
| `armorFlatPerSublimation` | Double | `2.0` | Flat Armor bonus per Sublimation. |
| `armorPercentPerSublimation` | Double | `0.05` | Percentage Armor bonus (`MULTIPLY_BASE`) per Sublimation (`0.05` = +5%). |
| `armorToughnessFlatPerSublimation` | Double | `1.0` | Flat Armor Toughness bonus per Sublimation. |
| `armorToughnessPercentPerSublimation` | Double | `0.025` | Percentage Armor Toughness bonus (`MULTIPLY_BASE`) per Sublimation (`0.025` = +2.5%). |
| `attackDamageFlatPerSublimation` | Double | `0.5` | Flat Attack Damage bonus per Sublimation. |
| `attackDamagePercentPerSublimation` | Double | `0.04` | Percentage Attack Damage bonus (`MULTIPLY_BASE`) per Sublimation (`0.04` = +4%). |

---

## 日本語

### `[progression]`
| 設定項目 | 型 | デフォルト値 | 説明 |
| :--- | :--- | :--- | :--- |
| `sublimationThreshold` | Double | `1000.0` | 1回の昇華に必要な魂の経験値（超過分は破棄されます）。 |
| `onlyHostileMobs` | Boolean | `false` | `true` の場合、敵対モブ（`Enemy`）を倒した時のみ魂の経験値を獲得します。 |
| `notifyOnSublimation` | Boolean | `true` | `true` の場合、昇華時にアクションバー通知と効果音を再生します。 |
| `keepProgressOnDeath` | Boolean | `true` | `true` の場合、プレイヤー死亡後のリスポーン時も魂の経験値と昇華回数を保持します。 |

### `[modifiers]`
| 設定項目 | 型 | デフォルト値 | 説明 |
| :--- | :--- | :--- | :--- |
| `maxHealthFlatPerSublimation` | Double | `4.0` | 昇華1回あたりの最大HP加算値。 |
| `maxHealthPercentPerSublimation` | Double | `0.05` | 昇華1回あたりの最大HP割合加算値（`MULTIPLY_BASE`、`0.05` = +5%）。 |
| `armorFlatPerSublimation` | Double | `2.0` | 昇華1回あたりの防御力加算値。 |
| `armorPercentPerSublimation` | Double | `0.05` | 昇華1回あたりの防御力割合加算値（`MULTIPLY_BASE`、`0.05` = +5%）。 |
| `armorToughnessFlatPerSublimation` | Double | `1.0` | 昇華1回あたりの防具強度加算値。 |
| `armorToughnessPercentPerSublimation` | Double | `0.025` | 昇華1回あたりの防具強度割合加算値（`MULTIPLY_BASE`、`0.025` = +2.5%）。 |
| `attackDamageFlatPerSublimation` | Double | `0.5` | 昇華1回あたりの基礎攻撃力加算値。 |
| `attackDamagePercentPerSublimation` | Double | `0.04` | 昇華1回あたりの攻撃力割合加算値（`MULTIPLY_BASE`、`0.04` = +4%）。 |
