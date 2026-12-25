#!/usr/bin/env python3
"""Builds the pictures of the README and the Play listing from raw screenshots (needs `pip install pillow`).

  tools/readme_images.py SHOTS_DIR

SHOTS_DIR holds 1080x2400 PNGs, taken with `adb exec-out screencap -p`, named like SHOTS below (plus "quer.png",
2400x1080). Writes docs/images/*.png (phones in a frame on a transparent ground, so they work on GitHub's light and
dark theme), docs/images/banner.png, and docs/play/screenshot-*.png and feature-1024x500.png.
"""
import sys
from pathlib import Path

from PIL import Image, ImageDraw, ImageFont

ROOT = Path(__file__).resolve().parent.parent
FONT = ROOT / "app/src/main/res/font/outfit.ttf"
SHOTS = ["startbildschirm", "gruppe", "menue", "alle-apps", "suche", "bewusst-oeffnen", "zeitlimits", "zeitlimit-app",
         "sperre", "shorts-reels", "einstellungen", "einstellungen-startbildschirm"]
WHITE, SOFT, MUTED, DARK = "#FFFFFF", "#B3B3B3", "#8C8C8C", "#5E5E5E"

# Store screenshots, in the order of the listing: file, headline, line below, shot.
STORE = [
    ("1-startscreen", "Ruhe auf dem\nStartbildschirm", "Uhr, Datum und nur, was du brauchst.", "startbildschirm"),
    ("2-gruppe", "Gruppen, die\naufklappen", "Mehrere Apps unter einem Namen.", "gruppe"),
    ("3-suche", "Tippen,\nEnter, offen", "Der beste Treffer steht schon bereit.", "suche"),
    ("4-bewusst-oeffnen", "Erst entscheiden,\ndann öffnen", "Wie lange willst du bleiben?", "bewusst-oeffnen"),
    ("5-zeitlimit", "Regeln\npro App", "Tageslimit, Schonzeiten, Pausen.", "zeitlimit-app"),
    ("6-sperre", "Gesperrt heißt\ngesperrt", "Auch über Benachrichtigungen.", "sperre"),
    ("7-zeitlimits", "Der Tag\nim Blick", "Wie viel vom Limit schon weg ist.", "zeitlimits"),
]


def font(size, weight):
    f = ImageFont.truetype(str(FONT), size)
    f.set_variation_by_axes([weight])
    return f


def rounded(size, radius, scale=4):
    """An antialiased mask with round corners."""
    w, h = size
    mask = Image.new("L", (w * scale, h * scale), 0)
    ImageDraw.Draw(mask).rounded_rectangle((0, 0, w * scale - 1, h * scale - 1), radius * scale, fill=255)
    return mask.resize(size, Image.LANCZOS)


def phone(shot, width):
    """The screenshot in a thin dark frame with a grey edge that shows on black as well as on white."""
    edge, bezel, radius = max(2, round(width * .006)), round(width * .028), round(width * .125)
    inner = width - 2 * (edge + bezel)
    screen = shot.resize((inner, round(inner * shot.height / shot.width)), Image.LANCZOS)
    size = (width, screen.height + 2 * (edge + bezel))
    out = Image.new("RGBA", size, (0, 0, 0, 0))
    out.paste(Image.new("RGB", size, "#4A4A4A"), (0, 0), rounded(size, radius))
    body = (size[0] - 2 * edge, size[1] - 2 * edge)
    out.paste(Image.new("RGB", body, "#0B0B0B"), (edge, edge), rounded(body, radius - edge))
    out.paste(screen, (edge + bezel, edge + bezel), rounded(screen.size, radius - edge - bezel))
    return out


