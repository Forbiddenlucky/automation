package com.shine.automation;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class shineAutomation {

    static WebDriver driver;
    static WebDriverWait wait;

    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        driver.manage().window().maximize();

        try {
            // ================= STEP 1: OPEN SHINE =================
            driver.get("https://www.shine.com/");
            System.out.println("✅ Opened Shine.com");

            // ================= STEP 2: CLICK LOGIN =================
            WebElement loginBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//button[contains(text(),'Login')]")));
            loginBtn.click();

            System.out.println("⏸️ Please LOGIN MANUALLY (60 seconds)");
            System.out.println("👉 Enter email, password, captcha if any");

            // ================= STEP 3: WAIT FOR MANUAL LOGIN =================
            Thread.sleep(60000); // 60 seconds manual login time

            takeScreenshot("1_manual_login_done.png");

            // ================= STEP 4: GO TO JOB SEARCH =================
            driver.get("https://www.shine.com/job-search/");
            System.out.println("✅ Navigated to Job Search page");

            // ================= STEP 5: FILL SEARCH FORM =================
            WebElement jobInput = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("id_q")));
            WebElement locInput = driver.findElement(By.id("id_loc"));
            WebElement expInput = driver.findElement(By.id("id_exp"));

            jobInput.clear();
            jobInput.sendKeys("Software Testing");

            locInput.clear();
            locInput.sendKeys("Hyderabad");

            expInput.clear();
            expInput.sendKeys("2");

            takeScreenshot("2_search_fields_filled.png");

            // ================= STEP 6: CLICK SEARCH =================
            WebElement searchBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//button[contains(text(),'Search jobs')]")));
            searchBtn.click();

            System.out.println("✅ Job search executed");
            takeScreenshot("3_search_results.png");

        } catch (Exception e) {
            System.out.println("❌ Error occurred: " + e.getMessage());
            takeScreenshot("error_generic.png");
            e.printStackTrace();
        } finally {
            driver.quit();
            System.out.println("✅ Browser closed");
        }
    }

    // ================= SCREENSHOT METHOD =================
    public static void takeScreenshot(String fileName) {
        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File src = ts.getScreenshotAs(OutputType.FILE);
            Files.createDirectories(Paths.get("screenshots"));
            Files.copy(
                    src.toPath(),
                    Paths.get("screenshots", fileName),
                    StandardCopyOption.REPLACE_EXISTING
            );
            System.out.println("📸 Screenshot saved: " + fileName);
        } catch (IOException e) {
            System.out.println("❌ Screenshot failed");
        }
    }
}
