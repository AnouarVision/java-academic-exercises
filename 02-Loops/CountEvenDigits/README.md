# Even Digit Counter

## Problem

Write a Java program that reads an integer and counts how many of its digits are even.

The digit `0` is considered even.

## Input

The program receives one integer as input.

```text
123450
```

## Output

Print the number of even digits in the input integer.

```text
4
```

## Example

**Input**

```text
123450
```

**Output**

```text
4
```

The even digits are `2`, `4`, `0` and `0`.

## Method Signature

```java
public static int even(int number)
```

## Constraints

- The input can be positive or negative.
- The sign must not be counted as a digit.
- The program does not handle overflow or values outside the Java `int` range.
- Valid input values are in the range `-2147483648` to `2147483647`.

## Edge Cases

| Input | Expected output | Reason |
|:-----:|:---------------:|:-------|
| `0` | `1` | Zero is an even digit. |
| `13579` | `0` | The input contains no even digits. |
| `24680` | `5` | Every digit is even, including zero. |
| `-2468` | `4` | The minus sign is ignored and every digit is even. |
