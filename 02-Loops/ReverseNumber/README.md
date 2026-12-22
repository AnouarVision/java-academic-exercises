# Reverse a Number

## Problem

Write a Java method that receives a non-negative integer and returns the number with its digits in reverse order.

The result is guaranteed to fit in a Java `int`.

## Input

The method receives one non-negative integer.

```text
512
```

## Output

Return the number obtained by reversing the digits.

```text
215
```

## Example

| Input | Expected output |
|:-----:|:---------------:|
| `512` | `215` |
| `1234` | `4321` |
| `1200` | `21` |
| `0` | `0` |

## Method Signature

```java
public static int reverseNumber(int number)
```

## Constraints

- The input is a non-negative integer.
- The result is representable as an `int`.
- Trailing zeros are removed when the reversed number is returned.
