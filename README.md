<p align="center">
  <img src="docs/images/banner.png" alt="Birdy: Der Startbildschirm, der dich in Ruhe lässt. Drei Handys zeigen eine offene Gruppe, die große Uhr und die Frage, wie lange du YouTube öffnen willst.">
</p>

<p align="center">
  <a href="../../releases/latest"><img src="https://img.shields.io/github/v/release/CodingEmil/birdy-minimal?style=flat-square&label=Version&labelColor=000000&color=333333" alt="Neueste Version"></a>
  <img src="https://img.shields.io/badge/Android-8%2B-333333?style=flat-square&labelColor=000000" alt="Ab Android 8">
  <img src="https://img.shields.io/badge/Größe-~145_KB-333333?style=flat-square&labelColor=000000" alt="Rund 145 KB">
  <img src="https://img.shields.io/badge/Internet-nie-333333?style=flat-square&labelColor=000000" alt="Kein Internetzugriff">
  <a href="../../actions/workflows/build.yml"><img src="https://img.shields.io/github/actions/workflow/status/CodingEmil/birdy-minimal/build.yml?branch=main&style=flat-square&label=Build&labelColor=000000" alt="Status des Builds"></a>
</p>

<h3 align="center">
  <a href="../../releases/latest">Herunterladen</a>
  &nbsp;·&nbsp;
  <a href="#einrichten">Einrichten</a>
  &nbsp;·&nbsp;
  <a href="CHANGELOG.md">Neuerungen</a>
  &nbsp;·&nbsp;
  <a href="PRIVACY.md">Datenschutz</a>
</h3>

<br>

Birdy ersetzt deinen Android-Startbildschirm durch eine große Uhr und ein paar Namen. Keine bunten Icons, keine roten Punkte, nichts, was dich ruft. Und wenn du doch zu lange hängen bleibst, hilft Birdy beim Aufhören.

|  |  |
|:--|:--|
| **Ruhig** | Nur Text auf echtem Schwarz. OLED-Pixel bleiben aus. |
| **Schnell** | Rund 145 KB, keine Libraries, ein Wisch bis zu jeder App. |
| **Privat** | Kein Internetzugriff, kein Konto, kein Tracking. Birdy *kann* nichts senden. |
| **Konsequent** | Tageslimits, Schonzeiten und eine Sperre für Shorts und Reels sind eingebaut. |

<br>

## Startbildschirm

Uhr, Datum und auf Wunsch die Temperatur. Darunter bis zu sieben Apps oder Gruppen, unten in den Ecken je eine App als Icon.

<p align="center">
  <img src="docs/images/startbildschirm.png" width="31%" alt="Startbildschirm mit großer Uhr, Datum, Temperatur, Apps und Gruppen">
  &nbsp;
  <img src="docs/images/gruppe.png" width="31%" alt="Aufgeklappte Gruppe „Nachrichten“ in der Akzentfarbe Orange">
  &nbsp;
  <img src="docs/images/menue.png" width="31%" alt="Menü nach langem Drücken auf eine App">
</p>

- **Gruppen** klappen beim Antippen an Ort und Stelle auf.
- **Lange drücken** ordnet alles: anheften, gruppieren, umbenennen, Zeitlimit setzen, deinstallieren.
- **Dein Ton:** Akzentfarbe in Orange, Grün oder Blau, Namen auf Wunsch kleingeschrieben.
- **Querformat:** Uhr links, Apps rechts.

<p align="center">
  <img src="docs/images/querformat.png" width="75%" alt="Startbildschirm im Querformat: Uhr links, Apps rechts">
</p>

## Alle Apps und Suche

Hochwischen, zwei Buchstaben, Enter. Der beste Treffer ist weiß, die anderen sind grau.

<p align="center">
  <img src="docs/images/alle-apps.png" width="31%" alt="Alphabetische Liste aller Apps mit Suchfeld">
  &nbsp;&nbsp;&nbsp;
  <img src="docs/images/suche.png" width="31%" alt="Die Suche nach „ka“ hebt Kalender hervor, Kamera steht grau darunter">
</p>

