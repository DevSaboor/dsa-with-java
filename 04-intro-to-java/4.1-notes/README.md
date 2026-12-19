# ☕ Introduction to Java — Architecture, Execution & Setup

Java is a high-level, general-purpose programming language designed to let developers write readable programs that can run across different operating systems through the Java platform.

This chapter introduces:

* Why programming languages exist
* How Java code becomes executable
* Source code and bytecode
* Platform independence
* JDK, JRE, JVM, and JIT
* The basic JVM execution process
* Installing Java
* Setting up Java with VS Code

---

## 1. 🤔 Why Do We Use Programming Languages?

Computers ultimately execute **machine instructions**, which are represented at the hardware level as binary data.

Humans, however, do not want to write programs directly as sequences of machine instructions.

Imagine trying to express:

```text
Read three numbers
Compare them
Find the largest
Display the result
```

using only `0`s and `1`s.

That would be extremely difficult to write, understand, and maintain.

Programming languages provide a layer of abstraction between humans and machine hardware.

```text
Human
  ↓
Programming Language
  ↓
Translation
  ↓
Machine Instructions
  ↓
Computer Hardware
```

Languages such as Java allow us to express program logic in a form that is much easier for humans to understand.

---

## 2. 📄 Java Source Code

When you write a Java program, the code is stored in a file ending with:

```text
.java
```

For example:

```text
Main.java
```

This is called **source code**.

Source code is written using Java's syntax and is intended to be read and modified by programmers.

However, the computer does not directly execute the `.java` source file.

Java uses a compilation step to transform the source code into another form.

---

## 3. 🚀 From Java Source Code to Execution

The basic Java execution flow is:

```mermaid
flowchart TD
    A["JAVA SOURCE CODE<br/>Main.java"] --> B["JAVA COMPILER<br/>javac"]
    B --> C["JAVA BYTECODE<br/>Main.class"]
    C --> D["JVM"]
    D --> E["NATIVE MACHINE CODE"]
    E --> F["HARDWARE"]
```

There are three important things to understand:

### Source Code

```text
.java
```

Human-readable Java code written by the programmer.

### Bytecode

```text
.class
```

Intermediate instructions produced by the Java compiler.

### JVM

The **Java Virtual Machine** executes Java bytecode on the host system.

---

## 4. ⚙️ What Does the Java Compiler Do?

The Java compiler is called:

```text
javac
```

It is included with the **JDK**.

Conceptually:

```text
Main.java
    │
    │ javac
    │
    ▼
Main.class
```

The compiler checks the Java source code and translates it into **bytecode**.

Bytecode is not the same thing as native machine code.

It is an intermediate representation designed to be executed by a JVM.

---

## 5. 🧬 What Is Bytecode?

**Bytecode** is the intermediate instruction format generated from Java source code.

For example:

```text
Java Source
    ↓
.java
    ↓
Compiler
    ↓
Bytecode
    ↓
.class
```

The important property of bytecode is that it is **platform-independent**.

The same compiled bytecode can be used on different operating systems, provided an appropriate JVM is available.

---

## 6. 🌍 Why Is Java Platform Independent?

Consider a traditional compiled language such as C or C++.

A simplified model is:

```text
C/C++ Source
      ↓
Compiler
      ↓
Native Machine Code
      ↓
Specific Platform
```

The generated executable is tied to the target platform.

Java takes a different approach:

```text
Java Source
     ↓
Compiler
     ↓
Bytecode
     ↓
JVM
     ↓
Host Machine
```

The bytecode acts as an intermediate layer between the Java program and the underlying operating system/hardware.

Therefore:

```mermaid
flowchart TD
    A["SAME JAVA BYTECODE<br/>Main.class"] --> W["WINDOWS"]
    A --> L["LINUX"]
    A --> M["MACOS"]
    W --> WJ["JVM"]
    L --> LJ["JVM"]
    M --> MJ["JVM"]
```

This is the basic idea behind:

> **Write Once, Run Anywhere (WORA)**

