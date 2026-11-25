# Lightweight Task Management System

**Name:** Helen
**Student ID:** 202384014063

## Project Idea

A lightweight web-based task management system. Users can:

- Add to-do tasks
- View the task list
- Mark tasks as completed
- Delete tasks

## Technology Stack

- **Backend:** Python + Flask
- **Frontend:** HTML, CSS and JavaScript
- **Editor:** VS Code

## What Makes This Project Different

Most ready-made task management software includes many extra features and feels
heavy. This system focuses only on core to-do tracking. It is simple, lightweight,
and easy to run on a local computer.

## Current Prototype Status

The basic prototype is complete and runs locally. At this stage:

- Task data is stored in program memory.
- There is no user login system and no database.
- All data is lost when the Flask server restarts.

## Completed Features

The table below lists everything that works in the current version.

| # | Feature | How it works | Status |
| - | ------- | ------------ | ------ |
| 1 | Add a task | Type a title and press **Add**; the task appears at the bottom of the list | Done |
| 2 | View the task list | All tasks are loaded from the server and drawn on the page | Done |
| 3 | Mark a task as completed | Tick the checkbox; the text is crossed out and the counter updates | Done |
| 4 | Delete a task | Press **Delete** next to the task and it is removed | Done |
| 5 | Live task counter | The footer shows "open / total" numbers and updates after every action | Done |
| 6 | Empty title check | The server rejects a blank title (HTTP 400) so no empty rows appear | Done |
| 7 | Not-found check | Updating or deleting a missing task returns HTTP 404 | Done |

### Screens of the current prototype

```
+-----------------------------------------------+
|  My Task Manager                              |
|  A lightweight to-do list                     |
|                                               |
|  [ What needs to be done?      ] [   Add   ]  |
|                                               |
|  [x] Buy milk                        Delete   |
|  [ ] Finish report                   Delete   |
|                                               |
|  1 open / 2 total                             |
+-----------------------------------------------+
```

## How to Run

```bash
pip install -r requirements.txt
python app.py
```

Then open http://127.0.0.1:5000 in a browser.

On Windows you can also double-click `run.bat`.

## Project Structure

```
todo-app/
├── app.py              # Flask backend (routes + in-memory storage)
├── templates/
│   └── index.html      # Page structure
├── static/
│   ├── style.css       # Interface style
│   └── script.js       # Front-end logic (add / toggle / delete)
├── requirements.txt    # Python dependencies
├── run.bat             # One-click launcher for Windows
└── .gitignore          # Ignored files (__pycache__, venv, editor files)
```

## API Endpoints

| Method | Path                 | Purpose              |
| ------ | -------------------- | -------------------- |
| GET    | `/api/tasks`         | List every task      |
| POST   | `/api/tasks`         | Add a task           |
| PATCH  | `/api/tasks/<id>`    | Mark done / undone   |
| DELETE | `/api/tasks/<id>`    | Delete a task        |

## Diagrams

### Use Case Diagram

```mermaid
flowchart LR
    U([User])
    U --> A[Add new task]
    U --> B[View task list]
    U --> C[Mark task as completed]
    U --> D[Delete task]
```

### Activity Diagram (add a task)

```mermaid
flowchart TD
    A([Start]) --> B[Input task title]
    B --> C{Title empty?}
    C -->|Yes| B
    C -->|No| D[Send to server]
    D --> E[Save task in memory]
    E --> F[Reload list]
    F --> G([End])
```

## Week 3 Progress & Tasks

- [x] Develop and improve webpage interface style with HTML and CSS in VS Code.
- [x] Complete Mermaid diagrams including use-case diagram and activity diagram.
- [x] Test all core functions manually: add tasks, mark tasks complete, delete tasks.
- [x] Complete and optimise this README.md document.
- [x] Organise project files and upload the whole project to GitHub after testing passes.

## Week 4 Progress & Tasks

This week the focus was documentation quality and making the existing prototype easy to review.

- [x] List every completed feature in a clear table, so readers can see what already works.
- [x] Add a simple text sketch of the main screen to the document.
- [x] Improve the Mermaid diagrams: the activity diagram now includes the empty-title check and the save step.
- [x] Re-check that the diagrams render correctly on GitHub.

### Result of this week

After Week 4 the documentation exactly matches the code: every feature written in the
README can be found in `app.py`, `script.js` and `style.css`. No new libraries were
added, so the project is still lightweight.

### Next steps

The next milestone is to give each task a **priority** (high / medium / low), which will
help users decide what to do first.