- **Verzeiht viel:** „uber“ findet Übersetzer, „playstore“ den Play Store, „tube“ YouTube.
- **Mehr als Apps:** auf Wunsch auch Kontakte, eine Websuche, wenn nichts passt, und Google Lens.
- **Für den Daumen:** Treffer unten über dem Suchfeld, Tastatur gleich beim Hochwischen.
- **Deine Reihenfolge:** alphabetisch, neue zuerst oder oft genutzte oben.

## Weniger am Handy

### Zeitlimits

Birdy fragt vor dem Öffnen, wie lange du bleiben willst. Eine dünne Leiste am oberen Rand zeigt die restliche Zeit. Ist sie um, ist die App zu.

<p align="center">
  <img src="docs/images/bewusst-oeffnen.png" width="31%" alt="Birdy fragt, wie lange YouTube geöffnet werden soll: 5, 10, 15 oder 30 Minuten">
  &nbsp;
  <img src="docs/images/zeitlimits.png" width="31%" alt="Übersicht der Zeitlimits mit Balken für die heute genutzte Zeit">
  &nbsp;
  <img src="docs/images/sperre.png" width="31%" alt="Sperrseite für Instagram während der Schonzeit am Abend">
</p>

| Regel | Was sie macht |
|:--|:--|
| **Bewusst öffnen** | Fragt jedes Mal nach der Dauer. Danach auf Wunsch eine Pause. |
| **Tageslimit** | Ist die Zeit aufgebraucht, bleibt die App bis morgen gesperrt. |
| **Schonzeiten** | Morgens und abends gesperrt, auch über Mitternacht. |
| **Strenger Modus** | Fängt gesperrte Apps immer ab, auch über Benachrichtigungen und „Zuletzt verwendet“. |

### Shorts und Reels

YouTube und Instagram bleiben nutzbar, nur die endlosen Kurzvideos nicht. Birdy verlässt sie sofort oder nach deiner Zeit für heute, auch im kleinen Bild-im-Bild-Fenster.

<p align="center">
  <img src="docs/images/shorts-reels.png" width="31%" alt="Einstellungen für Shorts und Reels, jeweils mit eigener Tageszeit">
  &nbsp;&nbsp;&nbsp;
  <img src="docs/images/zeitlimit-app.png" width="31%" alt="Zeitlimit-Einstellungen für Instagram mit Tageslimit, Schonzeiten und Balken für heute">
</p>

<br>

## Bedienung

Birdy hat keine Knöpfe. Das ist alles, was du wissen musst:

| Geste | Wirkung |
|:--|:--|
| Hochwischen | Alle Apps und die Suche |
| Herunterwischen | Benachrichtigungen |
| Vom oberen Rand wischen | Kurz Uhrzeit, Empfang und Akku |
| Lange auf eine App drücken | Anheften, gruppieren, umbenennen, Zeitlimit |
| Lange auf eine Gruppe drücken | Apps auswählen, anordnen, umbenennen, löschen |
| Zurück oder Home | Schließt, was offen ist |

## Einrichten

1. APK aus den [Releases](../../releases/latest) laden und installieren.
2. Die App **Birdy** öffnen und auf **Als Startbildschirm festlegen** tippen.
3. Home-Taste drücken. Fertig.

Alles Weitere stellst du in der Birdy-App ein:

<p align="center">
  <img src="docs/images/einstellungen.png" width="31%" alt="Übersicht der Birdy-Einstellungen">
  &nbsp;&nbsp;&nbsp;
  <img src="docs/images/einstellungen-startbildschirm.png" width="31%" alt="Einstellungen für den Startbildschirm: Temperatur, Statusleiste, Kleinschreibung, Akzentfarbe">
</p>

### Was Birdy wofür braucht

Der Launcher selbst braucht keine Freigabe. Alles hier ist freiwillig und nur für die jeweilige Funktion:

| Freigabe | Wofür | Was Birdy sieht |
|:--|:--|:--|
| Nutzungsdatenzugriff | Tageslimits | Wie lange eine App heute offen war |
| Bedienungshilfe „Birdy Zeitlimits“ | Strenger Modus | Welche App vorne ist, keine Inhalte |
| Bedienungshilfe „Birdy Shorts & Reels“ | Shorts und Reels sperren | Nur in YouTube und Instagram: ob der Player offen ist |
| Kontakte | Kontakte in der Suche | Namen, die zur Suche passen |
| Widget deiner Wetter-App | Temperatur neben dem Datum | Die Temperatur, kein Standort |

