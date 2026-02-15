-- USERS ------------------------------------------------------
CREATE TABLE IF NOT EXISTS users (
                                     id INTEGER PRIMARY KEY AUTOINCREMENT,
                                     first_name TEXT NOT NULL,
                                     last_name  TEXT NOT NULL
);

-- PROJECTS ---------------------------------------------------
CREATE TABLE IF NOT EXISTS projects (
                                        id            INTEGER PRIMARY KEY AUTOINCREMENT,
                                        name          TEXT NOT NULL,
                                        lead_user_id  INTEGER NOT NULL,
                                        FOREIGN KEY (lead_user_id) REFERENCES users(id)
    );

-- PROJECT-USER connection (membership) -------------------------------
CREATE TABLE IF NOT EXISTS project_users (
                                             project_id INTEGER NOT NULL,
                                             user_id    INTEGER NOT NULL,
                                             PRIMARY KEY (project_id, user_id),
    FOREIGN KEY (project_id) REFERENCES projects(id),
    FOREIGN KEY (user_id)    REFERENCES users(id)
    );

-- TASKS ------------------------------------------------------
CREATE TABLE IF NOT EXISTS tasks (
                                     id          INTEGER PRIMARY KEY AUTOINCREMENT,
                                     project_id  INTEGER NOT NULL,
                                     description TEXT NOT NULL,
                                     status      TEXT NOT NULL,  -- 'TODO', 'IN_PROGRESS', 'COMPLETED'
                                     FOREIGN KEY (project_id) REFERENCES projects(id)
    );

-- STATUS UPDATES ---------------------------------------------
CREATE TABLE IF NOT EXISTS status_updates (
                                              id          INTEGER PRIMARY KEY AUTOINCREMENT,
                                              task_id     INTEGER NOT NULL,
                                              description TEXT NOT NULL,
                                              timestamp   TEXT NOT NULL,  -- ISO-8601 string
                                              FOREIGN KEY (task_id) REFERENCES tasks(id)
    );