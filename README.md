# Shine Job Search Automation

This project demonstrates Selenium automation for Shine.com using Java.
Due to job portal security (CAPTCHA and bot-detection), login is performed manually,
and post-login job search is automated.

## Features
- Opens Shine.com
- Clicks Login button
- Allows manual login (60 seconds)
- Navigates to Job Search page
- Searches jobs with:
  - Role: Software Testing
  - Location: Hyderabad
  - Experience: 2 Years
- Captures screenshots at each step

## Tech Stack
- Java (JDK 17)
- Selenium WebDriver
- Maven
- WebDriverManager
- Chrome Browser

## How to Run
1. Clone the repository
2. Open project in Eclipse / IntelliJ
3. Run `shineAutomation.java` as **Java Application**
4. Login manually within 60 seconds
5. Automation continues with job search

## Important Note
- Manual login is intentional due to Shine.com security restrictions
- Project is for educational/demo purposes only

## Author
Abhishek Kushwaha