Nichts davon verlässt dein Gerät. Die ganze Erklärung: [Datenschutz](PRIVACY.md).

### Häufige Fragen

<details>
<summary><b>Der Schalter für die Bedienungshilfe ist ausgegraut.</b></summary>
<br>

Android sperrt das bei Apps, die nicht aus dem Play Store kommen. App-Info von Birdy öffnen, oben rechts auf ⋮ tippen, **Eingeschränkte Einstellungen zulassen** wählen und es noch einmal versuchen.
</details>

<details>
<summary><b>Das Tageslimit greift nicht.</b></summary>
<br>

Birdy-App → **Zeitlimits**. Unter „Strenger Modus“ müssen beide Zeilen ein ✓ haben. Ohne den strengen Modus sperrt Birdy nur, wenn du die App über Birdy öffnest.
</details>

<details>
<summary><b>Wo ist der Schalter für die Temperatur?</b></summary>
<br>

Er erscheint, wenn Pixel Weather oder Samsung Wetter installiert ist. Birdy liest die Temperatur aus deren Widget und braucht deshalb weder Internet noch Standort.
</details>

<details>
<summary><b>Wie bekomme ich meinen alten Startbildschirm zurück?</b></summary>
<br>

Birdy-App → **Launcher wechseln** ganz unten. Oder Birdy deinstallieren, dann übernimmt der alte von selbst.
</details>

<br>

## Für Entwickler

Reines Java auf dem Android-Framework: kein AndroidX, kein Kotlin, keine Abhängigkeit in der APK.

```bash
./gradlew installRelease        # baut und installiert, lokal mit dem Debug-Schlüssel
./gradlew testReleaseUnitTest   # Tests mit Robolectric (braucht JDK 21)
./gradlew lintRelease           # Android Lint, Warnungen sind Fehler
```

<details>
<summary><b>Wo was liegt</b></summary>
<br>

| Datei in `app/src/main/java/dev/birdy/minimal/` | Aufgabe |
|:--|:--|
| `MainActivity` | Startbildschirm, App-Liste, Suche, Gesten, Gruppen |
| `Search`, `ContactSearch` | Was zu einer Eingabe passt, und in welcher Reihenfolge |
| `Limits`, `Usage` | Regeln für Zeitlimits und die Nutzungszeit von heute |
| `BlockService` | Strenger Modus: sieht, welche App nach vorne kommt |
| `BlockActivity`, `SessionActivity`, `Cover` | Sperrseite und Zeitabfrage |
| `Feeds`, `FeedService` | Erkennt Shorts und Reels und verlässt sie |
| `SessionBar`, `UsageBar`, `DotScrollbar` | Restzeit, Tagesbalken und Punkte-Scrollleiste |
| `Weather` | Liest die Temperatur aus dem Wetter-Widget |
| `SetupActivity`, `*SettingsActivity`, `Rows` | Die Birdy-App mit allen Einstellungen |
| `WhatsNew` | „Neu in Birdy“ nach einem Update, aus dem `CHANGELOG.md` |

Dazu `tools/changelog.py` (Changelog und Release-Texte), `tools/font.py` (Schrift) und `tools/readme_images.py` (Bilder dieser Seite).
</details>

Die GitHub-Pipeline prüft, testet und baut jeden Push. Tags `v*` werden zu Releases: [docs/RELEASING.md](docs/RELEASING.md).

Fehler gefunden oder eine Idee? [Schreib ein Issue](../../issues).

## English

Birdy is a minimal Android launcher: a big clock, a few app names, pure black. It has no internet access and no libraries, and it comes with daily limits, quiet hours, a "how long?" question before opening an app, and a block for YouTube Shorts and Instagram Reels. The interface is in German. [Privacy policy](PRIVACY.md#privacy-policy-for-birdy-english)

---

<p align="center">
  <sub>Schrift: <a href="https://github.com/Outfitio/Outfit-Fonts">Outfit</a>, angepasst mit <code>tools/font.py</code>, <a href="LICENSE-Outfit-Font.txt">SIL Open Font License</a></sub>
</p>
