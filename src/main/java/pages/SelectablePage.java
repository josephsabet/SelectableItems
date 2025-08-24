package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SelectablePage {
    private WebDriver driver;

    // Locators
    private By listItem = By.xpath("//li[text()='Dapibus ac facilisis in']");
    private By gridTab = By.id("demo-tab-grid");
    private By gridItem = By.xpath("//li[text()='Three']");

    public SelectablePage(WebDriver driver) {
        this.driver = driver;
    }

    // Actions
    public void clickListItem() {
        driver.findElement(listItem).click();
    }

    public boolean isListItemActive() {
        WebElement item = driver.findElement(listItem);
        return item.getAttribute("class").contains("active");
    }

    public void clickGridTab() {
        driver.findElement(gridTab).click();
    }

    public void clickGridItem() {
        driver.findElement(gridItem).click();
    }

    public boolean isGridItemActive() {
        WebElement item = driver.findElement(gridItem);
        return item.getAttribute("class").contains("active");
    }
}
