#!/usr/bin/env python3
"""Builds app/src/main/res/font/outfit.ttf from the original variable font (needs `pip install fonttools`).

  tools/font.py Outfit[wght].ttf     from https://github.com/Outfitio/Outfit-Fonts/tree/main/fonts/variable

The original's default weight is Thin (100). Wherever no weight is given, or Android ignores the one given
(fontVariationSettings in layouts below Android 9), text would show in hairlines. So the default becomes 400, and
the range shrinks to the 250-500 Birdy uses, which also makes the file smaller.
"""
import sys
from pathlib import Path

from fontTools.ttLib import TTFont
from fontTools.varLib import instancer

OUT = Path(__file__).resolve().parent.parent / "app/src/main/res/font/outfit.ttf"

source = TTFont(sys.argv[1])
top, bottom = source["head"].yMax, source["head"].yMin
font = instancer.instantiateVariableFont(source, {"wght": (250, 400, 500)})
# Android derives the line height from these; the new default's own would push the rows apart.
font["head"].yMax, font["head"].yMin = top, bottom
font.recalcBBoxes = False
font.save(OUT)
print(OUT, OUT.stat().st_size, "bytes")
