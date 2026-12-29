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