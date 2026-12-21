# iCALLOG Studio — QA Documentation & Selenium Automation Suite

**Author:** Jay Upadhyay (Roll No: 30, TYBScIT)  
**Mentor / Guide:** Anjana Sarode Ma'am  
**Application Under Test (SUT):** [iCALLOG Studio](https://icallog-studio.netlify.app/)  

---

## Project Overview
This repository contains the end-to-end **Software Quality Assurance (QA) Documentation** and **Selenium WebDriver + TestNG Automation Framework** for **iCALLOG Studio** (a browser-based React, TypeScript, and WebGL interactive studio application).

The project follows an **8-Phase QA Engineering Lifecycle** aligned with ISO/IEC/IEEE 29148 requirement principles and Page Object Model (POM) automation best practices.

---

## Repository Structure

```text
iCALLOG-Selenium-QA/
├── docs/
│   ├── iCALLOG_Studio_SRS_Jay-v2.pdf       # Phase 1-3: Software Requirement Specification (SRS-ICLG-001)
│   ├── iCALLOG_Test_Scenarios-v2.xlsx      # Phase 4: Test Scenario Matrix & Coverage (TS-ICLG-001)
│   ├── iCALLOG_Test_Cases-v2.xlsx          # Phase 5: Detailed Test Cases & Execution Status (TC-ICLG-001)
│   └── iCALLOG_Automation_Tasks-v2.xlsx    # Phase 6: Automation Task Identification & POM Mapping (AT-ICLG-001)
├── src/
│   ├── main/java/com/icallog/pages/        # Phase 7: Page Object Classes (Locators & UI Actions)
│   └── test/java/com/icallog/tests/        # Phase 7-8: BaseTest & TestNG Test Classes (Assertions)
├── pom.xml                                 # Maven Dependencies (Selenium Java, TestNG, WebDriverManager)
└── README.md                               # Project Documentation & Execution Guide
```

---

## QA Documentation Summary (`docs/`)
1. **Software Requirement Specification (`iCALLOG_Studio_SRS_Jay-v2.pdf`):** Defines functional requirements (`FR-NAV`, `FR-CNV`, `FR-CTL`, `FR-EXP`, `FR-UI`), business rules (`BR-01` to `BR-04`), key use cases (`UC-01` to `UC-03`), non-functional targets (`NFR-01` to `NFR-05`), and risk mitigations.
2. **Test Scenario Matrix (`iCALLOG_Test_Scenarios-v2.xlsx`):** Maps 100% of functional requirements to Smoke, Regression, and E2E test scenarios (`SC-NAV-01` to `SC-UI-02`).
3. **Detailed Test Cases (`iCALLOG_Test_Cases-v2.xlsx`):** Contains step-by-step test procedures, preconditions, expected results, priority/severity ratings, and execution statuses (`TC-NAV-01` to `TC-UI-01`).
4. **Automation Task Identification (`iCALLOG_Automation_Tasks-v2.xlsx`):** Maps test cases to reusable Page Object methods and TestNG test assertions (`AT-01` to `AT-09`).

---

## Tech Stack
* **Language:** Java
* **Automation Tool:** Selenium WebDriver
* **Testing Framework:** TestNG
* **Build Tool:** Apache Maven
* **Design Pattern:** Page Object Model (POM)

---

## How to Run the Automation Suite
1. Clone this repository:
   ```bash
   git clone https://github.com/Jayupadhyay2857/iCALLOG-Selenium-QA.git
   ```
2. Open the project in **Eclipse IDE** or **IntelliJ IDEA** as an existing Maven project.
3. Ensure Google Chrome is installed and `pom.xml` dependencies are updated.
4. Run `testng.xml` or `StudioTest.java` via **Run As -> TestNG Test**.