### Important Detail

The **bytecode is platform-independent**.

The **JVM itself is platform-specific**.

A Windows machine needs a JVM implementation designed for Windows.

A Linux machine needs a JVM implementation designed for Linux.

So the real idea is:

```text
Platform-independent bytecode
            +
Platform-specific JVM
            ↓
Execution on that platform
```

---

## 7. 🧰 JDK, JRE, JVM & JIT

These names are easy to mix up.

Think of them as different parts of the Java ecosystem:

```text
JDK
 ├── Development Tools
 └── Runtime Environment
        └── JVM
             ├── Interpreter
             ├── JIT Compiler
             └── Garbage Collector
```

---

### JDK — Java Development Kit

The **JDK** is the main package used for Java development.

It provides tools required to:

* Compile Java programs
* Run Java programs
* Debug programs
* Package applications
* Generate documentation

One important tool is:

```text
javac
```

the Java compiler.

#### Simple way to remember it

> **JDK = tools for developing Java applications.**

If you are learning Java and writing your own programs, you want a **JDK**.

---

### JRE — Java Runtime Environment

The **JRE** is the runtime environment historically used to describe the components required to run Java applications.

Conceptually:

```text
JRE
 ├── JVM
 └── Java Runtime Libraries
```

#### Important Modern Note

For modern Java releases, you generally install a **JDK**, rather than separately installing a standalone JRE.

The JDK provides the runtime needed to execute Java programs.

So for this course:

> **Install the JDK. You do not need to hunt for a separate JRE.**

---

### JVM — Java Virtual Machine

The **JVM** is the environment that executes Java bytecode.

Its job includes:

* Loading classes
* Verifying bytecode
* Executing bytecode
* Managing runtime memory
* Supporting garbage collection

Conceptually:

```text
.class Bytecode
       ↓
      JVM
       ↓
Machine-specific execution
```

The JVM is one of the main reasons Java can execute the same bytecode on different platforms.

---

### JIT — Just-In-Time Compiler

The **JIT compiler** is part of the JVM's execution machinery.

The JVM can initially interpret bytecode, but repeatedly interpreting the same code is not always the most efficient approach.

The JIT can identify frequently executed code and compile it into native machine code.

Conceptually:

```text
Bytecode
   ↓
JVM execution
   ↓
Frequently executed code
   ↓
JIT compilation
   ↓
Native machine code
```

This allows frequently executed parts of a program to run more efficiently.

#### Simple distinction

```text
javac
  ↓
.java → .class
```

while:

```text
JIT
  ↓
bytecode → optimized native machine code
```

They operate at different stages.

---

## 8. 🗺️ The Complete Java Execution Picture

Putting everything together:

```mermaid
flowchart TD
    DEV["DEVELOPMENT"] --> S["Java Source Code<br/>.java"]
    S -- "javac" --> B["Java Bytecode<br/>.class"]
    B --> J["JVM"]
    J --> CL["Class Loading"]
    J --> I["Interpreter"]
    J --> JIT["JIT"]
    CL --> N["Native Execution"]
    I --> N
    JIT --> N
    N --> H["Hardware"]
```

The key distinction is:

```text
Compiler
→ produces bytecode

JVM
→ executes bytecode

JIT
→ optimizes frequently executed bytecode into native code
```

---

## 9. 🏃 JVM Execution Process

When a Java program is started, the JVM performs several major tasks.

A simplified view is:

```mermaid
flowchart TD
    IN["INPUT<br/>.class bytecode"] --> CL["LOADING<br/>Class Loader"]
    CL --> V["VERIFICATION<br/>Verification"]
    V --> EE
    subgraph EE["EXECUTION: Execution Engine"]
        direction LR
        INT["Interpreter path<br/>(line by line)"] -. "optimizes" .-> JIT["Compiler path: JIT Compiler<br/>(compiled machine code)"]
    end
    INT --> OUT["OUTPUT<br/>Native Execution"]
    JIT --> OUT
    OUT --> SR["System Resources"]
```

