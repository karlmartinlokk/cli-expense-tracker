# Documentation

## Example

```text
Welcome to your CLI expenses tracker!

Current expenses:
 ID     CATEGORY                    DESCRIPTION     AMOUNT         DATE

> add FOOD lunch with friends 12.40
Expense 'lunch with friends' added!
> add housing rent 600
Expense 'rent' added!
> add food coffee 3.50
Expense 'coffee' added!
> delete 2

Expense 2 deleted!
> list
 ID     CATEGORY                    DESCRIPTION     AMOUNT         DATE
 1      FOOD                 lunch with friends      12.40   2026-12-13
 3      FOOD                             coffee       3.50   2026-12-13

> quit
```

Amounts are stored as `BigDecimal` instead of `double`, so that floating-point rounding errors don't happen.

## Commands

The program reads commands in a loop until you quit.

| Command | What it does |
| --- | --- |
| `list`, `ls`, `all` | Shows all expenses as a table |
| `add <category> <description> <amount>` | Adds an expense dated today, e.g. `add FOOD lunch with friends 12.40` |
| `delete <id>`, `remove <id>` | Deletes the expense with that id |
| `summary [YYYY-MM]`, `sum [YYYY-MM]` | Shows the total per category for one month, or for all time if no month is given |
| `?`, `help`, `info` | Lists the commands |
| `quit`, `q` | Exits the program |

In `add`, the first word is the category and the last word is the amount, so everything between them is read as the description, making it safe to use spaces (i.e multiple words) in it. The category can be typed in any case (`food` or `FOOD`). Negative amounts and unknown categories are rejected with an error message.

Each expense gets an incremental id automatically, starting from 1. Ids aren't renumbered after a delete, so deleting an expense leaves a gap in the list.

### Summary

`summary` adds up the amounts per category. Without a month it covers every expense, and with a month in `YYYY-MM` format it covers only that month. Categories with no expenses in that period are left out.

```text
> summary

CATEGORY           AMOUNT
TRANSPORTATION       1.50
FOOD                15.90

> summary 2026-11

CATEGORY           AMOUNT
TRANSPORTATION       1.50
```

### Categories

Default categories are:

`FOOD`, `HOUSING`, `ENTERTAINMENT`, `SUBSCRIPTION`, `HEALTH`, `TRANSPORTATION`, `SHOPPING`, `DEBT`, `OTHER`

## Storage

Expenses are kept in memory while the program runs and saved to `expenses.json` after every change, so they survive a restart. The file is read once at startup and the contents are just a JSON list of expenses:

```json
[{"id":1,"category":"FOOD","description":"lunch with friends","amount":12.40,"date":"2026-12-13"}]
```

The file is in `.gitignore`, so your own expenses don't end up on Git(Hub).

## Project structure

```text
src/main/java/io/github/karlmartinlokk/
├── Main.java                   # command loop, input parsing and table output
├── Expense.java                # record: id, category, description, amount, date
├── Category.java               # enum of expense categories
├── Storage.java                # list of expenses, saved to and loaded from expenses.json
└── service/
    └── ExpenseService.java     # calculations, such as the totals for summary
```
