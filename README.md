# Signup Automation – The Authorized Partner

This project aims to automate testing for signup process on the website below.

**https://authorized-partner.vercel.app**

The automation framework has been developed using the Java, Selenium WebDriver, TestNG, and Maven tools. The verification of the email OTP has been done directly from the Gmail mailbox through Internet Message Access Protocol (IMAP).

---

# Features

The test automates the complete signup process:

- Account Setup
- Email Verification using OTP
- Agency Details
- Professional Experience
- Verification & Preferences
- Document Upload
- Form Submission

---

# Tech Stack

- Java 
- Selenium WebDriver
- TestNG 
- Maven
- WebDriverManager 
- Datafaker 
- JavaMail (javax.mail) 
- Google Chrome (Latest)

---

# Project Structure

```
src
├── main
│   └── java
│       ├── pages
│       └── utils
│
└── test
    └── java
        └── tests

Test_Certificate
└── image1.jpeg

pom.xml
README.md
```

---

# Prerequisites

The following are to be installed:

- Java JDK 21 
- Maven
- Google Chrome
- IntelliJ IDEA 

WebDriverManager automatically downloads the ChromeDriver.


---

# Environment Variables

Create the following environment variables:
TEST_EMAIL_APP_PASSWORD: Gmail App Password

---

# Test Data

The project generates test data automatically using **Datafaker**.

Generated dynamically:

- First Name
- Last Name
- Email
- Phone Number
- Company Name

Each time when it execute it creates a unique Gmail address using the Gmail and alias feature.

Example:

```
testuser+123456@gmail.com
```

It allows every test to create a new account.

---

# File Upload

A sample document is uploaded during the verification step which can be You can replace this with any valid JPG, PNG, or PDF file under 5 MB.

Location:

```
Test_Certificate/image1.jpeg
```

---

# Running the Test

## Using IntelliJ IDEA

1. Open the project.
2. Wait for Maven dependencies to download.
3. Configure the environment variables.
4. Open:SignupFlowTest.java
5. Right click the test method.
6. Select Run.

---

# Test Flow

The automation performs the following steps:

1. Fill Account Details
2. Receive OTP via Gmail
3. Read OTP using IMAP
4. Verify Email
5. Fill Agency Details
6. Fill Professional Experience
7. Upload Business Document
8. Submit Registration
9. Verify Successful Signup

---

# Notes

- The automation waits for the OTP mail for up to 2 minutes.
- Chrome starts in non-headless mode, enabling you to watch its execution.
- WebDriverManager will download the appropriate ChromeDriver version automatically.
- There is no personal data hard-coded; all the test data is dynamic.

---

# Dependencies

- Selenium WebDriver
- TestNG
- WebDriverManager
- Datafaker
- JavaMail

