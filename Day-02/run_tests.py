"""Run Day 02 checks with Python 3 and a JDK 17+ installation."""
from pathlib import Path
from subprocess import run
from tempfile import TemporaryDirectory

for folder in sorted(Path(__file__).resolve().parent.glob("Problem-*")):
    with TemporaryDirectory() as output:
        check = Path(output) / "Check.java"
        markdown = (folder / "TestCases.md").read_text(encoding="utf-8")
        check.write_text(markdown.split("```java\n", 1)[1].split("```", 1)[0], encoding="utf-8")
        sources = [str(source) for source in sorted(folder.glob("*.java"))]
        run(["javac", "--release", "17", "-d", output, *sources, str(check)], check=True)
        for test in ("Check", "CrossCheck", "BoundaryTest"):
            run(["java", "-cp", output, test], check=True)
    print("Passed", folder.name)
