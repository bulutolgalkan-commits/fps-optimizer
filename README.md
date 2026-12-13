# FPS Lite

Minecraft **1.21.8** icin kucuk bir **Fabric istemci modu**. Goruntuyu ve oynanisi degistirmeden FPS kazandirir.

## Ne yapar?

Goruntuyu ve oynanisi **degistirmez**. Sadece su ayarlari uygular (`config/fpslite.json`):

| Ayar | Varsayilan | Aciklama |
|---|---|---|
| `disableVsync` | `true` | VSync'i kapatir. 60Hz monitorde FPS ustunde hafif yirtilma olabilir, istemezsen `false` yap |
| `maxFps` | `260` | FPS siniri (260 = sinirsiz) |
| `unfocusedFpsLimit` | `20` | Pencere arka plandayken FPS siniri (0 = kapali), geri gelince eski deger doner |

Goruntuyu degistiren ayarlar da var ama **varsayilan kapali**: `visualMinimalParticles`, `visualDisableClouds`, `visualDisableEntityShadows`.

## Gercekci beklenti

Bu mod tek basina buyuk bir FPS artisi vermez, cunku render motorunu degistirmiyor. Asil kazanc icin yanina **Sodium**, **Lithium**, **Entity Culling**, **ImmediatelyFast**, **FerriteCore** ve **ModernFix** koy. Hepsi goruntuyu bozmadan calisir. Mod bunlari `fabric.mod.json` icinde onerilen mod olarak listeler.

## Derleme

Gereksinim: JDK 21.

```bash
gradle wrapper --gradle-version 8.14   # sadece ilk seferde
./gradlew build
```

Jar dosyasi `build/libs/fpslite-1.1.0.jar` olarak cikar. `mods` klasorune at (Fabric Loader ve Fabric API gerekli).

## GitHub'a yukleme

```bash
git init
git add .
git commit -m "FPS Lite ilk surum"
git branch -M main
git remote add origin https://github.com/KULLANICI_ADIN/fpslite.git
git push -u origin main
```

`.github/workflows/build.yml` her push'ta otomatik derler, jar'i Actions sekmesinden indirebilirsin.

## Ozellestirme

- `fabric.mod.json` icindeki `authors` ve `LICENSE` icindeki ismi degistir.
- Paket adini (`com.example.fpslite`) istedigin gibi degistirebilirsin, `fabric.mod.json` ve `gradle.properties` icindeki `maven_group` degerini de guncelle.

## Lisans

MIT
