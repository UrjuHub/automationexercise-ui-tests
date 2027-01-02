# Test cases

Site: https://automationexercise.com (practice website, guest user only)

## Product search

### TC-SEARCH-01: Search by the full product name
**Precondition:** The Products page is open.

| # | Step | Test data | Expected result |
|---|---|---|---|
| 1 | Type the product name in the search field and press the search button | Blue Top | The "Searched Products" heading is shown |
| 2 | Check the listed products | | The list contains the product "Blue Top" |

### TC-SEARCH-02: Search by part of the name
**Precondition:** The Products page is open.

| # | Step | Test data | Expected result |
|---|---|---|---|
| 1 | Type a keyword in the search field and press the search button | Top | The "Searched Products" heading is shown |
| 2 | Check the listed products | | The list contains the products "Blue Top", "Winter Top" and "Summer White Top" |

**Note:** the search also matches the product category, so some results (for example "Colour Blocked Shirt - Sky Blue") do not contain the keyword in their name. The test therefore checks selected products and not every name.

### TC-SEARCH-03: Search for a product that does not exist
**Precondition:** The Products page is open.

| # | Step | Test data | Expected result |
|---|---|---|---|
| 1 | Type a text that matches no product and press the search button | zzzzzz | The "Searched Products" heading is shown |
| 2 | Check the product list | | No products are listed |

### TC-SEARCH-04: The search ignores letter case
**Precondition:** The Products page is open.

| # | Step | Test data | Expected result |
|---|---|---|---|
| 1 | Search for a name written in lower case or upper case | blue top, BLUE TOP | The "Searched Products" heading is shown |
| 2 | Check the listed products | | The list contains the product "Blue Top" |

## Catalog

### TC-CATALOG-01: Categories and brands are shown
**Precondition:** The Products page is open.

| # | Step | Test data | Expected result |
|---|---|---|---|
| 1 | Look at the left sidebar | | The categories Women, Men and Kids are visible |
| 2 | Count the brands in the sidebar | | 8 brands are listed |

### TC-CATALOG-02: Filter by category
**Precondition:** The Products page is open.

| # | Step | Test data | Expected result |
|---|---|---|---|
| 1 | Expand the Women category and click the Dress subcategory | Women, Dress | The heading "Women - Dress Products" is shown |
| 2 | Check the listed products | | 3 products are listed: "Sleeveless Dress", "Stylish Dress" and "Rose Pink Embroidered Maxi Dress" |

### TC-CATALOG-03: Filter by brand
**Precondition:** The Products page is open.

| # | Step | Test data | Expected result |
|---|---|---|---|
| 1 | Click a brand in the sidebar | Polo | The heading "Brand - Polo Products" is shown |
| 2 | Check the listed products | | 6 products are listed, including "Blue Top" |

## Product details

### TC-PRODUCT-01: Product details are correct
**Precondition:** The Products page is open.

| # | Step | Test data | Expected result |
|---|---|---|---|
| 1 | Click "View Product" on a product | Blue Top | The product details page is open and the product name is "Blue Top" |
| 2 | Check the product information | | Category is "Women > Tops", price is "Rs. 500", availability is "In Stock", condition is "New", brand is "Polo" |

### TC-PRODUCT-02: Product page has purchase controls
**Precondition:** The product details page of "Blue Top" is open.

| # | Step | Test data | Expected result |
|---|---|---|---|
| 1 | Look at the product information block | | The quantity field is visible |
| 2 | Look for the purchase button | | The "Add to cart" button is visible |

**Note:** the product page is opened from the Products page, so TC-PRODUCT-01 and TC-PRODUCT-02 also confirm that the "View Product" link works.

## Cart

### TC-CART-01: The empty cart shows a message
**Precondition:** The home page is open and nothing was added to the cart.

| # | Step | Test data | Expected result |
|---|---|---|---|
| 1 | Click "Cart" in the header | | The message "Cart is empty!" is shown |

### TC-CART-02: Add a product from the product list
**Precondition:** The Products page is open.

| # | Step | Test data | Expected result |
|---|---|---|---|
| 1 | Click "Add to cart" on a product | Blue Top | A popup "Added!" is shown |
| 2 | Click "View Cart" in the popup | | The cart page is open |
| 3 | Check the cart | | "Blue Top" is in the cart with quantity 1 |

### TC-CART-03: Add a product from the details page with a quantity
**Precondition:** The product details page is open.

| # | Step | Test data | Expected result |
|---|---|---|---|
| 1 | Set the quantity and click "Add to cart" | Blue Top, quantity 3 | A popup "Added!" is shown |
| 2 | Click "View Cart" in the popup | | The cart page is open |
| 3 | Check the cart | | "Blue Top" has quantity 3 and total "Rs. 1500" |

### TC-CART-04: Add two different products
**Precondition:** The Products page is open.