You do not need to memorize every internal JVM detail yet.

The important stages are:

---

### Class Loading

The **Class Loader** loads required `.class` files into the JVM.

It makes the classes available to the runtime.

---

### Verification

The JVM performs checks on loaded bytecode to ensure that it follows the required structural and safety rules.

This is part of Java's runtime safety model.

---

### Execution

The JVM's execution engine executes the loaded bytecode.

This involves components such as:

* Interpreter
* JIT compiler
* Garbage collector

---

## 10. ♻️ Garbage Collection

Java automatically manages much of its dynamically allocated memory through **garbage collection**.

When an object is no longer reachable by the running program, it can eventually become eligible for garbage collection.

Conceptually:

```text
Object created
     ↓
Object is being used
     ↓
No longer reachable
     ↓
Eligible for garbage collection
     ↓
Memory may eventually be reclaimed
```

Garbage collection is automatic.

You do not manually free ordinary Java objects in the way manual-memory-management languages require.

> **Eligible for garbage collection does not mean "deleted immediately."**

---

## 11. 🧠 Java Memory — Basic Picture

At this stage, only a high-level understanding is necessary.

A simplified JVM memory picture is:

```mermaid
flowchart TD
    M["JVM MEMORY"] --> S["STACK"]
    M --> H["HEAP"]
    S --> S2["Active calls<br/>Local data"]
    H --> H2["Objects / arrays<br/>dynamically allocated"]
```

### Stack

The stack is associated with active method calls and their execution frames.

It can contain local variables and other information needed by active calls.

### Heap

The heap is the main area used for dynamically allocated objects and arrays.

### Important

Do not memorize:

> "Everything primitive goes on the stack and everything object-related goes on the heap."

That is an oversimplification of JVM implementation details.

For now, remember:

```text
Stack → active method-call frames
Heap  → dynamically allocated objects and arrays
```

---

## 12. ⏳ Compile Time vs. Runtime

Java development involves two major stages.

### Compile Time

The compiler processes your source code.

```text
.java
  ↓
javac
  ↓
.class
```

The compiler checks the source and produces bytecode.

---

### Runtime

The JVM executes the generated bytecode.

```text
.class
  ↓
JVM
  ↓
Execution
```

So:

```text
Compile Time
    ↓
Source → Bytecode

Runtime
    ↓
Bytecode → Execution
```

This distinction will become useful later when you encounter **compile-time errors** and **runtime errors**.

---

## 13. 💡 A Real-World Mental Model

Think of Java like a translator system.

```text
You
 ↓
Write instructions in Java
 ↓
javac
 ↓
Translate them into Java bytecode
 ↓
JVM
 ↓
Adapt that bytecode for the current machine
 ↓
Hardware executes it
```

This is not a literal translation of every bytecode instruction one-by-one at every moment because modern JVMs can interpret and JIT-compile code.

It is simply a useful beginner mental model for understanding the architecture.

---

## 🛠️ Java & VS Code Setup

Now that we understand what Java needs to run, we can set up the development environment.

For this course, the basic setup is:

```text
JDK
 +
VS Code
 +
Java Extension Pack
 =
Java Development Environment
```

---

### Step A — Install the JDK

A **JDK (Java Development Kit)** is required to develop Java applications because it includes tools such as the Java compiler.

For learning, use a current **LTS JDK**.

As of this chapter's current environment, **JDK 25 is the latest LTS release**.

You can use a distribution such as:

