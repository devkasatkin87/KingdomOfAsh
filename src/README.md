<div align="center">

# ⚔️ Kingdoms of Ash

**A Java fantasy RPG — from object-oriented programming to a complete game architecture.**

*From the ashes of fallen kingdoms, new heroes rise.*

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Genre](https://img.shields.io/badge/Genre-Fantasy%20RPG-78350F?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-In%20Development-2563EB?style=for-the-badge)
![Platform](https://img.shields.io/badge/Platform-Console-374151?style=for-the-badge)

[Overview](#-overview) • [Characters](#-character-classes) • [Architecture](#-architecture) • [Getting started](#-getting-started) • [Roadmap](#-development-roadmap)

</div>

---

## 📖 Overview

**Kingdoms of Ash** is an educational fantasy RPG project built in Java. Its goal is to evolve a small console-based character and combat prototype into a structured, extensible game while exploring professional software engineering practices.

The project is developed incrementally: each iteration introduces new mechanics, refactors existing code and strengthens the underlying architecture.

## 🛡️ Character classes

| Class | Archetype | Intended combat role |
| :--- | :--- | :--- |
| ⚔️ `Warrior` | Melee fighter | Physical combat and defense |
| 🔮 `Mage` | Spellcaster | Magical combat |
| 🏹 `Archer` | Ranged fighter | Ranged physical combat |

The roles describe the design direction; individual abilities may change as development progresses.

## 🧩 Architecture

The current design revolves around a shared character abstraction, specialized character classes and interfaces representing combat capabilities.

```mermaid
classDiagram
    GameCharacter <|-- Warrior
    GameCharacter <|-- Mage
    GameCharacter <|-- Archer
    class GameCharacter
    class Warrior
    class Mage
    class Archer
```

| Component | Responsibility |
| :--- | :--- |
| `GameCharacter` | Common character abstraction |
| `Warrior`, `Mage`, `Archer` | Specialized character types |
| `Weapon` | Weapon representation |
| `Attackable` | Attack capability contract |
| `Defendable` | Defense capability contract |
| `Healable` | Healing capability contract |
| `Main` | Application entry point and demonstration |

The diagram is conceptual and intentionally omits interface implementation relationships and method signatures.

## 💻 Technology stack

| Technology | Status |
| :--- | :--- |
| Java / Java SE | Current |
| Object-oriented programming | Current |
| Console application | Current |
| JUnit | Planned |
| Build automation (Maven or Gradle) | Planned |
| Game framework | To be selected |

## 🚀 Getting started

### Prerequisites

- Java Development Kit (JDK), compatible with the source code
- Git (optional, for cloning the repository)
- A terminal or Java IDE, such as IntelliJ IDEA

### Run locally

Clone the repository using the URL available under GitHub's **Code** button, then open the project in your IDE and run `Main.java`.

For a flat source layout without package declarations, run the following commands from the directory containing the Java source files:

```bash
javac -d out *.java
java -cp out Main
```

If the project uses Java packages or a build tool, use the corresponding fully qualified main class or build command instead.

## 🗺️ Development roadmap

> Current milestone: **03.3 — Refactoring + Archer**. Later milestones are proposed directions, not completed features.

| Stage | Milestone | Status |
| :--- | :--- | :--- |
| 01 | Java fundamentals and character modeling | 🟢 Earlier stage |
| 02 | Character specialization and OOP | 🟢 Earlier stage |
| 03 | Combat interfaces and refactoring | 🟠 In progress |
| 04 | Combat engine and turn management | ⚪ Planned |
| 05 | Weapons, equipment and inventory | ⚪ Planned |
| 06 | Skills and status effects | ⚪ Planned |
| 07 | Enemies and encounter design | ⚪ Planned |
| 08 | Character progression and game state | ⚪ Planned |
| 09 | Persistence, error handling and architecture refinement | ⚪ Planned |
| 10 | Automated testing with JUnit | ⚪ Planned |
| 11+ | Game framework, graphical interface and playable RPG | ⚪ Proposed |

## 🎯 Learning objectives

- Encapsulation, inheritance, abstraction and polymorphism
- Interface-based design and separation of responsibilities
- Composition, validation and exception handling
- Refactoring and SOLID principles
- Collections, game-state management and persistence
- Unit testing, build automation and maintainable architecture

## 🤝 Feedback

Suggestions, bug reports and architectural feedback are welcome through GitHub Issues.

## 📜 License

No license is declared in this README. Refer to the repository's `LICENSE` file if one is provided.

---

<div align="center">

**KINGDOMS OF ASH**

*Every great kingdom begins with a single line of code.*

</div>
