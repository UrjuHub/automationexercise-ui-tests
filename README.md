# Automation Exercise UI Tests

[![UI tests](https://github.com/UrjuHub/automationexercise-ui-tests/actions/workflows/ui-tests.yml/badge.svg?branch=main)](https://github.com/UrjuHub/automationexercise-ui-tests/actions/workflows/ui-tests.yml)

UI test automation project for the practice website [automationexercise.com](https://automationexercise.com).
Built with Java, Playwright, TestNG and Allure, using the Page Object Model with a separate steps layer.

This is a personal learning project. All tests run against a public practice site and use only fake data.

## Tech stack

| Tool | Purpose |
|------|---------|
| Java 17+ | Language |
| Maven | Build and dependency management |
| Playwright for Java | Browser automation and API requests |
| Gson | Reads JSON from the API |
| TestNG | Test runner |
| AssertJ | Assertions for plain values |
| Allure | Test reports |
| GitHub Actions | Runs the tests automatically |

## What is covered

| Area | Tests | Test cases |
|------|-------|------------|
| Home page smoke | Page opens, navigation links are visible, Products link works | - |
| Product search | Full name, part of name, no results, letter case | TC-SEARCH-01 to 04 |
| Catalog | Categories and brands are shown, filter by category, filter by brand | TC-CATALOG-01 to 03 |
| Product details | Product information, purchase controls | TC-PRODUCT-01 to 02 |
| Cart | Empty cart, add from list, add from details with quantity, two products, remove | TC-CART-01 to 05 |
| Authentication | Register and delete account, login, incorrect login, logout, existing email, negative login (wrong password, deleted account, invalid or empty fields) | TC-AUTH-01 to 09 |
| Order | Login prompt at checkout, place order after registration, register while checking out, invoice download | TC-ORDER-01 to 04 |
| Contact form | Submit with a file, cancel the confirmation, invalid or empty email | TC-CONTACT-01 to 03 |
| UI and API hybrid | Log in with an API account, check a registered user through the API, compare products and search results | TC-HYBRID-01 to 04 |

All test cases are described in [docs/test-cases.md](docs/test-cases.md).

## Project structure

```
.github
└── workflows
    └── ui-tests.yml    GitHub Actions pipeline
src
├── main
│   ├── java/ge/urju/automationexercise
│   │   ├── api         ApiClient: requests to the public API of the site
│   │   ├── config      Reads settings from config.properties and -D options
│   │   ├── factory     Creates the browser (chromium, firefox, webkit)
│   │   ├── model       Test data classes: TestUser, PaymentCard, ContactMessage, Product
│   │   ├── pages       Page objects: locators only
│   │   ├── steps       Reusable user actions and checks, with @Step for Allure
│   │   └── support     Helpers, for example request blocking
│   └── resources
│       ├── config.properties   Test settings
│       └── allure.properties   Allure results location
└── test
    ├── java/ge/urju/automationexercise
    │   ├── base        BaseTest: browser and page lifecycle
    │   └── tests       Test classes
    └── resources
        └── files       Files used for uploads
docs
└── test-cases.md       Test case descriptions
```

The layers have one job each:

- **Tests** describe a scenario and call steps.
- **Steps** perform actions and checks using pages or the API client.
- **Pages** hold locators and nothing else.
- **API client** sends requests and returns the JSON body.

## Requirements

- JDK 17 or newer
- Maven 3.9 or newer (IntelliJ IDEA also bundles Maven)

Playwright downloads its browsers automatically the first time the tests run.

## Running the tests

Run all tests:

```
mvn clean test
```

Run one test class or one method:

```
mvn clean test "-Dtest=ProductSearchTest"
mvn clean test "-Dtest=ProductSearchTest#searchByFullName"
```

Run without a visible browser window:

```
mvn clean test "-Dheadless=true"
```

Run with a visible browser window:

```
mvn clean test "-Dheadless=false"
```

Run in another browser:

```
mvn clean test "-Dbrowser=firefox"
```

On Windows PowerShell, keep the quotes around `-D` options.

## Configuration

Defaults are in `src/main/resources/config.properties`:

| Key | Default | Meaning |
|-----|---------|---------|
| `base.url` | `https://automationexercise.com` | Site under test |
| `browser` | `chromium` | `chromium`, `firefox` or `webkit` |
| `headless` | `true` | Run without a browser window |
| `timeout.ms` | `45000` | Default wait time in milliseconds |

Any key can be overridden from the command line, for example `-Dtimeout.ms=30000`.

## Reports

Tests write Allure results to `target/allure-results` (configured in `src/main/resources/allure.properties`).
Run the tests first, then open the report:

```
mvn clean test
mvn allure:serve
```

`allure:serve` generates the report and opens it in the browser. The first run downloads the Allure command line tool.
Tests are grouped by Epic, Feature and Story, and every step is listed in the report.
On a failure, a full-page screenshot is attached to the test.

## Continuous integration

The GitHub Actions workflow `.github/workflows/ui-tests.yml` runs all tests in headless Chromium:

- on every pull request
- on every push to `main`
- manually, with the "Run workflow" button in the Actions tab

Each run saves its Allure results as the `allure-results` artifact for 14 days.
To view them, download the artifact, unpack it into `target/allure-results` and run `mvn allure:serve`.

## Notes

- **Ads and heavy resources are blocked.** The site shows third-party ads (for example a Google vignette) that cover the page and break clicks.
  The browser context therefore blocks all requests outside the site's own domain, and also images and fonts that have a common file extension.
  Requests to the site itself are not intercepted, which keeps the browser fast.
  Failure screenshots may not show some images because of this.
- **The practice site can be slow.** It sometimes answers a page request after many seconds, and a few runs showed failures at the default 15 seconds that disappeared with a longer wait.
  The default timeout is therefore 45 seconds. A passing test is not slower because of this; only a real failure takes longer to report.
- **The practice site can be overloaded.** If a page opened by its address or a plain link returns a server error (HTTP 5xx), it is opened again, up to 3 attempts in total. Actions such as signup and payment, and other failures, are not retried.
- **Test data.** Only fake data is used. No real personal data and no real payment cards. The payment card is a public test number. Each test that needs a user creates one with a unique `@example.com` email and deletes the account during the test.
- **Isolation.** Every test starts in a fresh browser context, so tests do not depend on each other. The cart is stored in the browser session, so every test starts with an empty cart.
