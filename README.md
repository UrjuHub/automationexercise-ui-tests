# Automation Exercise UI Tests

UI test automation project for the practice website [automationexercise.com](https://automationexercise.com).
Built with Java, Playwright, TestNG and Allure, using the Page Object Model with a separate steps layer.

This is a personal learning project. All tests run against a public practice site and use only fake data.

## Tech stack

| Tool | Purpose |
|------|---------|
| Java 17+ | Language |
| Maven | Build and dependency management |
| Playwright for Java | Browser automation |
| TestNG | Test runner |
| AssertJ | Assertions for plain values |
| Allure | Test reports |

## What is covered

| Area | Tests | Test cases |
|------|-------|------------|
| Home page smoke | Page opens, navigation links are visible, Products link works | - |
| Product search | Full name, part of name, no results, letter case | TC-SEARCH-01 to 04 |
| Catalog | Categories and brands are shown, filter by category, filter by brand | TC-CATALOG-01 to 03 |
| Product details | Product information, purchase controls | TC-PRODUCT-01 to 02 |
| Cart | Empty cart, add from list, add from details with quantity, two products, remove | TC-CART-01 to 05 |

All test cases are described in [docs/test-cases.md](docs/test-cases.md).

## Project structure

```
src
├── main
│   ├── java/ge/urju/automationexercise
│   │   ├── config      Reads settings from config.properties and -D options
│   │   ├── factory     Creates the browser (chromium, firefox, webkit)
│   │   ├── pages       Page objects: locators only
│   │   ├── steps       Reusable user actions and checks, with @Step for Allure
│   │   └── support     Helpers, for example request blocking
│   └── resources
│       ├── config.properties   Test settings
│       └── allure.properties   Allure results location
└── test
    └── java/ge/urju/automationexercise
        ├── base        BaseTest: browser and page lifecycle
        └── tests       Test classes
docs
└── test-cases.md       Test case descriptions
```

The layers have one job each:

- **Tests** describe a scenario and call steps.
- **Steps** perform actions and checks using pages.
- **Pages** hold locators and nothing else.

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
| `timeout.ms` | `15000` | Default wait time in milliseconds |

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

## Notes

- **Ads and heavy resources are blocked.** The site shows third-party ads (for example a Google vignette) that cover the page and break clicks, and slow page loads made tests flaky.
  The browser context therefore blocks all requests outside the site's own domain, and also images, fonts and media.
  Failure screenshots do not show images because of this.
- **Test data.** Only fake data is used. No real personal data and no real payment cards.
- **Isolation.** Every test starts in a fresh browser context, so tests do not depend on each other. The cart is stored in the browser session, so every test starts with an empty cart.

## Planned

- Registration, login, logout and account deletion with unique fake emails
- Negative login scenarios
- Full order flow with fake data
- Contact form with file upload
- UI and API hybrid checks
- GitHub Actions pipeline