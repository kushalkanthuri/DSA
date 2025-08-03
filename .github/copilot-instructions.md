# Copilot Instructions for DSA Codebase

## Overview

This codebase is a collection of Java programs organized by data structure and algorithm topics. Each folder (e.g., `Arrays/`, `2D Arrays/`, `Stacks/`, `Recursion/`, etc.) contains self-contained Java files demonstrating core concepts, algorithms, and patterns for that topic. There is no central build system or application entrypoint; each file is typically run independently for learning or demonstration purposes.

## Key Patterns & Conventions

- **File Structure:**
  - Each topic (e.g., Arrays, Stacks) is a directory with multiple Java files, each file usually containing a single class with a `main` method for demonstration.
  - Example: `Stacks/Implementation1.java` implements a static stack using an `ArrayList` and demonstrates usage in its `main` method.
- **Class & Method Design:**
  - Most classes are not public and are package-private for simplicity.
  - Inner static classes are used for encapsulating data structures (see `Stack` in `Implementation1.java`).
  - Methods are often static for ease of invocation from `main`.
- **No External Dependencies:**
  - All code uses only standard Java libraries. No build tools (Maven/Gradle) or external dependencies are present.
- **No Unified Build/Test:**
  - To run a program, compile and execute the specific `.java` file. Example (from the `DSA` root):
    ```powershell
    javac Stacks/Implementation1.java; java -cp Stacks Implementation1
    ```
  - There are no automated tests or test frameworks; output is typically printed to the console for manual inspection.
- **Naming:**
  - File and class names are descriptive of the algorithm or data structure implemented (e.g., `Kadanesmethod.java`, `Binarysearch.java`).
  - Some files may have minor typos or inconsistent casing (e.g., `Containduplicate.java`).
- **No Cross-File Dependencies:**
  - Each file is self-contained; there is no inter-file import or shared utility code.

## Examples

- **Stack Implementation:** See `Stacks/Implementation1.java` for a static stack with `push`, `pop`, `peek`, and `isEmpty` methods.
- **Algorithm Demos:** See `Arrays/Kadanesmethod.java` for Kadane's algorithm, or `Recursion/Factorial.java` for recursion basics.

## Agent Guidance

- When adding new examples, follow the pattern of a single class per file with a `main` method for demonstration.
- Do not introduce external dependencies or build tools.
- Keep code self-contained and focused on illustrating the algorithm or data structure.
- Use descriptive file and class names matching the topic and algorithm.

---

If any conventions or workflows are unclear, please request clarification or examples from the user.
