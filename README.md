# TAMUT-PROJECT2
Project 2 UI Automation Using Selenium, TestNG and Page Object Model
This project automates five test cases on the Texas A&M University-Texarkana website using Java, Selenium WebDriver, TestNG, Page Object Model, and PageFactory.

Test Results

Test Case

Result

Test Case 1 – Visit Us

Passed

Test Case 2 – Computer Science Search

Passed

Test Case 3 – Academics Navigation

Passed

Test Case 4 – Women Search

Passed

Test Case 5 – Alumni Navigation

Failed: Required link not found

Total tests executed: 5

Passed: 4

Failed: 1

Skipped: 0

Website Discrepancies

The Computer Science page uses "Apply to A&M Texarkana Today" instead of "Apply Here." The locator was updated to match the current website.

The "Join the Alumni Association" link could not be located on the Alumni & Friends page. SoftAssert was used to report this failure while allowing the remaining verifications to execute successfully.

Execution Instructions

Import the project into Eclipse as an existing Maven project.

Update Maven dependencies.

Install Google Chrome.

Place a compatible chromedriver.exe inside the drivers folder.

Right-click testng.xml.

Select Run As → TestNG Suite.

Review the execution results.
