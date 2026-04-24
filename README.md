# POO SIT21 — Plan & Activity Manager

A Java CLI application for managing social plans and activities among registered users. Built as a university group project for the **Object-Oriented Programming (POO)** course at **ETSISI – UPM** (SIT21 group, G14).

---

## What it does

Users register and log in to create and join social **Plans** (e.g. a trip, an event). Each plan can contain **Activities** (e.g. a hike, a dinner), each with its own duration and cost. The app calculates the total time and cost of any plan automatically.

| Command | Description |
|---------|-------------|
| `CREATE_USER` | Register a new user (name, age, phone, password) |
| `LOG_IN` | Log in with username and password |
| `LOG_OUT` | Log out the current session |
| `CREATE_PLAN` | Create a new plan (name, date, place, time, capacity) |
| `DELETE_PLAN` | Delete an existing plan you own |
| `LIST_PLANS` | List all available plans |
| `JOIN_PLAN` | Join a plan as a participant |
| `LEAVE_PLAN` | Leave a plan you joined |
| `SUSCRIBE_PLAN` | View your subscribed plans |
| `GET_PLAN_DATE` | Get the date of a specific plan |
| `GET_PLAN_PLACE` | Get the location of a specific plan |
| `GET_PLAN_CAPACITY` | Get the capacity of a specific plan |
| `CREATE_ACTIVITY` | Create a new activity (name, description, duration, cost, capacity) |
| `ADD_ACTIVITY_TO_PLAN` | Attach an activity to a plan |
| `VIEW_COST` | View the total cost of a plan |
| `EXIT` | Quit the application |

---

## Architecture

The project follows the **MVC (Model–View–Controller)** pattern:

```
src/
├── Main.java               # Entry point
├── Models/
│   ├── User.java           # User entity
│   ├── Plan.java           # Plan entity (has list of Activities)
│   └── Activity.java       # Activity entity
├── Controlers/
│   ├── CLI.java            # Main REPL loop
│   ├── UserList.java       # Linked-list of users
│   ├── UserNode.java       # User node
│   ├── UserManager.java    # User business logic
│   ├── PlanList.java       # Linked-list of plans
│   ├── PlanNode.java       # Plan node
│   ├── PlanManager.java    # Plan business logic
│   ├── ActivityList.java   # Linked-list of activities
│   ├── ActivityNode.java   # Activity node
│   └── ActivityManager.java
└── View/
    ├── CommandManager.java         # Command dispatcher
    ├── CommandManagerUser.java     # User command handlers
    ├── CommandManagerPlan.java     # Plan command handlers
    ├── CommandManagerActivity.java # Activity command handlers
    ├── Command.java                # Command interface
    ├── CommandUser.java
    ├── CommandPlan.java
    ├── CommandActivity.java
    ├── UserCommands.java           # Enum of user commands
    ├── PlanCommands.java           # Enum of plan commands
    └── ActivityCommands.java       # Enum of activity commands
```

Data structures used for collections: **custom linked lists** (`UserList`, `PlanList`, `ActivityList`) implemented from scratch — no `ArrayList` for storage, reinforcing the data-structures content of the course.

---

## Tech stack

- **Java 17+**
- **JUnit 4** for unit tests
- **IntelliJ IDEA** (project files included but ignored by git)
- No external libraries or build system — runs directly from the IDE or `javac`

---

## How to run

### From IntelliJ IDEA

1. Open the `POO_PROYECTO_JAVA/` folder as an IntelliJ project.
2. Mark `src/` as the **Sources Root**.
3. Run `Main.java`.

### From the command line

```bash
# Compile (from POO_PROYECTO_JAVA/)
javac -d out/production/POOTRABAJO $(find src -name "*.java")

# Run
java -cp out/production/POOTRABAJO Main
```

### Example session

```
Lista de comandos disponibles:
LOG_IN | LOG_OUT | CREATE_USER | CREATE_ACTIVITY | CREATE_PLAN | ...

Ingrese el comando (o EXIT para salir): LOG_IN
Ingrese el nombre de usuario: usuario1
Ingrese la contraseña: contraseña1

Ingrese el comando (o EXIT para salir): CREATE_PLAN
...
```

Two demo users are pre-loaded at startup: **usuario1** (password: `contraseña1`) and **usuario2** (password: `contraseña2`).

---

## Project structure

```
proyecto-de-poo-sit21-g14-master/
├── POO_PROYECTO_JAVA/
│   ├── src/                # Java source files (Models, Controlers, View)
│   └── Test/               # JUnit test files
└── DIAGRAMAUML/            # UML class diagram images
```

---

## UML diagram

The `DIAGRAMAUML/` folder contains the full UML class diagram for the project, split by layer:

- `DIAGRAMAPOO.jpg` — full overview
- `CONTROLADORES.PNG` — Controllers layer
- `MODELOSPOO.PNG` — Models layer
- `VIEWS.PNG` — Views layer

---

## Ideas for improvement / contributions welcome

- [ ] Persist data to a file or database (currently everything is in-memory and lost on exit)
- [ ] Add a `SEARCH_PLAN` command to filter by date or place
- [ ] Replace the custom linked lists with a generic `LinkedList<T>` now that the exercise is done
- [ ] Add a proper login session — currently any user can delete any plan
- [ ] Improve test coverage (the current `MainTest.java` is a stub)
- [ ] Add an optional simple GUI (Java Swing or JavaFX)
- [ ] Internationalize commands (Spanish / English toggle)

---

## Authors

Group 14, SIT21 — ETSISI, UPM

---

## License

MIT — free to use for learning and personal projects.
