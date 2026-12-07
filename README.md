# Java Blackjack Simulator (MVC Architecture)

An object-oriented Java application that simulates a full casino Blackjack game between a human player and an automated dealer. Built with strict adherence to the Model-View-Controller (MVC) architectural pattern, featuring dynamic hand splitting, transactional bank management, dealer Soft 17 rules, dynamic Sabot shuffling, and comprehensive automated JUnit 5 testing.

## Overview

Developed as the final project for the **Object-Oriented Programming** course at the *University of Urbino Carlo Bo* (Academic Year 2025/2026). 

The software isolates domain business logic, game loop control, and console presentation, providing a clean modular codebase that adheres to core software engineering principles.

## Objectives

* Implement an extensible, decoupled Blackjack game engine using Java.
* Apply the **Model-View-Controller (MVC)** architectural design pattern.
* Enforce core casino Blackjack rules including Split, Double Down, Push payouts, and Dealer Soft 17 behavior.
* Provide dynamic score evaluation handling dual-value Aces (1 or 11).
* Maintain strict memory efficiency and algorithmic accuracy across card extraction and financial checks.

## Key Features

* **MVC Separation**: Clear demarcation between state management (Model), execution flow (Controller), and text-based console output (View).
* **Dealer Soft 17 Execution**: Automated dealer logic that continues hitting on soft 17 values and stands on hard 17 or higher.
* **Dynamic Hand Splitting (Split)**: Converts a matching pair into two separate, independently played hands with individual betting states.
* **Dynamic Ace Evaluation**: Recalculates hand totals in real-time, automatically converting Aces from 11 to 1 to prevent unintended busts.
* **Transactional Bank System**: Prevents illegal bets or deficits by validating wallet liquidity prior to authorizing any player action.
* **6-Deck Sabot Engine**: Generates 312 cards dynamically via enumerations, shuffles using native algorithms, and extracts cards in $O(1)$ constant time using a `LinkedList`.
* **Dynamic Move Filtering**: Computes playable actions (`HIT`, `STAND`, `SPLIT`, `DOUBLE`) per turn based on hand rules and remaining player funds.

## Technologies Used

* **Language**: Java (JDK 17+)
* **Architecture**: Model-View-Controller (MVC)
* **Testing**: JUnit 5
* **Data Structures**: `ArrayList`, `LinkedList`, Java Enums, Java Stream API
* **Modeling**: Unified Modeling Language (UML)

## Project Structure

```text
src/
├── model/
│   ├── BancaImpl.java          # Player financial bank management
│   ├── BancoImpl.java          # Dealer state & Soft 17 behavior
│   ├── CartaImpl.java          # Individual card representation
│   ├── GiocatoreImpl.java      # Player entity containing dynamic hand list
│   ├── ManoImpl.java           # Card hand score logic & split handling
│   ├── PuntataImpl.java        # Bet transaction handling
│   ├── SabotImpl.java          # 6-deck card generator and fast deck pull
│   └── enums/                  # Seme, Valore, Esito, Mossa enumerations
├── view/
│   ├── BlackjackView.java      # View interface contract
│   └── ConsoleBlackjackView.java # Console rendering implementation
├── controller/
│   └── MotoreDiGioco.java      # Game engine loop and flow coordinator
└── test/
    ├── BancoImplTest.java      # JUnit tests for dealer rules
    ├── BancaImplTest.java      # JUnit tests for financial checks
    ├── GiocatoreImplTest.java  # JUnit tests for player operations
    ├── ManoImplTest.java       # JUnit tests for scoring & split validation
    └── SabotImplTest.java      # JUnit tests for deck shuffling and pull logic
