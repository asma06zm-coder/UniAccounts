# UniAccounts

A small Java system that manages student accounts for a university.
Design Patterns TP:

- **Work 1:** the core of the system (creational patterns).
- **Work 2:** behaviour and structure (behavioral and structural patterns).

## Requirements

- JDK 17 or newer
- VS Code with "Extension Pack for Java" (or any Java IDE)

## How to run

**With VS Code:** open `src/Main.java` and click **Run** above `public static void main`.

**With the terminal** (from the project root):

```
javac -encoding UTF-8 -d bin -sourcepath src src/Main.java
java -cp bin Main
```

## Project structure

```
UniAccounts/
 ├─ src/
 │   ├─ model/        StudentAccount
 │   ├─ repository/   AccountRepository, AuditLogger
 │   ├─ prototype/    AccountTemplate
 │   ├─ state/        account states
 │   ├─ observer/     event manager and observers
 │   ├─ strategy/     CSV and JSON export
 │   ├─ adapter/      legacy system adapter
 │   ├─ legacy/       old system (not modified)
 │   ├─ composite/    university tree
 │   ├─ decoretor/    extra services
 │   ├─ facade/       UniAccountsFacade
 │   └─ Main.java
 └─ README.md
```

## Design patterns

### Work 1: creational

| Pattern | Classes | Role |
|---|---|---|
| Builder | `StudentAccount.Builder` | Builds an account step by step and validates it |
| Singleton | `AccountRepository`, `AuditLogger` | One shared instance |
| Prototype | `StudentAccount.clone()`, `AccountTemplate` | Creates accounts from a template |

### Work 2: behavioral and structural

| Pattern | Classes | Role |
|---|---|---|
| State | `AccountState` and its 4 states | Account life cycle: PENDING, ACTIVE, SUSPENDED, CLOSED |
| Observer | `AccountEventManager`, `AccountObserver` | Audit, email and dashboard react to events |
| Strategy | `ExportStrategy`, `CsvExport`, `JsonExport` | Changes the export format at run time |
| Adapter | `LegacyAdapter`, `AccountSource` | Converts old records to `StudentAccount` |
| Composite | `UniversityComponent`, `OrgUnit`, `StudentLeaf` | University tree and account count |
| Decorator | `ServiceDecoretor` and services | Adds Internet, Library, Restaurant and their cost |
| Facade | `UniAccountsFacade` | One simple interface to the system |

## Validation rules

- `id`: not empty, unique in the repository
- `fullName`: not empty
- `email`: must contain `@`
- `level`: `L1`, `L2`, `L3`, `M1`, `M2` (default `L1`)

## Authors

- Zitouna Messaoud Asma
- Merkhoufi Ayatelrahmmane
