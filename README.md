# Cats-Actors Samples

This repository contains various examples demonstrating the usage of `cats-actors`. Each sample illustrates different features and capabilities of the `cats-actors` library.

Framework: https://github.com/suprnation/cats-actors/

## Project structure

Each sample is an independent sbt subproject cross-compiled for **JVM**, **Scala.js** and **Scala Native**:

```
sample1/   → JungleChaos              (actors + receive timeout)
sample2/   → CatCafeFSM               (FSM)
sample3/   → CatCircus                (supervision)
sample4/   → LogicCircuitSimulator    (logic circuits)
sample5/   → WalletActor              (become / transactions)
sample6/   → Sample6                  (backpressure)
```

---

## Running on JVM

```bash
# Run directly
sbt "sample1JVM/run"

# Or with runMain if multiple main classes exist
sbt "sample1JVM/runMain com.suprnation.JungleChaos"
```

## Producing a JAR

```bash
sbt "sample1JVM/package"
# Output: sample1/.jvm/target/scala-2.13/sample1_2.13-0.1.0-SNAPSHOT.jar

# Fat JAR with all dependencies (requires sbt-assembly or similar)
# Or use publishLocal to install in local Ivy cache:
sbt "sample1JVM/publishLocal"
```

---

## Running on Scala.js (Node.js)

Requires [Node.js](https://nodejs.org) installed.

```bash
sbt "sample1JS/run"
```

To produce a `.js` file:

```bash
sbt "sample1JS/fastLinkJS"
# Output: sample1/.js/target/scala-2.13/sample1-fastopt/

sbt "sample1JS/fullLinkJS"
# Output: sample1/.js/target/scala-2.13/sample1-opt/
```

Run the generated file with Node.js:

```bash
node sample1/.js/target/scala-2.13/sample1-fastopt/main.js
```

---

## Building a native executable (Scala Native)

Requires [LLVM/Clang](https://llvm.org) installed (`brew install llvm` on macOS).

```bash
# Link (build the binary)
sbt "sample1Native/nativeLink"

# The binary is produced at:
# sample1/.native/target/scala-2.13/native/com.suprnation.JungleChaos

# Run it directly
./sample1/.native/target/scala-2.13/native/com.suprnation.JungleChaos
```

### All samples at once

```bash
sbt "sample1Native/nativeLink" \
    "sample2Native/nativeLink" \
    "sample3Native/nativeLink" \
    "sample4Native/nativeLink" \
    "sample5Native/nativeLink" \
    "sample6Native/nativeLink"
```

### Native binary locations

| Sample | Binary |
|--------|--------|
| sample1 | `sample1/.native/target/scala-2.13/native/com.suprnation.JungleChaos` |
| sample2 | `sample2/.native/target/scala-2.13/native/com.suprnation.CatCafeFSM` |
| sample3 | `sample3/.native/target/scala-2.13/native/com.suprnation.CatCircus` |
| sample4 | `sample4/.native/target/scala-2.13/native/com.suprnation.samples.logic.LogicCircuitSimulator` |
| sample5 | `sample5/.native/target/scala-2.13/native/com.suprnation.samples.Main` |
| sample6 | `sample6/.native/target/scala-2.13/native/com.suprnation.Sample6` |

---

## Samples

## Sample 1: Jungle Chaos

This sample demonstrates a scenario where multiple actors interact with each other in a jungle setting, involving tourists and banana-snatching monkeys. Tourists arrive with a certain number of bananas, which are then targeted by the `BananaSnatcher` actors. The `BananaGuardian` oversees this interaction, ensuring the tourists are appropriately handled.

## Sample 2: Cat Café FSM

This sample showcases the use of finite state machines (FSM) within the `cats-actors` library. The actors represent cats with different states such as Happy, Sleepy, and Hungry. Each state defines specific behaviors and transitions triggered by events like greeting, playing, napping, and eating. The example simulates interactions in a cat café, with patrons greeting the cats and the cats responding based on their current state.

## Sample 3: Cat Circus Supervision

This sample highlights the supervision strategy in `cats-actors`. The `CatJuggler` actor juggles `BallOfYarn` objects, and the `Ringmaster` oversees the juggling act. If a ball is dropped, the actor throws an error, and the supervision strategy determines how to handle the failure (e.g., restarting the actor). The `Ringmaster` ensures the show continues by restarting the juggler when necessary.

## Sample 4: Logic Circuit Simulator

This sample demonstrates how to use `cats-actors` to simulate a digital logic circuit. The actors represent various logic gates (e.g., AND, OR, NOT) and wires that carry boolean signals. The sample constructs a demultiplexer (demux) circuit, showing how the actors can be wired together to simulate complex logic circuits. This example also illustrates the power of combining actors with functional programming to create dynamic and reactive systems.

## Sample 5: Alice Sends Money to Bob

Sample 5 demonstrates how cats-actors facilitate concurrent wallet management for financial transactions. It showcases actors representing Alice and Bob's wallets, handling deposit and withdrawal operations atomically. This sample underscores cats-actors' capability in ensuring transactional integrity and concurrent state management.

## Sample 6: Backpressure

Sample 6 demonstrates how to bridge cats-actors with FS2 streams using backpressure. A `ReplyingActor` wraps a bounded queue and returns `Ack` or `Fail` to the producer depending on available capacity. The producer retries on `Fail`, ensuring no data is lost while naturally throttling the emission rate to match the consumer.
