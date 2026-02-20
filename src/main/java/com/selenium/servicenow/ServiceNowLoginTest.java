package com.selenium.servicenow;

import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ServiceNowLoginTest {

    private static final Object NULL = null;

	public static void main(String[] args) throws InterruptedException {

        // ---------------- SETUP ----------------
    WebDriverManager.chromedriver().setup();
    WebDriver driver = new ChromeDriver();
    driver.manage().window().maximize();

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

    // ---------------- LOGIN ----------------
    driver.get("https://dev341296.service-now.com/navpage.do");

    wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user_name")))
            .sendKeys("admin");

    driver.findElement(By.id("user_password"))
            .sendKeys("dyK1G*%nn9FY");

    driver.findElement(By.id("sysverb_login")).click();
    System.out.println("Login successful");

    Thread.sleep(2500);

    // ---------------- POLARIS / SHADOW DOM NAVIGATION ----------------
    driver.switchTo().defaultContent();

    WebElement macro = wait.until(
            ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//*[starts-with(name(),'macroponent-')]"))
    );

    SearchContext shadow1 = macro.getShadowRoot();

    WebElement layout = shadow1.findElement(
            By.cssSelector("sn-canvas-appshell-layout"));

    WebElement polarisLayout = layout.findElement(
            By.cssSelector("sn-polaris-layout"));

    SearchContext shadow2 = polarisLayout.getShadowRoot();

    WebElement header = shadow2.findElement(
            By.cssSelector("sn-polaris-header"));

    SearchContext shadow3 = header.getShadowRoot();
    
   

    // ---------------- CLICK ALL ----------------
    WebElement allButton = shadow3.findElement(
            By.cssSelector("div[aria-label='All']"));

    ((JavascriptExecutor) driver).executeScript(
            "arguments[0].click();", allButton);

    Thread.sleep(3000);

    // ---------------- SEARCH incident.list ----------------
    WebElement allMenu = shadow3.findElement(
            By.cssSelector("sn-polaris-menu[aria-label='Unpinned All menu']"));

    SearchContext menuShadow = allMenu.getShadowRoot();

    WebElement filterInput = menuShadow.findElement(
            By.cssSelector("input#filter"));

    filterInput.clear();
    filterInput.sendKeys("incident.list");
    filterInput.sendKeys(Keys.ENTER);

    System.out.println("Opened Incident list");

    // ---------------- SWITCH TO gsft_main IFRAME ----------------
    Thread.sleep(5000);

    WebElement shadowHost = (WebElement) ((JavascriptExecutor) driver)
            .executeScript(
                    "return document.querySelector('body > macroponent-f51912f4c700201072b211d4d8c26010')"
                            + ".shadowRoot.querySelector('div > sn-canvas-appshell-root > "
                            + "sn-canvas-appshell-layout > sn-polaris-layout')");

    WebElement iframe = shadowHost.findElement(By.id("gsft_main"));
    driver.switchTo().frame(iframe);

    System.out.println("Switched to gsft_main iframe");

    // ---------------- CLICK NEW ----------------
    WebElement newBtn = wait.until(
            ExpectedConditions.elementToBeClickable(By.id("sysverb_new")));
    newBtn.click();

    // ---------------- ENTER SHORT DESCRIPTION ----------------
    WebElement shortDescription = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                    By.id("incident.short_description")));

    shortDescription.clear();
    shortDescription.sendKeys("Incident created via Selenium automation");

    // ---------------- CAPTURE INCIDENT NUMBER ----------------
    WebElement incidentNumberField = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                    By.id("incident.number")));

    String incidentNumber = incidentNumberField.getAttribute("value");
    System.out.println("Captured Incident Number: " + incidentNumber);

    // ---------------- SUBMIT INCIDENT ----------------
    WebElement submitButton = wait.until(
            ExpectedConditions.elementToBeClickable(By.id("sysverb_insert")));

    ((JavascriptExecutor) driver).executeScript(
            "arguments[0].click();", submitButton);

    System.out.println("Incident submitted successfully 🥳");

    WebElement searchInput = driver.findElement(
            By.xpath("//span[@id='incident_hide_search']//input[@type='search']")
    );

    searchInput.clear();
    searchInput.sendKeys(incidentNumber);
    Thread.sleep(3000);
    searchInput.sendKeys(Keys.ENTER);
    
    System.out.print("Search button work successfully");     
    // ---------------- NAVIGATE BACK TO INCIDENT LIST ----------------
  
    WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));

    WebElement incidentLink = wait.until(
            ExpectedConditions.elementToBeClickable(
                    By.xpath("//a[@class='linked formlink' and text()='" + incidentNumber + "']")
            )
    );

    incidentLink.click();
    System.out.println("Clicked incident: " + incidentNumber);
    System.out.println("successfully able to click on the incident number");
    
    
    WebElement stateDropdown = wait.until(
            ExpectedConditions.elementToBeClickable(By.id("incident.state"))
    );
    
    Select stateSelect = new Select(stateDropdown);
    stateSelect.selectByVisibleText("On Hold");
    
    WebElement stateDropdown2 = wait.until(
            ExpectedConditions.elementToBeClickable(By.id("incident.hold_reason"))
    );
    
    Select stateSelect2 = new Select(stateDropdown2);
    stateSelect2.selectByVisibleText("Awaiting Caller");
    
    
