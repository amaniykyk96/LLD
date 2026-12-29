# Java Design Patterns & Low-Level Design

![Language](https://img.shields.io/badge/Language-Java-orange)
![Focus](https://img.shields.io/badge/Focus-Low%20Level%20Design-blue)
![Status](https://img.shields.io/badge/Status-In%20Progress-yellow)
![PRs](https://img.shields.io/badge/PRs-Welcome-brightgreen)

## Overview

This repository is a comprehensive collection of software 
design patterns implemented in Java, accompanied by practical 
examples, real-world use cases, and hands-on practice problems.

The objective is not just to learn design patterns but to 
develop the ability to identify recurring design problems, 
evaluate trade-offs, and build scalable, maintainable, 
extensible, and loosely coupled software systems.

This repository also serves as a structured resource for 
Low-Level Design (LLD) and Object-Oriented Design interview 
preparation.

## Objectives

- Understand and apply SOLID principles.
- Master the 23 Gang of Four (GoF) design patterns.
- Identify when and when not to use a design pattern.
- Understand the trade-offs between different design approaches.
- Solve real-world Low-Level Design problems.
- Write clean, reusable, testable, and maintainable code.

## Object-Oriented Design Fundamentals

- [ ] Encapsulation
- [ ] Abstraction
- [ ] Inheritance
- [ ] Polymorphism
- [ ] Association
- [ ] Aggregation
- [ ] Composition
- [ ] Dependency
- [ ] UML Class Diagrams

## SOLID Principles

| Principle | Description |
|-----------|-------------|
| Single Responsibility | A class should have one reason to change. |
| Open/Closed | Open for extension, closed for modification. |
| Liskov Substitution | Subtypes must honour the contracts of their base types. |
| Interface Segregation | Clients should not depend on interfaces they do not use. |
| Dependency Inversion | Depend on abstractions rather than concrete implementations. |

## Design Patterns

Design patterns are reusable approaches to commonly occurring
problems in software design.

The GoF design patterns are classified into three categories.

### 1. Creational Design Patterns

Deal with object creation mechanisms, providing flexibility 
and reducing unnecessary dependencies.

- [ ] Singleton Pattern
- [ ] Factory Method Pattern
- [ ] Abstract Factory Pattern
- [ ] Builder Pattern
- [ ] Prototype Pattern

### 2. Structural Design Patterns

Deal with the composition of classes and objects to form
larger, flexible structures.

- [ ] Adapter Pattern
- [ ] Bridge Pattern
- [ ] Composite Pattern
- [ ] Decorator Pattern
- [ ] Facade Pattern
- [ ] Flyweight Pattern
- [ ] Proxy Pattern

### 3. Behavioral Design Patterns

Deal with communication, responsibilities, and interactions 
between objects.

- [ ] Chain of Responsibility Pattern
- [ ] Command Pattern
- [ ] Interpreter Pattern
- [ ] Iterator Pattern
- [ ] Mediator Pattern
- [ ] Memento Pattern
- [ ] Observer Pattern
- [ ] State Pattern
- [ ] Strategy Pattern
- [ ] Template Method Pattern
- [ ] Visitor Pattern


## Repository Structure

The proposed repository structure is:

```text
LLD/
├── design-patterns/
│   ├── creational/
│   │   ├── singleton/
│   │   ├── factory-method/
│   │   ├── abstract-factory/
│   │   ├── builder/
│   │   └── prototype/
│   │
│   ├── structural/
│   │   ├── adapter/
│   │   ├── bridge/
│   │   ├── composite/
│   │   ├── decorator/
│   │   ├── facade/
│   │   ├── flyweight/
│   │   └── proxy/
│   │
│   └── behavioral/
│       ├── strategy/
│       ├── observer/
│       ├── state/
│       ├── command/
│       └── ...
│
├── practice-problems/
│   ├── beginner/
│   ├── intermediate/
│   └── advanced/
│
└── README.md
```

## Design Principles

The implementations in this repository aim to follow:

- SOLID Principles
- DRY — Don't Repeat Yourself
- KISS — Keep It Simple, Stupid
- YAGNI — You Aren't Gonna Need It
- Separation of Concerns
- Loose Coupling and High Cohesion
- Composition over Inheritance
- Programming to Interfaces

## Getting Started

### Prerequisites

- Java Development Kit (JDK 17 or above recommended)
- Basic understanding of Java and OOP
- Any Java IDE (IntelliJ IDEA, Eclipse, or VS Code)

Navigate to the relevant design pattern or practice problem
to explore its implementation and documentation.


## Contributions

Suggestions, improvements, alternative implementations,
and additional practice problems are always welcome.

## Repository Status

This repository is actively being developed as part of a 
continuous learning journey in software design, object-oriented
programming, and software engineering.

---

**Design patterns are not solutions to memorize, but 
approaches to recognize, understand, and apply when 
the problem demands them.**

If you find this repository useful, consider giving it a star.
