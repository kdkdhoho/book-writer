#!/usr/bin/env python3
"""압축하지 않은 SVG가 `.svgz` 이름으로 든 EPUB을 고친다.

일부 pandoc 버전은 평범한 SVG에 `.svgz`를 붙인다. 확장자를 믿는 리더는 압축을 풀려다
그림을 그리지 못하므로 `.svg`로 바꾸고 참조도 맞춘다. 정말 gzip인 파일은 그대로 둔다.
사용: fix_svg_names.py <epub>
"""
from __future__ import annotations

import os
import sys
import zipfile

epub = sys.argv[1]
with zipfile.ZipFile(epub) as z:
    files = [(n, z.read(n)) for n in z.namelist() if not n.endswith("/")]

names = {n for n, _ in files}
renames = {
    n: n[:-1]
    for n, data in files
    if n.endswith(".svgz") and data[:2] != b"\x1f\x8b" and n[:-1] not in names
}
if renames:
    tmp = epub + ".tmp"
    with zipfile.ZipFile(tmp, "w") as z:
        # OCF: mimetype이 맨 앞에, 압축 없이 와야 한다.
        for n, data in sorted(files, key=lambda f: f[0] != "mimetype"):
            if n.endswith((".opf", ".xhtml", ".html")):
                for old, new in renames.items():
                    a, b = os.path.basename(old), os.path.basename(new)
                    data = data.replace(f'/{a}"'.encode(), f'/{b}"'.encode())
            method = zipfile.ZIP_STORED if n == "mimetype" else zipfile.ZIP_DEFLATED
            z.writestr(renames.get(n, n), data, compress_type=method)
    os.replace(tmp, epub)
print(f"renamed: {len(renames)}")
