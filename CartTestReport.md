# Automation Exercise - Cart Test Report

Run: 19 Dec 2026 (UTC) | Chrome, Selenium WebDriver, JUnit 5
Result: 3 tests run, 0 failures, 0 errors
Test class: src/test/java/com/bua/automation/CartTests.java
Each test uses a fresh browser and closes it after the test.

## CT-01 - Add one product
Preconditions: Fresh guest browser; Blue Top product page is available.
Data: Blue Top (product 1), default quantity 1.
Steps: Add to cart; select View Cart.
Expected: Blue Top appears in the cart with quantity 1.
Actual: Blue Top appeared with quantity 1. Status: PASS.

## CT-02 - Remove a product
Preconditions: Fresh guest browser; Blue Top product page is available.
Data: Blue Top (product 1), default quantity 1.
Steps: Add the product, view the cart, and remove it.
Expected: The product row disappears and the empty-cart message appears.
Actual: The row disappeared and "Cart is empty!" appeared. Status: PASS.

## CT-03 - Guest checkout
Preconditions: Fresh browser, not logged in; Blue Top product page is available.
Data: Blue Top (product 1), default quantity 1.
Steps: Add the product, view the cart, and select Proceed To Checkout.
Expected: A register/login prompt appears for the guest.
Actual: The register/login prompt appeared. Status: PASS.

Note: Quantity 1 is the site's default. No unverified quantity limits are assumed. 
