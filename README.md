# Java CLI Expense Tracker

A small command line expense tracker written in plain Java. My first Java project, built with the goal of learning the basics of Java by doing before moving on to Spring Boot.

## Requirements

- JDK 17 or newer (developed on OpenJDK 25)
- [Maven](https://maven.apache.org/) 3.x

## Build and run

```sh
mvn compile exec:java -Dexec.mainClass=io.github.karlmartinlokk.Main
```

Alternatively, you can also open the project in VS Code with the Extension Pack for Java and press Run on `Main.java`.

Expenses are saved to an untracked file `expenses.json` in the folder you start the program from. The file is created the first time you add an expense.

## Docs

See [docs/README.md](docs/README.md) for an example session, the commands, categories and project structure.

## License

[MIT](LICENSE)
