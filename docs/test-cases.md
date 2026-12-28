# Test cases: Product search

Site: https://automationexercise.com (practice website, guest user only)

## TC-SEARCH-01: Search by the full product name
**Precondition:** The Products page is open.

| # | Step | Test data | Expected result |
|---|---|---|---|
| 1 | Type the product name in the search field and press the search button | Blue Top | The "Searched Products" heading is shown |
| 2 | Check the listed products | | The list contains the product "Blue Top" |

## TC-SEARCH-02: Search by part of the name
**Precondition:** The Products page is open.

| # | Step | Test data | Expected result |
|---|---|---|---|
| 1 | Type a keyword in the search field and press the search button | Top | The "Searched Products" heading is shown |
| 2 | Check the listed products | | The list contains the products "Blue Top", "Winter Top" and "Summer White Top" |

**Note:** the search also matches the product category, so some results (for example "Colour Blocked Shirt - Sky Blue") do not contain the keyword in their name. The test therefore checks selected products and not every name.

## TC-SEARCH-03: Search for a product that does not exist
**Precondition:** The Products page is open.

| # | Step | Test data | Expected result |
|---|---|---|---|
| 1 | Type a text that matches no product and press the search button | zzzzzz | The "Searched Products" heading is shown |
| 2 | Check the product list | | No products are listed |

## TC-SEARCH-04: The search ignores letter case
**Precondition:** The Products page is open.

| # | Step | Test data | Expected result |
|---|---|---|---|
| 1 | Search for a name written in lower case or upper case | blue top, BLUE TOP | The "Searched Products" heading is shown |
| 2 | Check the listed products | | The list contains the product "Blue Top" |