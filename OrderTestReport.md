# Automation Exercise - Order & Checkout Test Report

**Owner:** Mohamed Diaa | **Scope:** Order and checkout | **Stack:** Java, Selenium WebDriver, JUnit 5, Chrome

**Test class:** [OrderTests.java](src/test/java/com/bua/automation/OrderTests.java)

## Execution summary

An earlier local JUnit run passed **4 tests with 0 failures and 0 errors**. Test data changed afterwards. The current `main` snapshot was not re-run for this report; the earlier result is historical, not a current pass or a combined-suite result.

Each test starts a fresh Chrome session, uses a 15-second explicit wait and quits the browser afterward.

## Test cases

### OR-01 - Guest checkout (`guestCannotCheckout`)
**Precondition:** fresh guest session. **Steps:** add Blue Top, view the cart and proceed to checkout. **Expected/assertion:** the checkout modal contains "Register / Login account to proceed on checkout."

### OR-02 - Checkout review (`checkoutReview`)
**Precondition:** a new test user is created and Blue Top is in the cart. **Steps:** proceed to checkout. **Expected/assertions:** the delivery address contains the test street and the cart information contains "Blue Top".

### OR-03 - Place order (`placeOrder`)
**Precondition:** new test user and Blue Top in the cart. **Steps:** proceed through checkout, select Place Order, fill the test payment fields and submit. **Expected/assertion:** the order confirmation heading contains "ORDER PLACED".

### OR-04 - Empty card number (`emptyCardNumber`)
**Precondition:** new test user has reached payment. **Steps:** fill the other payment fields, leave the card number empty and submit. **Expected/assertion:** the card-number field has a non-empty browser validation message. The test does not assert its wording.

## Coverage and design
**Equivalence partitions:** OR-01 covers a guest; OR-02 and OR-03 cover a registered user. OR-03 supplies a card number; OR-04 leaves it empty. These are representative scenarios, not proof that every input in each class behaves alike.

**Boundary analysis:** OR-04 exercises the empty side of the required-field boundary. OR-03 uses one non-empty value but does not establish an accepted length boundary. No minimum/maximum length, expiry boundary, invalid format or declined-payment tests are implemented; these remain proposed coverage, not executed results.

## Reproduction and limits
From the project root, run `mvn -Dtest=OrderTests test` with Java, Maven, Chrome and access to Automation Exercise. Inspect the JUnit/Maven output and `target/surefire-reports` for that run; record its date and revision before reporting a result.

The registered-user tests create accounts on the demo site; the class quits the browser but does not delete those accounts. OR-03 submits a demo order. The review checks text snippets, not the complete address, totals or backend payment processing. Use test data only.
