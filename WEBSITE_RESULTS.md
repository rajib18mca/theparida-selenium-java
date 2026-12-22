# Website regression · 22 December 2026

**77 cases passed after reruns.** 70 passed on the first attempt with the updated suite. The remaining 7 passed on a second attempt. No cases were skipped.

Targeted [theparida.com](https://theparida.com/) with Selenium 4.27.0, TestNG 7.10.2, Java 21 and headless Chrome 159 on Linux. Desktop windows were 1440 × 1000 and narrow windows were 390 × 844. The narrow layout checks used desktop Chrome resized to phone width.

## Run notes

- Maven Surefire executed the seven classes in two groups of 40 and 37 cases with parallel classes and a 15-second explicit wait. TestNG selected the failed invocations for reruns using the same Java sources. The tables retain first outcomes and reruns. Earlier development runs used different test code and are excluded.
- Seven sessions timed out with blank screenshots. The cause is undetermined. Investment at 390 px timed out waiting for the menu button, as in November, then passed on rerun. Monitor this intermittent failure.
- The live Lathe Workshop opportunity link selects Partnership. The November test expected a dedicated Lathe topic. This suite records the current route. Confirm whether the business still wants a separate enquiry category.
- The eight venture links are checked in one test. Public product entry checks end before authentication. Billing responses are simulated. No inbox delivery or device control was tested.
- The runner used a network proxy and ignored certificate errors. The results do not verify TLS certificates. Chrome emitted a DevTools version warning. The tests use WebDriver commands.

## Case results

Case names and outcomes come from Surefire XML. Phone and email examples are replaced by scenario labels. A dash means no rerun was needed.

### BillingEnquiryTest

| Case | Scenario | First run | Rerun |
| --- | --- | --- | --- |
| `correctProductAndPriceInEnquiry` | 0, Bakery Shop Billing Software | PASS | — |
| `correctProductAndPriceInEnquiry` | 1, Spa & Salon Management Software | PASS | — |
| `correctProductAndPriceInEnquiry` | 2, CRM Software Solutions | PASS | — |
| `correctProductAndPriceInEnquiry` | 3, Pharmacy Billing Software | PASS | — |
| `correctProductAndPriceInEnquiry` | 4, Retail & Supermarket Billing | PASS | — |
| `correctProductAndPriceInEnquiry` | 5, Restaurant & Cafe Billing | PASS | — |
| `escapeClosesDialogAndReturnsFocus` | — | PASS | — |
| `phoneSanitizationAndValidation` | Empty | FAILURE | PASS |
| `phoneSanitizationAndValidation` | Short | PASS | — |
| `phoneSanitizationAndValidation` | Invalid prefix | PASS | — |
| `phoneSanitizationAndValidation` | Letters only | PASS | — |
| `phoneSanitizationAndValidation` | Mixed characters | PASS | — |
| `phoneSanitizationAndValidation` | Over length | PASS | — |
| `phoneSanitizationAndValidation` | Valid leading 9 | PASS | — |
| `phoneSanitizationAndValidation` | Valid leading 6 | PASS | — |
| `reopeningClearsOldPhone` | — | PASS | — |
| `simulatedServerFailureKeepsPhoneForRetry` | — | PASS | — |
| `simulatedSuccessShowsThanksAndAutoCloses` | — | PASS | — |

### CareersTest

| Case | Scenario | First run | Rerun |
| --- | --- | --- | --- |
| `applicationRequiresPositionNamePhoneEmailAndResume` | — | PASS | — |
| `careerPhoneRemovesLettersAndLimitsLength` | — | PASS | — |
| `experienceAllowsOnlyNonNegativeWholeYears` | 0, true | PASS | — |
| `experienceAllowsOnlyNonNegativeWholeYears` | 5, true | PASS | — |
| `experienceAllowsOnlyNonNegativeWholeYears` | -1, false | PASS | — |
| `experienceAllowsOnlyNonNegativeWholeYears` | 1.5, false | PASS | — |
| `invalidResumeIsRejectedAndCanBeReplaced` | — | PASS | — |
| `oversizedResumeIsRejected` | — | FAILURE | PASS |
| `roleButtonSelectsPosition` | senior, Senior Lathe Operator | PASS | — |
| `roleButtonSelectsPosition` | junior, Junior Lathe Operator | PASS | — |
| `roleButtonSelectsPosition` | sales-executive, Sales Executive | PASS | — |
| `roleButtonSelectsPosition` | assistant-manager, Assistant Manager | PASS | — |

### ContactTest

| Case | Scenario | First run | Rerun |
| --- | --- | --- | --- |
| `completeEnquiryIsValidWithoutSubmitting` | — | PASS | — |
| `contactInformationAndRequiredFields` | — | PASS | — |
| `emailValidation` | Missing at sign | PASS | — |
| `emailValidation` | Missing domain | PASS | — |
| `emailValidation` | Valid address | PASS | — |
| `investmentDeepLinkSelectsCorrectTopic` | — | PASS | — |

### EmiCalculatorTest

| Case | Scenario | First run | Rerun |
| --- | --- | --- | --- |
| `interestFreeLoanAndReset` | — | PASS | — |
| `invalidInputsHaveNoEstimate` | 0, 10, 1, loan-amount | PASS | — |
| `invalidInputsHaveNoEstimate` | 10000, 101, 1, annual-rate | PASS | — |
| `invalidInputsHaveNoEstimate` | 10000, 10, 61, loan-tenure | PASS | — |
| `invalidInputsHaveNoEstimate` | 10000, 10, 0.1, loan-tenure | FAILURE | PASS |
| `reducingBalanceAndUnitConversion` | — | PASS | — |

### NavigationTest

| Case | Scenario | First run | Rerun |
| --- | --- | --- | --- |
| `narrowScreenMenuOpensAndCloses` | index.html, THE PARIDA, Ideas into enterprise. | PASS | — |
| `narrowScreenMenuOpensAndCloses` | billing.html, Billing Software, Billing & Business Software | PASS | — |
| `narrowScreenMenuOpensAndCloses` | careers.html, Careers, Careers at The Parida | PASS | — |
| `narrowScreenMenuOpensAndCloses` | growth-roadmap.html, Growth Roadmap, Our Growth Roadmap | PASS | — |
| `narrowScreenMenuOpensAndCloses` | invest.html, Investment, Investment | FAILURE | PASS |
| `narrowScreenMenuOpensAndCloses` | emi-calculator.html, EMI Calculator, EMI Calculator | PASS | — |
| `navigationOpensExpectedDestinationAndMarksItActive` | Home, index.html#home | PASS | — |
| `navigationOpensExpectedDestinationAndMarksItActive` | Our Ventures, index.html#ventures | PASS | — |
| `navigationOpensExpectedDestinationAndMarksItActive` | About, index.html#about | PASS | — |
| `navigationOpensExpectedDestinationAndMarksItActive` | Our Approach, index.html#approach | FAILURE | PASS |
| `navigationOpensExpectedDestinationAndMarksItActive` | Growth Roadmap, growth-roadmap.html | PASS | — |
| `navigationOpensExpectedDestinationAndMarksItActive` | Billing Software, billing.html | PASS | — |
| `navigationOpensExpectedDestinationAndMarksItActive` | Investment, invest.html | PASS | — |
| `navigationOpensExpectedDestinationAndMarksItActive` | Careers, careers.html | PASS | — |
| `navigationOpensExpectedDestinationAndMarksItActive` | Contact, index.html#contact | PASS | — |
| `pagesHaveTitleHeadingLogoAndCurrentNavigation` | index.html, THE PARIDA, Ideas into enterprise. | PASS | — |
| `pagesHaveTitleHeadingLogoAndCurrentNavigation` | billing.html, Billing Software, Billing & Business Software | PASS | — |
| `pagesHaveTitleHeadingLogoAndCurrentNavigation` | careers.html, Careers, Careers at The Parida | PASS | — |
| `pagesHaveTitleHeadingLogoAndCurrentNavigation` | growth-roadmap.html, Growth Roadmap, Our Growth Roadmap | PASS | — |
| `pagesHaveTitleHeadingLogoAndCurrentNavigation` | invest.html, Investment, Investment | PASS | — |
| `pagesHaveTitleHeadingLogoAndCurrentNavigation` | emi-calculator.html, EMI Calculator, EMI Calculator | PASS | — |

### RoadmapInvestmentTest

| Case | Scenario | First run | Rerun |
| --- | --- | --- | --- |
| `investmentContentImagesAndSessionLink` | — | PASS | — |
| `progressDetailsAndOpportunityLink` | foundation, Local business operations, partnership | PASS | — |
| `progressDetailsAndOpportunityLink` | lathe, Lathe Workshop & Automobile Refurbishment and Resale, partnership | PASS | — |
| `progressPopupCanBeCancelled` | — | PASS | — |

### WebsiteModulesTest

| Case | Scenario | First run | Rerun |
| --- | --- | --- | --- |
| `mobileProductsEscapeRestoresFocus` | — | PASS | — |
| `publicEntryOpensWorkingPage` | #software, /real-estate-software/, Real Estate Software, a(href='/realestate/') | PASS | — |
| `publicEntryOpensWorkingPage` | #software, /logistics-software/, SUVRO Logistics, #demoEntry(href='/suvro/') | PASS | — |
| `publicEntryOpensWorkingPage` | #software, /billing.html, Billing Software, button.price | PASS | — |
| `publicEntryOpensWorkingPage` | #software, /smart-system/, Smart Automation, #room-heading | FAILURE | PASS |
| `publicEntryOpensWorkingPage` | .products-nav, /realestate/, Real Estate, #entry-email | PASS | — |
| `publicEntryOpensWorkingPage` | .products-nav, /smart-system/, Smart Automation, #room-heading | PASS | — |
| `publicEntryOpensWorkingPage` | .products-nav, /logistics-software/, SUVRO Logistics, a(href='/suvro/tracking/') | PASS | — |
| `publicEntryOpensWorkingPage` | footer, /privacy.html, Privacy, h1 | PASS | — |
| `ventureEnquiriesPreselectMatchingTopic` | — | FAILURE | PASS |
