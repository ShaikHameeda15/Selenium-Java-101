# Selenium Java Automation Framework

## Project Overview

This project demonstrates web application automation using Selenium WebDriver with Java and TestNG. It includes automated test scenarios, reusable test setup, explicit waits, element locators, and cross-browser execution using LambdaTest.

## Tech Stack

- **Programming Language:** Java
- **Automation Tool:** Selenium WebDriver
- **Testing Framework:** TestNG
- **Build Tool:** Maven
- **Cloud Testing Platform:** LambdaTest
- **Browsers:** Chrome, Microsoft Edge, Firefox

## Automated Test Scenarios

### 1. Simple Form Demo
- Navigate to the Simple Form Demo page.
- Enter a message.
- Verify that the displayed message matches the entered text.

### 2. Drag and Drop Sliders
- Navigate to the Drag & Drop Sliders page.
- Adjust the slider from 15 to 95.
- Verify the final slider value.

### 3. Input Form Submit
- Validate mandatory field validation.
- Enter the required form details.
- Submit the form.
- Verify the success message.

## Framework Structure

- `BaseTest.java` – Reusable browser setup and teardown.
- `GridTest.java` – Automated test scenarios.
- `testng.xml` – Browser configurations and parallel execution.
- `pom.xml` – Maven dependencies and project configuration.

## Execution

1. Clone the repository.
2. Open the project in an IDE such as Eclipse or IntelliJ IDEA.
3. Configure Java, Maven, and the required dependencies.
4. Set your LambdaTest credentials as environment variables:
   - `LT_USERNAME`
   - `LT_ACCESS_KEY`
5. Run the TestNG suite using `testng.xml`.

**Note:** LambdaTest credentials should be stored securely and must not be committed to the repository.

## Objective

To demonstrate practical knowledge of Selenium automation, Java, TestNG, reusable framework design, and cross-browser testing.
