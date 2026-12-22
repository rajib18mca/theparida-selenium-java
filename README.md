# THE PARIDA website automation

Selenium Java regression tests for [theparida.com](https://theparida.com/).

[December 22 case results](WEBSITE_RESULTS.md) · [Original test plan](docs/TheParida_Website_Test_Plan_and_Cases_V1.xlsx) · [November navigation run](docs/navigation-test-result.txt)

## Coverage

The TestNG suite contains 77 test invocations. Each starts a new browser session.

| Area | Cases | Checks |
| --- | ---: | --- |
| Navigation | 21 | Six page headers, logos and menus, nine active destinations, six narrow layouts including Investment |
| Website modules | 10 | Product cards, Real Estate sign-in, Smart System, SUVRO, privacy, keyboard focus and eight venture enquiries |
| EMI calculator | 6 | Zero interest, reducing balance, tenure conversion, reset and invalid values |
| Contact | 6 | Published contact details, required fields, email and investment topic |
| Careers | 12 | Four roles, experience, phone, required fields and resume restrictions |
| Billing | 18 | Product names and prices, quote dialog, phone validation, simulated acceptance and retry |
| Roadmap and Investment | 4 | Progress details, cancellation, session links and investment images |

Product checks stop at the public entry pages. The suite does not log into customer accounts, operate hardware, verify email delivery or make payments. Form tests block outgoing writes in the test tab. Billing acceptance and rejection use simulated browser responses.

## Run locally

Install JDK 17 or newer, Maven and Chrome. Selenium Manager resolves the browser driver by default.

```sh
mvn clean test -Dheadless=true
mvn test -Dtest=NavigationTest -Dheadless=true
```

Use `-Dbrowser=edge` for Edge, `-DtimeoutSeconds=15` to adjust waits or `-DbaseUrl=https://theparida.com/` to specify the site root. A preview must support the same public content feeds and redirects. Two simulated billing tests skip on localhost and 127.0.0.1.

TestNG uses [testng.xml](testng.xml). View local results under `target/surefire-reports/` and failure screenshots under `target/screenshots/`. The GitHub Actions workflow runs manually and saves those directories as an artifact.

## Maintaining these tests

The site replaces some static cards and form options after the browser load event. ContentTestBase waits for the relevant public content request before interacting. Navigation checks both the original HTML link and the clean URL after redirection. Where product names, job titles or prices change, confirm the published content before revising expectations.