System.out.println("successfully Resolved the incident");
    
    WebDriverWait wait11 = new WebDriverWait(driver, Duration.ofSeconds(10));

    WebElement NoteTab = wait.until(
            ExpectedConditions.elementToBeClickable(
                    By.xpath("//*[@id=\"tabs2_section\"]/span[1]/span[1]")
            )
    );

    // Click the parent tab element
    NoteTab.click();
    
    
    
    WebElement additionalComments = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                    By.id("activity-stream-comments-textarea")));

    additionalComments.clear();
    additionalComments.sendKeys("Waiting for caller response.");

    
    
    
    /*
    WebElement stateDropdown = wait.until(
            ExpectedConditions.elementToBeClickable(By.id("incident.state"))
    );

    Select stateSelect = new Select(stateDropdown);
    stateSelect.selectByVisibleText("Resolved");
    

    System.out.println("successfully Resolved the incident");
    
    WebDriverWait wait11 = new WebDriverWait(driver, Duration.ofSeconds(10));

    WebElement resolutionTab = wait.until(
            ExpectedConditions.elementToBeClickable(
                    By.xpath("//span[@class='tab_caption_text' and text()='Resolution Information']")
            )
    );

    // Click the parent tab element
    resolutionTab.click();

    System.out.println("Resolution Information tab clicked");

    WebElement stateDropdown4 = wait.until(
            ExpectedConditions.elementToBeClickable(By.id("incident.close_code"))
    );

    Select stateSelect1 = new Select(stateDropdown4);
    stateSelect1.selectByVisibleText("Resolved by caller");

    
    WebElement ResolutionNotes = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                    By.id("incident.close_notes")));

    WebElement resolutionNotes = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                    By.id("incident.close_notes")
            )
    );

    resolutionNotes.clear();
    WebElement assignedToField = driver.findElement(
            By.id("sys_display.incident.assigned_to")
    );

    String assignedToName = assignedToField.getAttribute("value");
    System.out.println("Assigned To Name: " + assignedToName);

    WebElement resolutionNotes1 = driver.findElement(
            By.id("incident.close_notes")
    );

    resolutionNotes1.clear();
    resolutionNotes1.sendKeys(
            "Issue resolved by " + assignedToName + " after validation."
    );


    System.out.println("Resolution notes updated with Assigned To name");
    
    driver.findElement(By.id("resolve_incident")).click();

    System.out.println("the incident is successfully resolved"+" "+incidentNumber);

  */
    
    
    
    
    driver.switchTo().defaultContent();

    JavascriptExecutor js = (JavascriptExecutor) driver;

    // 🔎 Find Search Input inside nested Shadow DOM
    WebElement searchInput1 = (WebElement) js.executeScript(

        "function findInput(root) {" +
        "  if (!root) return null;" +

        // Try finding input with Search placeholder
        "  var el = root.querySelector('input[placeholder*=\"Search\"]');" +
        "  if (el) return el;" +

        // Traverse all elements for shadow roots
        "  var all = root.querySelectorAll('*');" +
        "  for (var i = 0; i < all.length; i++) {" +
        "    if (all[i].shadowRoot) {" +
        "      var found = findInput(all[i].shadowRoot);" +
        "      if (found) return found;" +
        "    }" +
        "  }" +
        "  return null;" +
        "}" +

        "return findInput(document);"
    );

    if (searchInput1 != null) {

        searchInput1.click();
        searchInput1.clear();
        searchInput1.sendKeys(incidentNumber);
        searchInput1.sendKeys(Keys.ENTER);
        

        System.out.println("Search input found and value entered: " + incidentNumber);

    } else {

        System.out.println("Search input NOT found inside shadow DOM");

    }
    
 
    
        Thread.sleep(5000);
        driver.quit();
    }
}
