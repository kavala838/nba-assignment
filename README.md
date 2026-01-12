# NBA Automation – Core Product

## 1. How to Run

### Prerequisites

* Java 17
* Chrome / Edge / Firefox
* Internet (for Selenium Manager / drivers)

Check:

```bash
java -version
```

### Run Core Tests

#### Windows

Core product:

```bat
gradlew :core-product-tests:test -Dheadless=false
```

With options:

```bat
gradlew :core-product-tests:test -Dbrowser=chrome -Dheadless=false -Denv=qa
```

DP2 product:

```bat
gradlew :dp2-product-tests:test -Dheadless=false
```

With options:

```bat
gradlew :dp2-product-tests:test -Dbrowser=edge -Dheadless=false -Denv=qa
```

---

#### Linux / macOS

Make wrapper executable once:

```bash
chmod +x gradlew
```

Core product:

```bash
./gradlew :core-product-tests:test -Dheadless=false
```

With options:

```bash
./gradlew :core-product-tests:test -Dbrowser=chrome -Dheadless=false -Denv=qa
```

DP2 product:

```bash
./gradlew :dp2-product-tests:test -Dheadless=false
```

With options:

```bash
./gradlew :dp2-product-tests:test -Dbrowser=edge -Dheadless=false -Denv=qa
```

---

### Common Parameters

| Param    | Example | Meaning        |
| -------- | ------- | -------------- |
| browser  | chrome  | Browser to use |
| headless | true    | Headless mode  |
| env      | qa      | Environment    |

Reports:

```
core-product-tests/build/reports/tests/test/index.html
```

Outputs:

```
build/outputs/
```

---

## 2. Architecture (Minimal)

### Structure

```
automation-framework/   -> Shared framework (TAF)
core-product-tests/     -> Core product tests
```

### Product Side (Core)

```
core-product-tests
  features/         -> Cucumber scenarios
  steps/            -> Step definitions
  pages/            -> Page objects
  core-product.yaml -> URLs & product config
```

Core module:

* Defines business scenarios
* Uses Page Objects
* Reads URLs from YAML
* Never manages driver directly

---

### Framework Side (TAF)

```
automation-framework
  driver/    -> DriverFactory, DriverManager
  config/    -> YAML config loader
  cucumber/  -> Hooks
  basepage/  -> Common UI actions
  util/      -> CSV, waits, helpers
```

Framework:

* Starts browser
* Reads YAML + system props
* Manages driver lifecycle
* Takes screenshot on failure
* Provides reusable utilities

---

### Runtime Flow

```
Gradle
  -> TestNG
     -> Cucumber Runner
        -> Hooks.before()
           - Load YAML
           - Start driver
        -> Steps -> Pages -> BasePage
        -> Hooks.after()
           - Screenshot if failed
           - Quit driver
```

---

### Config Flow

```
defaults.yaml
   +
core-product.yaml
   +
-Dbrowser, -Dheadless
   =
Final runtime config
```

Priority:

```
System > Product YAML > Defaults
```

---

## 3. Why This Design

* Core product focuses only on test logic
* Framework handles all technical work
* Easy to switch browser/env
* Easy to add new product later
