# Datenschutzerklärung für Birdy

Stand: 5. November 2026

Birdy ist ein minimaler Android-Launcher (App „Birdy“, Paket `birdy.minimal`). Diese Erklärung beschreibt, welche Daten Birdy verarbeitet.

**Kurz:** Birdy sammelt keine Daten, sendet nichts und hat keinen Internetzugriff. Alles, was Birdy speichert, bleibt auf deinem Gerät.

## Was Birdy auf deinem Gerät speichert

- Deine Einstellungen: angeheftete Apps, Gruppen, Eck-Icons und Schalter in der Birdy-App.
- Zeitlimits, die du einstellst: Tageslimits, Schonzeiten, Sessions und Pausen pro App.
- Wenn „Oft genutzte Apps“ eingeschaltet ist: wann du welche App über Birdy geöffnet hast, nur die letzten 3 Tage.

Diese Daten liegen im privaten Speicher der App. Andere Apps können sie nicht lesen, und Birdy selbst überträgt sie nirgendwohin. Wie bei jeder App kann die Gerätesicherung von Android (falls du sie eingeschaltet hast) diese Einstellungen in deinem Google-Konto sichern, damit sie auf einem neuen Gerät zurückkommen. Deinstallierst du Birdy, werden sie vom Gerät gelöscht.

## Berechtigungen und wofür Birdy sie nutzt

- **Liste der installierten Apps:** um sie im Launcher anzuzeigen und zu starten.
- **Nutzungsdatenzugriff** (nur wenn du ihn erlaubst): um zu berechnen, wie lange eine App mit Tageslimit heute im Vordergrund war. Die Werte werden auf dem Gerät aus den Nutzungsdaten von Android gelesen und nicht gespeichert oder weitergegeben.
- **Bedienungshilfe / AccessibilityService „Birdy Zeitlimits“** (nur wenn du den strengen Modus einschaltest): Birdy erfährt dadurch nur, *welche App* gerade in den Vordergrund kommt (ihren Paketnamen), damit gesperrte Apps abgefangen werden können, auch wenn sie über Benachrichtigungen oder „Zuletzt verwendet“ geöffnet werden. Birdy liest keine Bildschirminhalte, keine Eingaben und keine Texte, führt keine Aktionen in anderen Apps aus und überträgt nichts. Bevor du die Bedienungshilfe einschaltest, erklärt Birdy das in einem eigenen Hinweis und fragt nach deiner Zustimmung.
- **Bedienungshilfe / AccessibilityService „Birdy Shorts & Reels“** (nur wenn du „YouTube Shorts sperren“ oder „Instagram Reels sperren“ einschaltest und die Bedienungshilfe aktivierst): Diese zweite, getrennte Bedienungshilfe ist nur in YouTube und Instagram aktiv. Dort prüft Birdy anhand der technischen Kennungen der Bildschirmelemente (View-IDs), ob der Shorts- bzw. Reels-Player den Bildschirm füllt. Ist er offen und von dir gesperrt, löst Birdy die Aktionen „Zurück“ und dann „Startbildschirm“ aus. Läuft er in einem Bild-im-Bild-Fenster, zieht Birdy dieses Fenster per Wischgeste auf das „Schließen“-Ziel von Android. Birdy liest dabei keine Texte, Kommentare, Nachrichten oder Eingaben, schaut in keine anderen Apps, speichert nichts darüber und überträgt nichts. Auch hier erklärt Birdy das vorher in einem eigenen Hinweis und fragt nach deiner Zustimmung.
- **Kontakte** (nur wenn du „Kontakte in der Suche“ einschaltest und Android den Zugriff erlaubst): Beim Suchen liest Birdy die Namen passender Kontakte, um sie als Treffer anzuzeigen und beim Antippen zu öffnen. Birdy speichert keine Kontakte und überträgt nichts.
- **Temperatur neben dem Datum** (nur wenn du den Schalter einschaltest und den Android-Dialog bestätigst): Birdy bindet das Widget von Pixel Weather bzw. Samsung Wetter unsichtbar ein und liest daraus nur die Temperatur, um sie auf dem Startbildschirm anzuzeigen. Das Wetter und deinen Standort ermittelt allein die Wetter-App; Birdy bekommt keinen Standort, speichert die Temperatur nicht und überträgt nichts.
- **Websuche:** Findet die Suche nichts und du drückst Enter, öffnet Birdy den Suchbegriff in Chrome bzw. deinem Browser. Erst dort, beim Anbieter der Suchmaschine, wird der Begriff übertragen; Birdy selbst sendet nichts.
- **Google Lens:** Tippst du auf das Lens-Symbol im Suchfeld, öffnet Birdy Google Lens in der Google-App. Kamera und Bilder verarbeitet allein die Google-App; Birdy hat keinen Zugriff darauf.
- **Benachrichtigungsleiste öffnen:** für die Geste „Herunterwischen öffnet die Benachrichtigungen“.
- **Hintergrundbild setzen:** nur wenn du in der Birdy-App „Hintergrund schwarz machen“ wählst.
- **Apps deinstallieren anfragen:** um aus dem Lange-drücken-Menü den Deinstallations-Dialog von Android zu öffnen.

## Weitergabe an Dritte

Keine. Birdy enthält keine Werbung, keine Analyse- oder Tracking-Bibliotheken und keine Konten.

## Kinder

Birdy richtet sich nicht speziell an Kinder und sammelt von niemandem Daten.

## Kontakt

Entwickler: CodingEmil
E-Mail: e43399274@gmail.com
Fragen und Hinweise auch gern als Issue unter https://github.com/CodingEmil/birdy-minimal/issues

---

# Privacy policy for Birdy (English)

Birdy is a minimal Android launcher (package `birdy.minimal`). **Birdy collects no data, sends nothing and has no internet access.** Settings, groups and time limits are stored only in the app's private storage on your device (Android's own device backup may include them, as for any app, if you turned it on) and are deleted from the device when you uninstall Birdy.

- **Usage access** (only if you grant it) is used on the device to compute today's foreground time of apps that have a daily limit. Nothing is stored or shared.
- **Accessibility service "Birdy Zeitlimits"** (only if you turn on strict mode) is used solely to learn which app comes to the foreground (its package name), so blocked apps can be covered even when opened from notifications or Recents. Birdy does not read screen content, input or text, does not perform actions in other apps and transmits nothing. Birdy shows a disclosure and asks for consent before you enable it.
- **Contacts** (only if you turn on "Kontakte in der Suche" and grant access): while you search, Birdy reads the names of matching contacts to show and open them. Nothing is stored or transmitted.
- **Temperature next to the date** (only if you turn it on and confirm the Android dialog): Birdy hosts the Pixel Weather or Samsung Weather widget invisibly and reads only the temperature from it to show it on the home screen. The weather app alone determines the weather and your location; Birdy gets no location, does not store the temperature and transmits nothing.
- **Web search:** when nothing matches and you press Enter, Birdy opens the term in Chrome or your browser; only that browser's search provider receives it.
- **Google Lens:** tapping the Lens icon in the search field opens Google Lens in the Google app. Only the Google app handles the camera and images; Birdy has no access to them.
- No ads, no analytics, no accounts, no third parties.

Contact: e43399274@gmail.com · https://github.com/CodingEmil/birdy-minimal/issues
