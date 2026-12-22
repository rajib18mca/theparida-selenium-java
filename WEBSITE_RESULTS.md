# Website regression · 22 December 2026, 16:22 IST

**77 passed · 0 failed · 0 skipped** in one Maven run. No test case was rerun.

All 77 initial page requests reported HTTP 200 and nonempty documents. Surefire recorded 378.1 seconds for the suite.

| Initial page loads | Count |
| --- | ---: |
| First requests | 77 |
| Empty documents observed | 0 |
| Additional GET requests by the empty-page guard | 0 |

## Investigation of the previous seven timeouts

The [previous results](https://github.com/rajib18mca/theparida-selenium-java/blob/36b4e9e/WEBSITE_RESULTS.md) recorded seven failures followed by seven successful reruns. All seven original screenshots were solid white. Five were captured within a second, and the remaining two formed another cluster. The earlier logs did not record HTTP status or document contents, so they cannot distinguish a site incident from a browser or network problem.

| Previous timeout | What Selenium was waiting for | Follow-up |
| --- | --- | --- |
| Careers, oversized resume | Careers content request | Passed |
| Billing, empty phone | Billing content request | Passed |
| Investment, mobile | Menu button before the first click | Passed |
| Our Approach | Home page navigation link | Passed |
| Smart System | Product card on the home page | Passed |
| Venture enquiries | Property enquiry link on the home page | Passed |
| EMI, fractional month | Loan amount input | Passed |

The test harness now checks page status and content before looking for controls. Only a qualifying empty initial document can trigger one additional GET. The run used two concurrent classes to reduce peak browser traffic. The [README](README.md) explains how to reproduce it.

## Investment mobile menu

The suite now verifies both the expanded state and the visibility of the Home link through an open and close cycle at 390 px. Six separate browser checks also returned HTTP 200 with a working menu at 360 px (one), 390 px (four) and 412 px (one). Those checks are outside the 77-case count. No production website code was changed.

## Scope

The target was [theparida.com](https://theparida.com/). Selenium 4.27.0, TestNG 7.10.2, Java 21 and Chrome 159 ran on Linux with a 15-second explicit wait. Mobile checks used resized headless Chrome. The runner used a proxy and ignored certificate errors. TLS validation, physical phones, authenticated product workflows and inbox delivery are outside this run. Billing responses are simulated.

## Case results

The rows compare the previous first attempt with the new run. Both sets of results come from Surefire XML. Phone and email examples use scenario labels.

### BillingEnquiryTest

| Case | Scenario | Previous first attempt | New run |
| --- | --- | --- | --- |
| `correctProductAndPriceInEnquiry` | 0, Bakery Shop Billing Software | PASS | PASS |
| `correctProductAndPriceInEnquiry` | 1, Spa & Salon Management Software | PASS | PASS |
| `correctProductAndPriceInEnquiry` | 2, CRM Software Solutions | PASS | PASS |
| `correctProductAndPriceInEnquiry` | 3, Pharmacy Billing Software | PASS | PASS |
| `correctProductAndPriceInEnquiry` | 4, Retail & Supermarket Billing | PASS | PASS |
| `correctProductAndPriceInEnquiry` | 5, Restaurant & Cafe Billing | PASS | PASS |
| `escapeClosesDialogAndReturnsFocus` | — | PASS | PASS |
| `phoneSanitizationAndValidation` | Empty | FAILURE | PASS |
| `phoneSanitizationAndValidation` | Short | PASS | PASS |
| `phoneSanitizationAndValidation` | Invalid prefix | PASS | PASS |
| `phoneSanitizationAndValidation` | Letters only | PASS | PASS |
| `phoneSanitizationAndValidation` | Mixed characters | PASS | PASS |
| `phoneSanitizationAndValidation` | Over length | PASS | PASS |
| `phoneSanitizationAndValidation` | Valid leading 9 | PASS | PASS |
| `phoneSanitizationAndValidation` | Valid leading 6 | PASS | PASS |
| `reopeningClearsOldPhone` | — | PASS | PASS |
| `simulatedServerFailureKeepsPhoneForRetry` | — | PASS | PASS |
| `simulatedSuccessShowsThanksAndAutoCloses` | — | PASS | PASS |

### CareersTest

| Case | Scenario | Previous first attempt | New run |
| --- | --- | --- | --- |
| `applicationRequiresPositionNamePhoneEmailAndResume` | — | PASS | PASS |
| `careerPhoneRemovesLettersAndLimitsLength` | — | PASS | PASS |
| `experienceAllowsOnlyNonNegativeWholeYears` | 0, true | PASS | PASS |
| `experienceAllowsOnlyNonNegativeWholeYears` | 5, true | PASS | PASS |
| `experienceAllowsOnlyNonNegativeWholeYears` | -1, false | PASS | PASS |
| `experienceAllowsOnlyNonNegativeWholeYears` | 1.5, false | PASS | PASS |
| `invalidResumeIsRejectedAndCanBeReplaced` | — | PASS | PASS |
| `oversizedResumeIsRejected` | — | FAILURE | PASS |
| `roleButtonSelectsPosition` | senior, Senior Lathe Operator | PASS | PASS |
| `roleButtonSelectsPosition` | junior, Junior Lathe Operator | PASS | PASS |
| `roleButtonSelectsPosition` | sales-executive, Sales Executive | PASS | PASS |
| `roleButtonSelectsPosition` | assistant-manager, Assistant Manager | PASS | PASS |

### ContactTest

| Case | Scenario | Previous first attempt | New run |
| --- | --- | --- | --- |
| `completeEnquiryIsValidWithoutSubmitting` | — | PASS | PASS |
| `contactInformationAndRequiredFields` | — | PASS | PASS |
| `emailValidation` | Missing at sign | PASS | PASS |
| `emailValidation` | Missing domain | PASS | PASS |
| `emailValidation` | Valid address | PASS | PASS |
| `investmentDeepLinkSelectsCorrectTopic` | — | PASS | PASS |

### EmiCalculatorTest

| Case | Scenario | Previous first attempt | New run |
| --- | --- | --- | --- |
| `interestFreeLoanAndReset` | — | PASS | PASS |
| `invalidInputsHaveNoEstimate` | 0, 10, 1, loan-amount | PASS | PASS |
| `invalidInputsHaveNoEstimate` | 10000, 101, 1, annual-rate | PASS | PASS |
| `invalidInputsHaveNoEstimate` | 10000, 10, 61, loan-tenure | PASS | PASS |
| `invalidInputsHaveNoEstimate` | 10000, 10, 0.1, loan-tenure | FAILURE | PASS |
| `reducingBalanceAndUnitConversion` | — | PASS | PASS |

### NavigationTest

| Case | Scenario | Previous first attempt | New run |
| --- | --- | --- | --- |
| `narrowScreenMenuOpensAndCloses` | index.html, THE PARIDA, Ideas into enterprise. | PASS | PASS |
| `narrowScreenMenuOpensAndCloses` | billing.html, Billing Software, Billing & Business Software | PASS | PASS |
| `narrowScreenMenuOpensAndCloses` | careers.html, Careers, Careers at The Parida | PASS | PASS |
| `narrowScreenMenuOpensAndCloses` | growth-roadmap.html, Growth Roadmap, Our Growth Roadmap | PASS | PASS |
| `narrowScreenMenuOpensAndCloses` | invest.html, Investment, Investment | FAILURE | PASS |
| `narrowScreenMenuOpensAndCloses` | emi-calculator.html, EMI Calculator, EMI Calculator | PASS | PASS |
| `navigationOpensExpectedDestinationAndMarksItActive` | Home, index.html#home | PASS | PASS |
| `navigationOpensExpectedDestinationAndMarksItActive` | Our Ventures, index.html#ventures | PASS | PASS |
| `navigationOpensExpectedDestinationAndMarksItActive` | About, index.html#about | PASS | PASS |
| `navigationOpensExpectedDestinationAndMarksItActive` | Our Approach, index.html#approach | FAILURE | PASS |
| `navigationOpensExpectedDestinationAndMarksItActive` | Growth Roadmap, growth-roadmap.html | PASS | PASS |
| `navigationOpensExpectedDestinationAndMarksItActive` | Billing Software, billing.html | PASS | PASS |
| `navigationOpensExpectedDestinationAndMarksItActive` | Investment, invest.html | PASS | PASS |
| `navigationOpensExpectedDestinationAndMarksItActive` | Careers, careers.html | PASS | PASS |
| `navigationOpensExpectedDestinationAndMarksItActive` | Contact, index.html#contact | PASS | PASS |
| `pagesHaveTitleHeadingLogoAndCurrentNavigation` | index.html, THE PARIDA, Ideas into enterprise. | PASS | PASS |
| `pagesHaveTitleHeadingLogoAndCurrentNavigation` | billing.html, Billing Software, Billing & Business Software | PASS | PASS |
| `pagesHaveTitleHeadingLogoAndCurrentNavigation` | careers.html, Careers, Careers at The Parida | PASS | PASS |
| `pagesHaveTitleHeadingLogoAndCurrentNavigation` | growth-roadmap.html, Growth Roadmap, Our Growth Roadmap | PASS | PASS |
| `pagesHaveTitleHeadingLogoAndCurrentNavigation` | invest.html, Investment, Investment | PASS | PASS |
| `pagesHaveTitleHeadingLogoAndCurrentNavigation` | emi-calculator.html, EMI Calculator, EMI Calculator | PASS | PASS |

### RoadmapInvestmentTest

| Case | Scenario | Previous first attempt | New run |
| --- | --- | --- | --- |
| `investmentContentImagesAndSessionLink` | — | PASS | PASS |
| `progressDetailsAndOpportunityLink` | foundation, Local business operations, partnership | PASS | PASS |
| `progressDetailsAndOpportunityLink` | lathe, Lathe Workshop & Automobile Refurbishment and Resale, partnership | PASS | PASS |
| `progressPopupCanBeCancelled` | — | PASS | PASS |

### WebsiteModulesTest

| Case | Scenario | Previous first attempt | New run |
| --- | --- | --- | --- |
| `mobileProductsEscapeRestoresFocus` | — | PASS | PASS |
| `publicEntryOpensWorkingPage` | #software, /real-estate-software/, Real Estate Software, a(href='/realestate/') | PASS | PASS |
| `publicEntryOpensWorkingPage` | #software, /logistics-software/, SUVRO Logistics, #demoEntry(href='/suvro/') | PASS | PASS |
| `publicEntryOpensWorkingPage` | #software, /billing.html, Billing Software, button.price | PASS | PASS |
| `publicEntryOpensWorkingPage` | #software, /smart-system/, Smart Automation, #room-heading | FAILURE | PASS |
| `publicEntryOpensWorkingPage` | .products-nav, /realestate/, Real Estate, #entry-email | PASS | PASS |
| `publicEntryOpensWorkingPage` | .products-nav, /smart-system/, Smart Automation, #room-heading | PASS | PASS |
| `publicEntryOpensWorkingPage` | .products-nav, /logistics-software/, SUVRO Logistics, a(href='/suvro/tracking/') | PASS | PASS |
| `publicEntryOpensWorkingPage` | footer, /privacy.html, Privacy, h1 | PASS | PASS |
| `ventureEnquiriesPreselectMatchingTopic` | — | FAILURE | PASS |
