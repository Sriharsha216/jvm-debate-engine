# JVM-Aware Adaptive Multi-Agent AI Debate Engine

### Exploring Modern Java, JVM Intelligence, and Resource-Aware AI Orchestration

![Java](https://img.shields.io/badge/Java-25-E76F00?style=for-the-badge&logo=openjdk)
![JVM](https://img.shields.io/badge/JVM-Runtime%20Intelligence-2563EB?style=for-the-badge)
![Maven](https://img.shields.io/badge/Apache-Maven-C71A36?style=for-the-badge)
![AI](https://img.shields.io/badge/AI-Multi--Agent%20Architecture-0D9488?style=for-the-badge)

## Overview

An independent experimental engineering project exploring
modern Java and the Java Virtual Machine (JVM) as a foundation
for adaptive, resource-aware multi-agent AI orchestration.

Inspired by the capabilities of the Java ecosystem, including
technologies developed through Oracle and the OpenJDK community,
this project investigates the intersection of artificial
intelligence, runtime observability, adaptive decision-making,
and performance engineering.

The framework integrates JVM runtime intelligence with
multi-agent execution strategies to explore how computational
resources can influence orchestration decisions.

## Motivation

As AI systems evolve toward multi-agent architectures,
efficient execution and computational resource management
become increasingly important.

This project explores a fundamental engineering question:

> Can JVM runtime intelligence reduce redundant operations
> in multi-agent AI orchestration while preserving
> reference-answer consistency?

## Experimental Highlights

| Performance Indicator | Observed Result |
|---|---:|
| Local Latency Reduction | 63.07% |
| Simulated Operation Reduction | 60.00% |
| Local Execution Speedup | 2.71x |
| Adaptive Lexical F1 Score | 98.72% |
| Generated-Word Reduction | 63.42% |
| Total Measured Executions | 180 |

Results were obtained through controlled local simulation
workloads, not live LLM inference.

## Exploring the Java Ecosystem

| Technology | Engineering Application |
|---|---|
| Java 25 | Modern application architecture |
| Java Virtual Machine | Runtime-aware execution |
| Java Flight Recorder | Runtime event profiling |
| Java Management Extensions | Resource observability |
| Java Virtual Threads | Lightweight concurrency |
| Java HTTP Server | REST service architecture |
| Apache Maven | Build and dependency management |
| Gson | JSON serialization |

The development environment uses Eclipse Temurin JDK 25,
an OpenJDK distribution.

## System Architecture

```mermaid
flowchart TD
    A[User Request] --> B[Debate Engine]
    B --> C[Generator Agent]
    C --> D[Reviewer Agent]
    D --> E[Disagreement Evaluator]
    E --> F[Adaptive Controller]
    G[JMX Runtime Telemetry] --> F
    F --> H{Execution Decision}
    H -->|Continue| C
    H -->|Optimize| D
    H -->|Stop| I[Final Answer]
    B --> J[Java Flight Recorder]
    B --> K[Benchmark Engine]
    K --> L[Performance Dashboard]
```

## Engineering Highlights

- JVM-aware adaptive execution
- Runtime-driven decision-making
- Multi-agent orchestration architecture
- Real-time JVM observability
- Java Flight Recorder integration
- Heuristic disagreement detection
- Heuristic contradiction detection
- Reference-answer evaluation
- Reproducible experimental benchmarking
- Interactive performance analytics dashboard
- Extensible AI provider architecture

## AI Provider Architecture

The framework includes provider abstractions designed
for integration with:

- Google Gemini
- NVIDIA Nemotron through OpenRouter
- Additional compatible language model providers

The current implementation uses scripted generator and
reviewer responses to isolate and evaluate orchestration
logic without external API dependencies.

JVM telemetry, execution measurements, runtime recordings,
and evaluation calculations are collected or computed
during actual local execution.

## Execution Strategies

### Single Agent

Executes one generator operation without reviewer feedback.

### Fixed Debate

Executes five predetermined debate rounds regardless
of answer agreement.

### Adaptive Debate

Uses disagreement scores and JVM runtime conditions
to determine whether execution should continue,
optimize, or stop.

## Benchmark Methodology

The experimental workload contains six technical questions
covering Java, data structures, operating systems, databases,
networking, and JVM concepts.

| Configuration | Value |
|---|---|
| Benchmark Questions | 6 |
| Execution Strategies | 3 |
| Trials per Question and Strategy | 10 |
| Warm-up Executions | 18 |
| Total Measured Executions | 180 |
| Real API Calls | 0 |
| Execution Mode | Simulation |

## Experimental Results

Recorded on 12 December 2026.

| Metric | Single Agent | Fixed Debate | Adaptive Debate |
|---|---:|---:|---:|
| Average Rounds | 1 | 5 | 2 |
| Average Operations | 1 | 10 | 4 |
| Average Latency | 60.62 ms | 588.00 ms | 217.16 ms |
| Average Heap Change | -0.70 MB | 0.30 MB | 0.08 MB |
| Total GC Events | 1 | 0 | 0 |
| Average Generated Words | 5.83 | 119.83 | 43.83 |
| Lexical F1 Score | 39.89% | 98.72% | 98.72% |
| Exact Match Rate | 0% | 83.33% | 83.33% |
| Detected Contradiction Rate | 0% | 0% | 0% |

Adaptive execution achieved identical reference-answer
overlap to fixed debate while requiring fewer simulated
operations within the evaluated scripted workload.

## Runtime Observability

The JVM monitoring subsystem collects:

- Java process CPU utilization
- JVM heap memory usage
- Maximum heap capacity
- Heap utilization percentage
- Platform thread count
- Garbage collection count
- Garbage collection time

Java Flight Recorder generates runtime recording files
for further performance analysis.

Heap measurements represent JVM heap usage rather than
total physical RAM consumption.

## Evaluation Methodology

The evaluation subsystem implements:

- Jaccard similarity
- Lexical disagreement scoring
- Heuristic contradiction detection
- Lexical precision and recall
- Lexical F1 score
- Exact-match evaluation
- Generated-word tracking

These metrics measure textual overlap and heuristic
indicators, not independent factual correctness.

## Project Structure

```text
jvm-debate-engine/
|-- src/main/
|   |-- java/io/jvmdebate/
|   |   |-- AdaptiveController.java
|   |   |-- AdaptiveDebateEngine.java
|   |   |-- AIProvider.java
|   |   |-- AIProviderManager.java
|   |   |-- AnswerEvaluator.java
|   |   |-- BenchmarkDataset.java
|   |   |-- BenchmarkEngine.java
|   |   |-- ContradictionDetector.java
|   |   |-- DisagreementEvaluator.java
|   |   |-- GeminiClient.java
|   |   |-- OpenRouterClient.java
|   |   |-- JVMMonitor.java
|   |   |-- JFRMonitor.java
|   |   |-- Server.java
|   |-- resources/static/
|       |-- index.html
|       |-- style.css
|       |-- app.js
|-- benchmarks/
|-- pom.xml
|-- .gitignore
|-- README.md
```

## Getting Started

### Prerequisites

- JDK 25
- Apache Maven
- Modern web browser

### Build

```bash
mvn compile dependency:copy-dependencies
```

### Run on Windows

```powershell
java -cp "target/classes;target/dependency/*" io.jvmdebate.Server
```

### Run on Linux or macOS

```bash
java -cp "target/classes:target/dependency/*" io.jvmdebate.Server
```

Open the application at:

http://localhost:8080

No external AI API key is required for simulation mode.

## REST API

| Method | Endpoint | Description |
|---|---|---|
| GET | /api/health | Application health |
| GET | /api/metrics | Live JVM metrics |
| GET | /api/providers | Provider configuration |
| POST | /api/debate | Execute debate |
| POST | /api/benchmark | Run experimental benchmark |
| POST | /api/recording | Generate JFR recording |

## Experimental Scope and Limitations

- Generator and reviewer responses are scripted.
- Meaningful simulated responses cover six predefined questions.
- Live Gemini and NVIDIA Nemotron inference is not enabled.
- Scripted responses are closely related to reference answers.
- Lexical F1 does not establish independent factual accuracy.
- Contradiction detection is heuristic.
- JVM measurements are process-wide.
- Execution latency includes monitoring overhead.
- Generated words are not actual LLM token counts.
- Performance results may vary across hardware and runtime conditions.

## Research Direction

The project establishes an experimental foundation for
further exploration of:

- JVM-aware AI infrastructure
- Resource-efficient multi-agent systems
- Adaptive inference orchestration
- Runtime-driven execution optimization
- Semantic disagreement evaluation
- Dynamic answer refinement
- Live multi-provider AI integration
- Token and API cost optimization
- Independent answer-quality evaluation

## Technology Acknowledgements

This independent engineering project explores technologies
developed and maintained across the Java and OpenJDK
ecosystems, including contributions from Oracle and the
wider open-source community.

The framework also explores architectural integration
with AI technologies from Google and NVIDIA.

This project is not affiliated with, sponsored by, or
endorsed by Oracle, Google, NVIDIA, or other technology
providers.

## Conclusion

This project demonstrates the potential of combining
modern Java technologies, JVM runtime observability,
and adaptive execution strategies within an experimental
multi-agent orchestration framework.

The observed results illustrate how adaptive stopping
can reduce redundant local execution while preserving
reference-answer overlap within a controlled simulation.