| # | Step | Test data | Expected result |
|---|---|---|---|
| 1 | Add the first product and click "Continue Shopping" | Blue Top | The popup closes |
| 2 | Add the second product and click "View Cart" | Men Tshirt | The cart page is open |
| 3 | Check the cart | | The cart has 2 rows: "Blue Top" and "Men Tshirt" |

### TC-CART-05: Remove a product from the cart
**Precondition:** "Blue Top" is in the cart and the cart page is open.

| # | Step | Test data | Expected result |
|---|---|---|---|
| 1 | Click the delete button of the product | Blue Top | "Blue Top" is removed |
| 2 | Check the cart | | The message "Cart is empty!" is shown |

## Authentication

Each test that needs a user creates one with a unique fake email, so tests do not depend on each other. The account is deleted during the test.

### TC-AUTH-01: Register a new user and delete the account
**Precondition:** The home page is open.

| # | Step | Test data | Expected result |
|---|---|---|---|
| 1 | Click "Signup / Login", enter a name and an email in "New User Signup!" and click "Signup" | Unique fake name and email | The "Enter Account Information" form is shown |
| 2 | Fill in the account information, address and mobile fields and click "Create Account" | Fake data | The "Account Created!" heading is shown |
| 3 | Click "Continue" | | "Logged in as" with the user name is shown in the header |
| 4 | Click "Delete Account" | | The "Account Deleted!" heading is shown |

### TC-AUTH-02: Log in with correct credentials
**Precondition:** A registered user exists and is logged out.

| # | Step | Test data | Expected result |
|---|---|---|---|
| 1 | Enter the email and password in "Login to your account" and click "Login" | Registered user | "Logged in as" with the user name is shown |
| 2 | Click "Delete Account" (cleanup) | | The "Account Deleted!" heading is shown |

### TC-AUTH-03: Log in with incorrect credentials
**Precondition:** The "Signup / Login" page is open.

| # | Step | Test data | Expected result |
|---|---|---|---|
| 1 | Enter an email and a password that do not exist and click "Login" | Unknown fake email, any password | The message "Your email or password is incorrect!" is shown |

### TC-AUTH-04: Log out
**Precondition:** A registered user is logged in.

| # | Step | Test data | Expected result |
|---|---|---|---|
| 1 | Click "Logout" | | The "Login to your account" page is shown |
| 2 | Log in again and delete the account (cleanup) | Registered user | The "Account Deleted!" heading is shown |

### TC-AUTH-05: Register with an existing email
**Precondition:** A registered user exists and is logged out.

| # | Step | Test data | Expected result |
|---|---|---|---|
| 1 | Enter any name and the already registered email in "New User Signup!" and click "Signup" | Existing email | The message "Email Address already exist!" is shown |
| 2 | Log in and delete the account (cleanup) | Registered user | The "Account Deleted!" heading is shown |

### TC-AUTH-06: Log in with a registered email and a wrong password
**Precondition:** A registered user exists and is logged out.

| # | Step | Test data | Expected result |
|---|---|---|---|
| 1 | Enter the registered email and a wrong password and click "Login" | Registered email, wrong password | The message "Your email or password is incorrect!" is shown |
| 2 | Log in with the correct password | Registered user | "Logged in as" with the user name is shown |
| 3 | Click "Delete Account" (cleanup) | | The "Account Deleted!" heading is shown |

### TC-AUTH-07: Log in to a deleted account
**Precondition:** A user was registered and the account was deleted.

| # | Step | Test data | Expected result |
|---|---|---|---|
| 1 | Open "Signup / Login", enter the email and password of the deleted account and click "Login" | Deleted user | The message "Your email or password is incorrect!" is shown |

### TC-AUTH-08: Log in with an empty or malformed email
**Precondition:** The "Signup / Login" page is open.

| # | Step | Test data | Expected result |
|---|---|---|---|
| 1 | Enter the email and any password and click "Login" | Empty email, qa.user, qa.user@ | The form is not sent and the email field is focused as invalid |

### TC-AUTH-09: Log in with an empty password
**Precondition:** The "Signup / Login" page is open.

| # | Step | Test data | Expected result |
|---|---|---|---|
| 1 | Enter an email, leave the password empty and click "Login" | Any fake email | The form is not sent and the password field is focused as invalid |

**Note:** in TC-AUTH-08 and TC-AUTH-09 the browser validates the fields. The tests check which field is rejected and not the message text, because the text is different in each browser.

## Order

Tests use the product "Blue Top" and fake data only. Registered users are deleted at the end of each test.

### TC-ORDER-01: Guest sees the login prompt at checkout
**Precondition:** The cart contains "Blue Top" and the user is not logged in.

| # | Step | Test data | Expected result |
|---|---|---|---|
| 1 | Open the cart and click "Proceed To Checkout" | | A prompt with "Register / Login" is shown |
| 2 | Click "Register / Login" in the prompt | | The "Login to your account" page is shown |

