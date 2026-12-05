# Citrus test summary misses test with multiple Spring contexts

Minimal reproducer for a Citrus 5.2.1 issue where two successful TestNG tests
using different Spring application contexts are executed, but only one test is
included in the final Citrus test summary.

## Setup

The reproducer contains two minimal Citrus TestNG test classes:

- `FirstIT`
- `SecondIT`

Both extend `TestNGCitrusSpringSupport` and contain one empty Citrus test.

Each test class defines its own minimal Spring configuration using
`@ContextConfiguration`:

```java
@ContextConfiguration(classes = {FirstIT.Config.class})
public class FirstIT extends TestNGCitrusSpringSupport {

    @Configuration
    static class Config {}

    @Test
    @CitrusTest
    public void one() {
    }
}
```

`SecondIT` uses an equivalent but separate `SecondIT.Config`.

## Versions

- Citrus 5.2.1
- TestNG 7.12.0
- Java 25

## Build

Build the executable Citrus agent test JAR with:

```shell
mvn clean package -Ptest-jar
```

This creates:

```text
target/reproducer-zulip-chat-d20261203t1510-1.0-citrus-tests.jar
```

The POM explicitly configures

```text
org.citrusframework.agent.CitrusAgentServer
```

as the main class of the executable test JAR. This is necessary for this
reproducer with Citrus 5.2.1.

## Reproduce

Run the generated Citrus agent test JAR using the TestNG engine:

```shell
java \
  -Dcitrus.agent.test.engine=testng \
  -Dcitrus.agent.test.jar="$(pwd)/target/reproducer-zulip-chat-d20261203t1510-1.0-citrus-tests.jar" \
  -jar target/reproducer-zulip-chat-d20261203t1510-1.0-citrus-tests.jar
```

Citrus discovers both test classes:

```text
Running test ...FirstIT
Running test ...SecondIT
Found 2 test classes to execute
```

Both tests are executed successfully:

```text
✔ TEST SUCCESS: FirstIT.one
✔ TEST SUCCESS: SecondIT.two
```

TestNG also reports both tests as successful:

```text
Total tests run: 2, Passes: 2, Failures: 0, Skips: 0
```

## Expected behavior

The final Citrus test summary should contain both successful tests:

```text
✔ CITRUS TEST RESULTS

✔ SUCCESS (...) FirstIT.one
✔ SUCCESS (...) SecondIT.two

TOTAL: 2
PASSED: 2 (100.0%)
FAILED: 0 (0.0%)
```

## Actual behavior

Only the first test is included in the final Citrus test summary:

```text
✔ CITRUS TEST RESULTS

✔ SUCCESS (...) FirstIT.one

TOTAL: 1
PASSED: 1 (100.0%)
FAILED: 0 (0.0%)
```

`SecondIT.two` is therefore successfully executed by Citrus and reported as
successful during test execution, and TestNG counts both tests as successful,
but `SecondIT.two` is missing from the final Citrus test summary.