def mark(draw, x, y, size, color=WHITE):
    """The "b" of the app icon (ic_mark.xml), its stem's top left at x, y."""
    k = size / 51  # height of the mark on the icon's 108 canvas, caps included
    w = 7 * k
    draw.rounded_rectangle((x, y, x + w, y + 51 * k), w / 2, fill=color)
    cx, cy, r = x + w / 2 + 14 * k, y + 33.5 * k, 14 * k
    draw.ellipse((cx - r - w / 2, cy - r - w / 2, cx + r + w / 2, cy + r + w / 2), outline=color, width=round(w))


def save(image, path, colors=0):
    if colors:  # greys only: a palette is a third of the size and looks the same
        image = image.quantize(colors, method=Image.Quantize.FASTOCTREE, dither=Image.Dither.NONE)
    image.save(path, optimize=True)
    print(path.relative_to(ROOT), image.size, path.stat().st_size // 1024, "KB")


def supersampled(size, paint, scale=2):
    big = Image.new("RGBA", (size[0] * scale, size[1] * scale), (0, 0, 0, 255))
    paint(big, scale)
    return big.resize(size, Image.LANCZOS)


def banner(shots):
    w, h = 2000, 1000

    def paint(img, s):
        d = ImageDraw.Draw(img)
        x = 130 * s
        mark(d, x, 236 * s, 100 * s)
        d.text((x - 8 * s, 352 * s), "Birdy", font=font(190 * s, 250), fill=WHITE)
        d.text((x, 600 * s), "Der Startbildschirm,", font=font(46 * s, 350), fill=WHITE)
        d.text((x, 660 * s), "der dich in Ruhe lässt.", font=font(46 * s, 350), fill=MUTED)
        # Side by side, the middle one in front, all running out of the picture at the bottom.
        for name, px, py, pw in (("gruppe", 770, 250, 370), ("startbildschirm", 1160, 130, 430), ("bewusst-oeffnen", 1610, 250, 370)):
            p = phone(shots[name], pw * s)
            img.paste(p, (px * s, py * s), p)

    img = supersampled((w, h), paint)
    img.putalpha(rounded((w, h), 48))
    save(img, ROOT / "docs/images/banner.png", 256)


def feature(shots):
    def paint(img, s):
        d = ImageDraw.Draw(img)
        x = 84 * s
        mark(d, x, 122 * s, 58 * s)
        d.text((x - 4 * s, 190 * s), "Birdy", font=font(104 * s, 250), fill=WHITE)
        d.text((x, 328 * s), "Minimaler Launcher", font=font(28 * s, 350), fill=SOFT)
        d.text((x, 364 * s), "mit Zeitlimits", font=font(28 * s, 350), fill=MUTED)
        for name, px, py, pw in (("startbildschirm", 500, 56, 226), ("bewusst-oeffnen", 748, 112, 206)):
            p = phone(shots[name], pw * s)
            img.paste(p, (px * s, py * s), p)

    save(supersampled((1024, 500), paint).convert("RGB"), ROOT / "docs/play/feature-1024x500.png")


def store(shots):
    for file, headline, line, shot in STORE:
        def paint(img, s):
            d = ImageDraw.Draw(img)
            d.multiline_text((96, 130), headline, font=font(104, 250), fill=WHITE, spacing=6)
            d.text((100, 410), line, font=font(42, 350), fill=MUTED)
            p = phone(shots[shot], 900)
            img.paste(p, (150, 540), p)

        save(supersampled((1200, 2400), paint, 1).convert("RGB"), ROOT / f"docs/play/screenshot-{file}.png", 128)


def main():
    source = Path(sys.argv[1])
    shots = {name: Image.open(source / f"{name}.png").convert("RGB") for name in SHOTS}
    for name, shot in shots.items():
        save(phone(shot, 640), ROOT / f"docs/images/{name}.png", 128)
    wide = Image.open(source / "quer.png").convert("RGB")
    save(phone(wide.rotate(90, expand=True), 640).rotate(-90, expand=True), ROOT / "docs/images/querformat.png", 128)
    banner(shots)
    feature(shots)
    store(shots)


if __name__ == "__main__":
    if len(sys.argv) != 2:
        sys.exit(__doc__)
    main()
