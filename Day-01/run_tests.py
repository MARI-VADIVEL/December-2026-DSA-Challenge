"""Run with Python 3 and JDK 17+ from any working directory."""
from pathlib import Path
from subprocess import run
from tempfile import TemporaryDirectory

day = Path(__file__).resolve().parent
for problem in sorted(day.glob("Problem-*")):
    for source in [problem / "Solution.java", *sorted(problem.glob("Attempt-*/Solution.java"))]:
        with TemporaryDirectory() as classes:
            run(["javac", "--release", "17", "-d", classes, str(source),
                 *(str(problem / name) for name in ("RegressionTest.java", "Baseline.java", "CrossCheck.java", "Main.java"))], check=True)
            run(["java", "-cp", classes, "RegressionTest"], check=True)
            run(["java", "-cp", classes, "CrossCheck"], check=True)
        print("Passed", source.relative_to(day))
