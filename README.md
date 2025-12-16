# Banking Service - Technical Test

## What I Built

A simple banking system with deposit, withdraw, and statement printing. Pretty straightforward but had some interesting challenges.

## How to Run

```bash
# Run tests
mvn test

# Or run the demo
mvn compile
java -cp target/classes Demo
```

## What's Inside

**Main Classes:**
- `AccountService` - Interface they provided
- `Account` - My implementation
- `Transaction` - Helper class to store transaction data
- `AccountTest` - JUnit tests (7 tests total)

**The three operations:**
- `deposit(amount)` - Add money
- `withdraw(amount)` - Take money out
- `printStatement()` - Show transaction history

## Things I Figured Out

### 1. Transaction Storage

At first I was thinking about just storing the balance, but then realized I need to show the history. So I created a Transaction class that stores:
- Date of transaction
- Amount (positive for deposit, negative for withdrawal)
- Balance after that transaction

This way I can print the full history later.

### 2. Printing in Reverse Order

The example showed newest transactions first, which makes sense (like real bank statements). Had to loop backwards through the ArrayList:

```java
for (int i = transactions.size() - 1; i >= 0; i--)
```

Almost forgot the `-1` at first which would have caused an IndexOutOfBoundsException!

### 3. Validation

Added basic checks:
- Can't deposit/withdraw negative amounts
- Can't withdraw more than balance
- Throw `IllegalArgumentException` with clear messages

Kept it simple - just what's needed.

### 4. Date Handling

Used `LocalDate` for dates since we're on Java 17. It's cleaner than the old `Date` class. For the demo I added a helper method to set specific dates for testing (since the example shows dates from 2012).

### 5. Balance Calculation

I store the balance with each transaction instead of calculating it every time. This makes printing faster - just read the stored balance instead of summing everything up.

Trade-off: Uses a bit more memory, but makes printing O(N) instead of O(N²).

## Design Choices

**Why ArrayList?**
Test said to use ArrayList. It's fine for this - we're just adding transactions and reading them back.

**Why immutable Transaction class?**
Once a transaction happens, it shouldn't change. Made all fields final.

**Why store balance in each transaction?**
Performance - don't have to recalculate balance every time we print.

## Testing

Wrote 7 JUnit tests covering:
- Basic deposit/withdraw
- Multiple transactions
- Negative amount validation
- Insufficient balance check
- Statement printing

All tests pass ✓

## What I Learned

- Storing calculated values (like balance) can improve performance
- Reverse iteration needs `size() - 1` not `size()`
- Clear error messages make debugging easier

## Time Spent

About 2 hours:
- 30 min understanding requirements
- 1 hour coding and testing
- 30 min adding tests and docs

## Notes

- Using `int` for money (test requirement). In real life would use BigDecimal
- Date format is DD/MM/YYYY
- Kept it simple - no over-engineering
