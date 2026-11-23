# Project Index

- [README.md](README.md): ordered 28-problem roadmap, run commands, and behavior notes.
- [QUICK_START.txt](QUICK_START.txt): shortest command reference.
- [PROJECT_SUMMARY.md](PROJECT_SUMMARY.md): project overview.
- [FILES_OVERVIEW.txt](FILES_OVERVIEW.txt): directory layout.
- [solutionJava/README.md](solutionJava/README.md): Java class map and JUnit commands.
- [solutionsTypeScript/README.md](solutionsTypeScript/README.md): TypeScript solution map and test commands.
- `solutions/`: individual problem implementations.
- `solutionsTypeScript/`: TypeScript implementations of the same 28 problems.
- `solutionJava/`: Java solutions and tests.
- `run_all.py`: runs each problem example in the requested week order.

From the project root, run `python3 run_all.py`. To run one solution, use
`python3 solutions/<problem_name>.py`.
For Java, run `cd solutionJava && mvn test`.
For TypeScript, run `cd solutionsTypeScript && npm install && npm test`.