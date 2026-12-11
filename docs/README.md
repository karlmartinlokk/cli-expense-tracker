# Documentation

## Example

```text
Welcome to your CLI expenses tracker!

Current expenses:
CATEGORY                    DESCRIPTION     AMOUNT         DATE
FOOD                             coffee       3.50   2026-12-11
HOUSING                            rent     600.00   2026-12-11

> add FOOD lunch with friends 12.40
Expense 'lunch with friends' added!
> list
CATEGORY                    DESCRIPTION     AMOUNT         DATE
FOOD                             coffee       3.50   2026-12-11
HOUSING                            rent     600.00   2026-12-11
FOOD                 lunch with friends      12.40   2026-12-11

> q
```
Amounts are stored as `BigDecimal` instead of `double`, so that floating-point rounding errors don't happen.

## Commands

The program reads commands in a loop until you quit.

| Command | What it does |
| --- | --- |
| `list` | Shows all expenses as a table |
| `add <CATEGORY> <description> <amount>` | Adds an expense dated today, e.g. `add FOOD lunch with friends 12.40` |
| `?`, `help`, `info` | Lists the commands |
| `quit`, `q` | Exits the program |

In `add`, the first word is the category and the last word is the amount, so everything between them is read as the description, making it safe to use spaces (i.e multiple words) in it.

### Categories

Default categories are:

`FOOD`, `HOUSING`, `ENTERTAINMENT`, `SUBSCRIPTION`, `HEALTH`, `TRANSPORTATION`, `SHOPPING`, `DEBT`, `OTHER`

## Project structure

```text
src/main/java/io/github/karlmartinlokk/
├── Main.java       # command loop, input parsing and table output
├── Expense.java    # record: category, description, amount, date
├── Category.java   # enum of expense categories
└── Storage.java    # in-memory list of expenses
```
