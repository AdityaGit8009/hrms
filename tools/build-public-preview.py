"""Export the public hiring guide and interactive FAQ from the Thymeleaf view."""

from pathlib import Path
import re
import shutil
import sys


def section(template, begin, end):
    before, start, rest = template.partition(begin)
    content, stop, after = rest.partition(end)
    if not start or not stop:
        raise ValueError(f"Cannot find preview section {begin!r}")
    return content.strip()


def build(output):
    root = Path(__file__).resolve().parents[1]
    resources = root / 'src' / 'main' / 'resources'
    template = (resources / 'templates' / 'joinus.html').read_text(encoding='utf-8')
    style = section(template, '<style>', '</style>')
    process = section(template, '<!-- ===== Hiring Process ===== -->', '<!-- ===== Employee Benefits ===== -->')
    faq = section(template, '<!-- ===== FAQ ===== -->', '</section>')
    for fragment in (process, faq):
        if re.search(r'<(?:form|script)\b|\bth:', fragment, re.IGNORECASE):
            raise ValueError('The career guide preview requires public static content.')

    (output / 'images').mkdir(parents=True, exist_ok=True)
    shutil.copyfile(resources / 'static' / 'images' / 'j2.avif', output / 'images' / 'j2.avif')
    (output / 'careers.css').write_text('body { margin: 0; }\n' + style + '\n', encoding='utf-8')
    (output / 'index.html').write_text(f'''<!doctype html>
<html lang="en">
<head>
  <meta charset="utf-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>HR Synergy Careers Guide Demo</title>
  <link rel="stylesheet" href="careers.css">
</head>
<body>
  <main class="joinus-page">
    <div class="ju-hero">
      <div class="ju-hero-inner">
        <div class="ju-hero-text">
          <h1>HR Synergy Careers Guide Demo</h1>
          <p>Explore the original recruitment guide and candidate FAQs from the HRMS public site.</p>
          <div class="ju-hero-actions">
            <a href="#faq" class="ju-btn ju-btn-solid">Read candidate FAQs</a>
          </div>
        </div>
        <div class="ju-hero-media">
          <img src="images/j2.avif" alt="People collaborating in an office">
        </div>
      </div>
    </div>
    {process}
    <div id="faq">
      {faq}
    </div>
  </main>
</body>
</html>
''', encoding='utf-8')


if __name__ == '__main__':
    if len(sys.argv) != 2:
        raise SystemExit('Usage: python tools/build-public-preview.py OUTPUT_DIRECTORY')
    build(Path(sys.argv[1]))
