# Gallery Application QA Automation Suite

## Overview

This repository contains automated **UI** and **security-focused** tests for the **Gallery Web Application**.

The automation framework was built using:

* Java
* Selenium WebDriver
* TestNG
* Maven
* GitHub Actions (CI/CD)

The objective of this project is to validate core application functionality, UI behavior, authentication, authorization, and end-to-end user workflows through automated browser testing.

---

# Test Coverage

The automation suite covers the following areas:

* Smoke Testing
* UI Interaction Testing
* Authentication & Session Management
* Security & Access Control
* Routing & Navigation Validation

---

# Test Execution Summary

| Test Case ID | Title                         | Category           | Type          | Priority | Preconditions          | Expected Result            | Actual Result               | Status   | Defect  |
| ------------ | ----------------------------- | ------------------ | ------------- | -------- | ---------------------- | -------------------------- | --------------------------- | -------- | ------- |
| GS_TC_001    | Verify Main Page Loads        | App Initialization | Smoke         | High     | Application deployed   | H1 displays **"Welcome"**  | UI loaded successfully      | ✅ Passed | —       |
| GS_TC_002    | Verify Login Flow             | Authentication     | UI / Security | High     | Valid account exists   | Redirect to Dashboard      | Login successful            | ✅ Passed | —       |
| GS_TC_003    | Verify Dashboard Cards        | UI Components      | UI            | High     | User logged in         | Dashboard cards visible    | Cards displayed             | ✅ Passed | —       |
| GS_TC_004    | Verify Download Button        | UI Components      | UI            | Medium   | User logged in         | Download button visible    | Button displayed            | ✅ Passed | —       |
| GS_TC_005    | Verify Update Button          | UI Components      | UI            | Medium   | User logged in         | Update button visible      | Button displayed            | ✅ Passed | —       |
| GS_TC_006    | Verify Delete Button          | UI Components      | UI            | Medium   | User logged in         | Delete button visible      | Button displayed            | ✅ Passed | —       |
| GS_TC_007    | Verify Image Modal            | UI Components      | UI            | Medium   | User logged in         | Modal opens correctly      | Modal displayed             | ✅ Passed | —       |
| GS_TC_008    | Verify Logout Flow            | Authentication     | Security      | High     | User logged in         | Return to Home page        | Logout successful           | ✅ Passed | —       |
| GS_TC_009    | Verify Invalid Login          | Authentication     | Security      | High     | Login page             | Error message displayed    | Error displayed             | ✅ Passed | —       |
| GS_TC_010    | Verify Protected Route Access | Routing            | Security      | High     | User not authenticated | Custom 404 / Access denied | Django Debug Page displayed | ❌ Failed | DEF-001 |

---

# Authentication & Security Testing

These tests validate secure authentication workflows and verify that protected resources remain inaccessible to unauthenticated users.

### Covered Scenarios

* Successful authentication using valid credentials
* Invalid credential validation
* Session termination after logout
* Authorization checks for protected gallery routes

---

# Functional & UI Testing

These tests verify that the application's user interface behaves as expected.

### Covered Scenarios

* Dashboard card rendering
* Download button visibility
* Update button visibility
* Delete button visibility
* Image modal interaction

---

# Defects Identified

| Defect ID | Description                                                                                                                          |
| --------- | ------------------------------------------------------------------------------------------------------------------------------------ |
| DEF-001   | Accessing `/gallery` while unauthenticated exposes the Django debug error page instead of a user-friendly 404 or access denied page. |

---

# Tools & Technologies

| Tool               | Purpose                |
| ------------------ | ---------------------- |
| Java               | Programming Language   |
| Selenium WebDriver | Browser Automation     |
| TestNG             | Test Framework         |
| Maven              | Dependency Management  |
| GitHub Actions     | Continuous Integration |

---

# Project Purpose

This project demonstrates practical QA engineering skills including:

* Designing maintainable automation frameworks using the **Page Object Model (POM)**
* Building stable, non-flaky Selenium test suites
* Performing authentication and authorization testing
* Validating application security through automated negative testing
* Integrating automated test execution with GitHub Actions

The automation suite simulates real user interactions while validating application functionality, usability, and security to help ensure reliable software releases.