### TC-ORDER-02: Place an order after registration
**Precondition:** The home page is open.

| # | Step | Test data | Expected result |
|---|---|---|---|
| 1 | Register a new user | Fake user | "Logged in as" with the user name is shown |
| 2 | Add "Blue Top" to the cart, open the cart and click "Proceed To Checkout" | | "Address Details" and "Review Your Order" are shown |
| 3 | Check the delivery address and the order review | Fake user | The address matches the user; the order contains "Blue Top" with "Rs. 500" |
| 4 | Enter a comment and click "Place Order" | Comment text | The payment form is shown |
| 5 | Fill in the card details and click "Pay and Confirm Order" | Fake test card | The "Order Placed!" heading and the confirmation message are shown |
| 6 | Click "Delete Account" (cleanup) | | The "Account Deleted!" heading is shown |

### TC-ORDER-03: Register while checking out
**Precondition:** The cart contains "Blue Top" and the user is not logged in.

| # | Step | Test data | Expected result |
|---|---|---|---|
| 1 | Open the cart, click "Proceed To Checkout", then "Register / Login" | | The login page is shown |
| 2 | Register a new user | Fake user | "Logged in as" with the user name is shown |
| 3 | Open the cart, click "Proceed To Checkout", place the order and pay | Fake user, fake test card | The "Order Placed!" heading and the confirmation message are shown |
| 4 | Click "Delete Account" (cleanup) | | The "Account Deleted!" heading is shown |

### TC-ORDER-04: Download the invoice after an order
**Precondition:** A registered user has placed an order.

| # | Step | Test data | Expected result |
|---|---|---|---|
| 1 | Click "Download Invoice" | | A non-empty file is downloaded |
| 2 | Click "Delete Account" (cleanup) | | The "Account Deleted!" heading is shown |

## Contact form

Tests use fake data and the file `src/test/resources/files/contact-attachment.txt`.

### TC-CONTACT-01: Submit the contact form with a file
**Precondition:** The "Contact us" page is open.

| # | Step | Test data | Expected result |
|---|---|---|---|
| 1 | Fill in the name, email, subject and message | Fake data | The fields are filled in |
| 2 | Choose a file | contact-attachment.txt | The file name is shown in the file field |
| 3 | Click "Submit" and press OK in the dialog | | The dialog text is "Press OK to proceed!" and the message "Success! Your details have been submitted successfully." is shown |
| 4 | Click "Home" | | The home page with "Features Items" is shown |

### TC-CONTACT-02: Cancel the confirmation dialog
**Precondition:** The "Contact us" page is open.

| # | Step | Test data | Expected result |
|---|---|---|---|
| 1 | Fill in the form and choose a file | Fake data, contact-attachment.txt | The form is filled in |
| 2 | Click "Submit" and press Cancel in the dialog | | No success message is shown; the entered data and the file are kept |

### TC-CONTACT-03: Submit the form with an empty or malformed email
**Precondition:** The "Contact us" page is open.

| # | Step | Test data | Expected result |
|---|---|---|---|
| 1 | Fill in the form and click "Submit" | Empty email, qa.contact | The email field is focused as invalid, no success message is shown and the entered data is kept |

**Note:** the practice site does not send this form to the server. A script on the page shows the dialog and the success message. The tests therefore check that the file is attached and not that the server received it.

## UI and API hybrid

These tests use the site and its public API (https://automationexercise.com/api_list) together. Accounts are deleted through the API after each test, also when the test fails.

### TC-HYBRID-01: Log in with an account created through the API
**Precondition:** An account was created with the API.

| # | Step | Test data | Expected result |
|---|---|---|---|
| 1 | Open "Signup / Login" on the site and log in | Fake user | "Logged in as" with the user name is shown |
| 2 | Delete the account with the API (cleanup) | | The account is deleted |

### TC-HYBRID-02: The API returns an account registered on the site
**Precondition:** The home page is open.

| # | Step | Test data | Expected result |
|---|---|---|---|
| 1 | Register a new user on the site | Fake user | "Logged in as" with the user name is shown |
| 2 | Get the user details by email with the API | Registered email | The response code is 200 and the name, email, company and address match the user |
| 3 | Click "Delete Account" on the site | | The "Account Deleted!" heading is shown |
| 4 | Get the user details by email with the API | Registered email | The response code is 404 |

### TC-HYBRID-03: The Products page matches the API
**Precondition:** The product list was read with the API.

| # | Step | Test data | Expected result |
|---|---|---|---|
| 1 | Open the Products page | | The page shows the same names and prices as the API, in the same order |

### TC-HYBRID-04: The search results match the API
**Precondition:** The products were searched with the API.

| # | Step | Test data | Expected result |
|---|---|---|---|
| 1 | Search for the same text on the Products page | dress | The page shows the same names and prices as the API, in the same order |

**Note:** the API always answers with HTTP status 200. The real result is the `responseCode` field in the response body, so the tests check that field.
