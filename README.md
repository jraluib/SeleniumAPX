# Sample Selenium Code by Jayson Romel Luib

## Requirements
Java 17+, Maven 3.8+, Chrome/Firefox/Edge (drivers download automatically).

## Point it at any web app
Edit `src/test/resources/config.properties`:

    url=https://your-app.com
    browser=chrome
    headless=false

Or override per run:

    mvn test -Durl=https://demoqa.com/automation-practice-form
-Dbrowser=firefox -Dheadless=true

## Run by tag
    mvn test -Dcucumber.filter.tags="@smoke"
    mvn test -Dcucumber.filter.tags="@login and not @regression"

Report: `target/cucumber-report.html`

## Structure
    src/main/java/framework/
        ConfigReader.java        config + -D overrides
        DriverFactory.java       starts/stops browser
        BasePage.java            click / type / wait helpers
    src/test/resources/features/
        login.feature            Gherkin scenarios (example)
    src/test/java/
        pages/LoginPage.java             page object (example)
        stepdefinitions/CommonSteps.java generic steps (open app, check title)
        stepdefinitions/LoginSteps.java  example steps
        hooks/Hooks.java                 browser setup/teardown, screenshot on failure
        runner/TestRunner.java           Cucumber entry point

## Add a new feature
1. Add `src/test/resources/features/yourfeature.feature`.
2. Add a page object in `pages/` extending `BasePage`.
3. Add step definitions in `stepdefinitions/` that call the page object.
4. Run `mvn test`.


Run in CI CD

1. Go to github click Actions Tab and click CI?CD workflow then click Run Workflow


2.Upon clicking you can select which branch and tag you can run
 And check for cucumber-report

How to get test results

1. In folder go to C:\Users\jraluib\AndroidStudioProjects\selenium-cucumber-framework\target and check for cucumber-report.html


