# Visitor in Kotlin

**Pattern type:** Behavioral (GoF).

Invoice items dispatch to type-specific visitor methods. Separate visitors compute illustrative tax in cents and export text.

## Design tradeoff

Adding a new operation leaves item classes unchanged. A new item type requires updating all visitors.

## Big O complexity

Visiting one fixed-width item takes O(1) time and space; visiting n items takes O(n) time.

## Run the example and tests

With the Kotlin/JVM command-line compiler and a JDK installed, run

```sh
kotlinc VisitorExample.kt PatternTest.kt -d example.jar
kotlin -classpath example.jar VisitorExampleKt
kotlin -classpath example.jar PatternTest
```

Example output

```text
service,500
50
```
