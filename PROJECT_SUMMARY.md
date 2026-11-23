# Project Summary

This project contains 28 algorithm solutions in Python, TypeScript, and Java,
grouped into five learning weeks. The complete roadmap is in [README.md](README.md);
the Java class map is in [solutionJava/README.md](solutionJava/README.md), and
TypeScript setup is in [solutionsTypeScript/README.md](solutionsTypeScript/README.md).

## Run the Examples

```bash
python3 run_all.py
python3 solutions/binary_search.py
```

Run the Java test suite with `cd solutionJava && mvn test`.
Run the TypeScript test suite with
`cd solutionsTypeScript && npm install && npm test`.

The main runner executes each solution's example block in week order. Assertion failures stop the run and show the failing script. Linked-list problems share `solutions/linked_list.py` for their node structure and list conversion helpers.

## Project Contents

- `solutions/`: Python script per problem, plus the shared linked-list helper.
- `solutionJava/`: Java 8 Maven project containing all Java sources and JUnit tests.
- `solutionsTypeScript/`: TypeScript solutions and Node.js tests.
- `run_all.py`: runs the 28 problem examples in order.
- `README.md`: problem roadmap, run instructions, and key behavior assumptions.
- `QUICK_START.txt`: short command reference.

The project uses only the Python standard library and requires Python 3.6 or later.