* [Oracle JDK](https://www.oracle.com/java/technologies/downloads/)
* [OpenJDK](https://openjdk.org/)
* Another reputable OpenJDK distribution

The important part for this course is that you have a working JDK installation.

---

### Step B — 🔍 Verify Java Installation

Open a terminal or Command Prompt and run:

```bash
java --version
```

Then:

```bash
javac --version
```

Both should report an installed JDK version.

For example:

```text
java 25.x.x
javac 25.x.x
```

#### What do they verify?

| Command           | Purpose                                    |
| ----------------- | ------------------------------------------ |
| `java --version`  | Checks the Java runtime                    |
| `javac --version` | Checks that the Java compiler is available |

If `java` works but `javac` does not, you may have only a runtime available or your JDK is not correctly configured in `PATH`.

---

### Step C — 💻 Install Visual Studio Code

**[Visual Studio Code (VS Code)](https://code.visualstudio.com/download)** is a source-code editor that can be configured for Java development.

It is available for:

* Windows
* Linux
* macOS

If you are following this course on Linux, VS Code works perfectly well there too.

---

### Step D — 🧩 Install Java Extensions

For the core Java development experience in VS Code, install Microsoft's:

#### Extension Pack for Java

It provides tools for:

* Java language support
* Code completion
* Error detection
* Debugging
* Testing
* Maven support
* Java project management

Microsoft's current VS Code documentation recommends the **Extension Pack for Java** for core Java development.

#### Installation

1. Open **VS Code**.
2. Open the **Extensions** panel.
3. Search for:

   ```text
   Extension Pack for Java
   ```
4. Install the Microsoft-published extension pack.

---

### Step E — 🔍 Verify Java in VS Code

Open the VS Code integrated terminal.

Run:

```bash
java --version
```

Then:

```bash
javac --version
```

If both work, your JDK is accessible from VS Code.

The Java extension pack should also provide features such as:

* Syntax highlighting
* Code completion
* Error detection
* Running programs
* Debugging
* Testing

---

### Step F — 🧪 Your First Environment Check

Before moving into Java syntax, make sure these three things work:

```mermaid
flowchart TD
    A["1. JDK INSTALLED<br/>java --version<br/>javac --version"] --> B["2. VS CODE INSTALLED"]
    B --> C["3. EXTENSION PACK INSTALLED"]
    C --> D(["READY FOR JAVA"])
```

At this point, you have the environment required for the next chapter.

---

## 14. 📋 Quick Summary

| Concept           | Meaning                                                                            |
| ----------------- | ---------------------------------------------------------------------------------- |
| `.java`           | Java source-code file                                                              |
| `javac`           | Java compiler                                                                      |
| `.class`          | Compiled Java bytecode                                                             |
| Bytecode          | Intermediate instructions executed by a JVM                                        |
| JDK               | Development kit containing Java development tools and runtime components           |
| JRE               | Conceptual runtime environment; modern JDKs provide the runtime needed to run Java |
| JVM               | Virtual machine that loads and executes bytecode                                   |
| JIT               | JVM component that compiles frequently executed code to native machine code        |
| Class Loader      | Loads classes into the JVM                                                         |
| Garbage Collector | Automatically reclaims memory from unreachable objects                             |
| Stack             | Runtime area associated with active method-call frames                             |
| Heap              | Runtime area used for dynamically allocated objects and arrays                     |

---

## 🔑 Key Takeaways

* Programming languages provide a human-readable way to express computer instructions.
* Java source code is stored in `.java` files.
* `javac` compiles Java source code into `.class` bytecode.
* Bytecode is an intermediate, platform-independent representation.
* The JVM executes Java bytecode on a specific platform.
* Java's platform independence comes from the combination of **platform-independent bytecode** and **platform-specific JVM implementations**.
* **JDK** is what you install for Java development.
* The **JVM** executes bytecode.
* The **JIT compiler** optimizes frequently executed code during runtime.
* Garbage collection automatically reclaims memory from unreachable objects.
* Compile time and runtime are different stages.
* VS Code can provide a complete Java development environment when configured with the Java extensions.
* For this course, the practical setup is: JDK + VS Code + Extension Pack for Java

---

⬅️ **Previous:** [Chapter 3 — Introduction to DSA](../../03-intro-to-dsa/3.1-notes/) &nbsp;|&nbsp; 🏠 [Home](../../README.md) &nbsp;|&nbsp; **Next:** [Chapter 5 — Java Basics](../../05-java-basics/5.1-notes/) ➡️
