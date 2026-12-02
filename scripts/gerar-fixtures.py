"""Gera as imagens sintéticas de teste (determinísticas, sem pessoa real).

Uso: uv run --no-project --with pillow --python 3.12 python scripts/gerar-fixtures.py   (requer Pillow)
Saída: contrato/fixtures/rosto-sintetico.jpg e documento-sintetico.jpg
"""
from pathlib import Path

from PIL import Image, ImageDraw

SAIDA = Path(__file__).resolve().parent.parent / "contrato" / "fixtures"


def fundo(largura, altura, topo, base):
    img = Image.new("RGB", (largura, altura))
    d = ImageDraw.Draw(img)
    for y in range(altura):
        t = y / (altura - 1)
        cor = tuple(round(topo[i] + (base[i] - topo[i]) * t) for i in range(3))
        d.line([(0, y), (largura, y)], fill=cor)
    return img


def rosto(d, cx, cy, r):
    """Desenho esquemático de rosto (círculos e linhas), não é foto."""
    d.ellipse([cx - r, cy - int(r * 1.25), cx + r, cy + int(r * 1.25)], fill=(232, 190, 150), outline=(120, 80, 50), width=3)
    for dx in (-r // 2, r // 2):
        d.ellipse([cx + dx - 14, cy - 30, cx + dx + 14, cy - 6], fill="white", outline=(60, 40, 30), width=2)
        d.ellipse([cx + dx - 6, cy - 24, cx + dx + 6, cy - 12], fill=(40, 30, 25))
    d.line([(cx, cy - 5), (cx - 8, cy + 30), (cx + 8, cy + 30)], fill=(150, 100, 70), width=3)
    d.arc([cx - r // 2, cy + 30, cx + r // 2, cy + r // 2 + 40], 20, 160, fill=(150, 60, 60), width=4)


def main():
    SAIDA.mkdir(parents=True, exist_ok=True)
    img = fundo(320, 400, (190, 210, 235), (120, 150, 190))
    d = ImageDraw.Draw(img)
    d.ellipse([60, 300, 260, 520], fill=(70, 90, 130))
    rosto(d, 160, 170, 80)
    img.save(SAIDA / "rosto-sintetico.jpg", "JPEG", quality=70, optimize=True)

    img = fundo(640, 400, (245, 240, 225), (225, 220, 200))
    d = ImageDraw.Draw(img)
    d.rectangle([8, 8, 631, 391], outline=(90, 90, 110), width=4)
    d.rectangle([8, 8, 631, 60], fill=(60, 70, 120))
    d.text((24, 26), "DOCUMENTO SINTETICO - APENAS PARA TESTE", fill="white")
    d.rectangle([30, 90, 200, 300], fill=(200, 215, 235), outline=(90, 90, 110), width=2)
    rosto(d, 115, 190, 45)
    for i, y in enumerate(range(100, 300, 36)):
        d.rectangle([230, y, 600 - (i % 3) * 60, y + 14], fill=(150, 150, 165))
    img.save(SAIDA / "documento-sintetico.jpg", "JPEG", quality=70, optimize=True)


main()
