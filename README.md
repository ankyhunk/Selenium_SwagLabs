# Selenium SwagLabs

A Java test automation framework for the [Sauce Demo (Swag Labs)](https://www.saucedemo.com) practice shop, built with **Selenium WebDriver** and **TestNG**, using the **Page Object Model**.

## What it tests

| Test | What it checks |
|---|---|
| `submitOrder` | Logs in, adds products, checks the cart and the order overview, then places the order |
| `cartIsEmptyAfterOrder` | The cart is empty after an order is placed |
| `LoginErrorValidation` | A locked-out user gets the right error message |
| `ProductErrorValidation` | The cart shows the products that were added, and not one that wasn't |

All of them except `LoginErrorValidation` run once for each entry in `PurchaseOrder.json`, so a full run has 7 tests.

## Tech stack

| Tool | Version | Used for |
|---|---|---|
| Java | 23+ | Language |
| Maven | 3.9+ | Build and dependencies |
| Selenium WebDriver | 4.27.0 | Browser automation |
| WebDriverManager | 5.9.2 | Downloads the matching browser driver |
| TestNG | 7.12.0 | Test runner, data providers, retries |
| Extent Reports | 5.0.9 | HTML test report with screenshots |
| Jackson | 2.23.1 | Reading JSON test data |
| dotenv-java | 3.0.0 | Reading the test login from `.env` |

## Project structure

```
Selenium_SwagLabs/
├── pom.xml
├── testng.xml                        # Test suite
├── .env                              # Your test login (you create it, Git ignores it)
├── .github/workflows/
│   └── selenium-tests.yml            # Runs the tests on GitHub
└── src/
    ├── main/java/ankuragupta/swaglabs/
    │   ├── abstractcomponents/
    │   │   └── AbstractComponent.java        # Base class for all pages
    │   └── pageobjects/                      # One class per page
    │       ├── LandingPage.java
    │       ├── ProductCatalogue.java
    │       ├── CartPage.java
    │       ├── CheckoutPage.java
    │       ├── CheckoutOverviewPage.java
    │       └── ConfirmationPage.java
    └── test/
        ├── java/ankuragupta/swaglabs/
        │   ├── tests/
        │   │   ├── SubmitOrderTest.java      # Places orders and checks the cart is empty
        │   │   ├── ErrorValidationsTest.java # Login error and cart checks
        │   │   └── StandAloneTest.java       # The same flow without the framework (not in the suite)
        │   ├── testcomponents/
        │   │   ├── BaseTest.java             # Reads settings, opens and quits the browser
        │   │   ├── Listeners.java            # Fills the Extent report, screenshot on failure
        │   │   ├── ExtentReporterNG.java     # Extent report setup
        │   │   └── Retry.java                # Retries the login error test once if it fails
        │   └── data/
        │       └── DataReader.java           # Reads PurchaseOrder.json for the tests
        └── resources/
            ├── PurchaseOrder.json            # Products to order
            ├── config.qa.properties          # Browser and URL for qa (default)
            └── config.uat.properties         # Browser and URL for uat
```

## Prerequisites

- JDK 23 or newer. On older versions the build stops with a `lombok` error, because Extent Reports brings in an old version of Lombok.
- Maven 3.9 or newer
- Google Chrome

## Setup

1. Clone the repository:

   ```bash
   git clone https://github.com/ankyhunk/Selenium_SwagLabs.git
   cd Selenium_SwagLabs
   ```

2. Create a file named `.env` in the project folder. The demo usernames and password are shown on the [login page](https://www.saucedemo.com).

   ```properties
   SAUCE_USERNAME=standard_user
   SAUCE_PASSWORD=<password from the login page>
   ```

   `.env` is listed in `.gitignore`. You can also set these two as environment variables instead.

## Running the tests

Run these from the project folder.

| To run | Command |
|---|---|
| All tests | `mvn clean test` |
| All tests without opening a browser window | `mvn clean test "-Dbrowser=chromeheadless"` |
| One test class (no Extent report) | `mvn clean test "-Dtest=ErrorValidationsTest"` |

You can add these options to any command:

| Option | Effect |
|---|---|
| `"-Denv=uat"` | Uses `config.uat.properties` instead of `config.qa.properties` |
| `"-Durl=https://..."` | Opens this address instead of the one in the config file |
| `"-Dbrowser=..."` | `chrome` (default), `chromeheadless` or `firefox` |

Edge (`"-Dbrowser=edge"`) does not work at the moment, because WebDriverManager 5.9.2 downloads its driver from an address that no longer exists.

### In Eclipse

1. **File → Import → Maven → Existing Maven Projects**, then choose the project folder.
2. Right-click `testng.xml`, then **Run As → TestNG Suite** (needs the TestNG plugin from the Eclipse Marketplace).

### Parallel execution

`testng.xml` uses `parallel="classes"` with `thread-count="2"`, so the two test classes run at the same time, each in its own browser. To run one class at a time, set `thread-count="1"`.

## Test data

`src/test/resources/PurchaseOrder.json` is a list of orders. Separate the products in one order with commas, without spaces around them:

```json
[
  "Sauce Labs Fleece Jacket",
  "Sauce Labs Backpack,Sauce Labs Bolt T-Shirt,Sauce Labs Onesie"
]
```

Product names must match the names in the shop.

## Reports

| Report | Location |
|---|---|
| Extent report (with failure screenshots) | `reports/index.html` |
| TestNG report | `target/surefire-reports/index.html` |

Both folders are git-ignored.

## GitHub Actions

`.github/workflows/selenium-tests.yml` runs the tests on every push and pull request to `main`, and uploads the `reports` folder. It needs two repository secrets: `SAUCE_USERNAME` and `SAUCE_PASSWORD` (**Settings → Secrets and variables → Actions**).
