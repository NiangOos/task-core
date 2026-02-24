# task-core

Spring Boot library module providing the core business logic for task management.

## Structure

```
src/main/java/sn/isi/l3gl/core/
├── model/
│   ├── Task.java            # JPA entity (id, title, description, status)
│   └── TaskStatus.java      # Enum: TODO, IN_PROGRESS, DONE
├── repository/
│   └── TaskRepository.java  # Spring Data JPA repository
├── service/
│   └── TaskService.java     # Business logic
└── config/
    └── TaskCoreAutoConfiguration.java
```

## Features

| Method | Description |
|---|---|
| `createTask(Task)` | Create a new task |
| `listTasks()` | List all tasks |
| `updateStatus(Long, TaskStatus)` | Update a task's status |
| `countCompletedTasks()` | Count tasks with status DONE |

## Versioning

| Version | Branch | Changes |
|---|---|---|
| 0.0.1-SNAPSHOT | feature/create-task | Task entity, repository, createTask |
| 0.1.0-SNAPSHOT | feature/list-tasks | listTasks |
| 0.2.0-SNAPSHOT | feature/update-status | updateStatus |
| 0.3.0-SNAPSHOT | feature/count-completed | countCompletedTasks |
| 0.3.0 | develop | Release |

All versions are published on Nexus (Sonatype Nexus OSS).

## Usage

Add the dependency to your `pom.xml`:

```xml
<dependency>
    <groupId>sn.isi.l3gl.core</groupId>
    <artifactId>task-core</artifactId>
    <version>0.3.0</version>
</dependency>
```

## Tech Stack

- Java 21
- Spring Boot 3.2.5
- Spring Data JPA
- MySQL
