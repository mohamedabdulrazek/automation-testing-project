# OrangeHRM Automation Testing Project

This is my automation testing project for the OrangeHRM demo site.
I used Java, Selenium WebDriver, TestNG and the Page Object Model.

Site: https://opensource-demo.orangehrmlive.com/web/index.php/auth/login
Login: Admin / admin123

## Test cases

The project has 11 test cases:

1. Login with a valid user
2. Login with a wrong user
3. Login with empty fields
4. Search an employee in PIM
5. Search an employee that does not exist
6. Open the Add Employee page
7. Add an employee with an empty first name
8. Add a new employee and find it in the employee list (end to end)
9. Check the fields in Admin > Add User
10. Check the footer and the OrangeHRM link
11. Check the sidebar menu items

## Tools I used

- Java 11
- Selenium WebDriver 4
- TestNG
- Maven
- Jackson to read the JSON test data
- Log4j2 for the logs
- Allure for the report

## How to run

You need Java 11, Maven and Google Chrome.

```
mvn test
```

Selenium Manager downloads the ChromeDriver by itself, so you do not need to install it.

## Test data and configuration

- `src/test/resources/config.properties` has the base url, the browser and the wait time.
- `src/test/resources/testdata/testdata.json` has the login data, the employee names and the expected texts.
  The tests read it with a TestNG DataProvider.

## Parallel run

`testng.xml` runs the test classes in parallel with `parallel="tests"` and `thread-count="3"`.
`DriverFactory` keeps the driver in a `ThreadLocal`, so every thread has its own browser.

## Allure report

```
mvn test
allure generate allure-results --clean -o allure-report
allure open allure-report
```

The `allure-report` folder is in the repo. The `allure-results` folder is not, it is in `.gitignore`.

## Notes

- I used explicit waits everywhere and no `Thread.sleep`.
- When a test fails, a screenshot and the page source are added to the Allure report.
- The tests run headless by default. You can watch them with `mvn test -Dheadless=false`.
