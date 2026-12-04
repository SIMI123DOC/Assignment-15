# Set1 Order Validation Rules Using Java

## Assignment Overview
This project demonstrates how Java Functional Interfaces and Streams can be used to validate e-commerce orders and calculate the final payable amount.

## Technologies Used
- Java
- Predicate
- Function
- BiFunction
- UnaryOperator
- Java Streams
- Optional
- Lambda Expressions

## Assignment Structure

```text
OrderValidation/
│
├── Order.java
├── Main.java
└── README.md
```

## Classes

### 1. Order.java
- Stores order details.
- Contains fields such as order ID, amount, pincode, stock availability, coupon status, and payment mode.
- Includes a constructor, getter methods, and `toString()`.

### 2. Main.java
- Creates 10 sample orders.
- Validates orders using Predicate.
- Combines conditions using `and()`, `or()`, and `negate()`.
- Filters valid orders using Streams.
- Calculates discounts and taxes using Function, UnaryOperator, and BiFunction.
- Searches orders using Optional.
- Demonstrates `map()`, `orElse()`, and `orElseThrow()`.
- Demonstrates anonymous inner classes and lambda expressions.

## Validation Rules

An order is valid when:

1. Order amount is greater than 0.
2. Pincode contains exactly 6 digits.
3. Stock is available.
4. Coupon is not expired.
5. Payment mode is UPI, CARD, or COD.

## Functional Interfaces Used

| Interface | Purpose |
|---|---|
| Predicate | Validates order conditions |
| Function | Extracts order amount |
| UnaryOperator | Applies 10% discount |
| BiFunction | Calculates tax |
| Optional | Handles missing orders |

## Payment Calculation

- Discount: 10%
- Tax: 18%

**Formula:**

```text
Discounted Amount = Original Amount × 0.90

Tax = Discounted Amount × 0.18

Payable Amount = Discounted Amount + Tax
```

## Sample Test Results

| Order ID | Expected Result |
|---|---|
| 101 | Valid |
| 102 | Invalid - Amount |
| 103 | Invalid - Pincode |
| 104 | Invalid - Stock |
| 105 | Invalid - Expired Coupon |
| 106 | Invalid - Payment Mode |
| 107 | Valid |
| 108 | Valid |
| 109 | Invalid - Pincode |
| 110 | Invalid - Expired Coupon |

**Total Orders:** 10

**Valid Orders:** 3

**Invalid Orders:** 7


## Conclusion

This Assignment demonstrates how Functional Interfaces, Lambda Expressions, Streams, and Optional simplify order validation, payment calculation, and null handling in Java.