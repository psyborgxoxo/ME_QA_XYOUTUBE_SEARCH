package demo.wrappers;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Wrappers {
    /*
     * Write your selenium wrappers here
     */

    public static void click(WebElement element) {
        if (element.isDisplayed()) {
            element.click();
        }
    }

    public static void sendKeys(WebElement element, String keysToSend) {
        if (element.isDisplayed()) {
            element.clear();
            element.sendKeys(keysToSend);
        }
    }

    public static long parseLikes(String likesText) {
        if (likesText == null || likesText.isEmpty()) {
            return 0;
        }
        likesText = likesText.trim().toUpperCase();
        double value;
        if (likesText.endsWith("K")) {
            value = Double.parseDouble(likesText.substring(0, likesText.length() - 1)) * 1000;
        } else if (likesText.endsWith("M")) {
            value = Double.parseDouble(likesText.substring(0, likesText.length() - 1)) * 1_000_000;
        } else {
            try {
                value = Double.parseDouble(likesText);
            } catch (NumberFormatException e) {
                value = 0;
            }
        }
        return (long) value;
    }

    public static String getText(WebElement element) {
    return element.getText();
}

    public static long parseViews(String viewsText) {
        if (viewsText == null || viewsText.isEmpty()) {
            return 0;
        }
        // Remove " views" part
        viewsText = viewsText.split(" ")[0].trim().toUpperCase();
        double value;

        if (viewsText.endsWith("K")) {
            value = Double.parseDouble(viewsText.substring(0, viewsText.length() - 1)) * 1_000;
        } else if (viewsText.endsWith("M")) {
            value = Double.parseDouble(viewsText.substring(0, viewsText.length() - 1)) * 1_000_000;
        } else if (viewsText.endsWith("B")) {
            value = Double.parseDouble(viewsText.substring(0, viewsText.length() - 1)) * 1_000_000_000;
        } else {
            try {
                // Remove commas for direct parsing
                value = Double.parseDouble(viewsText.replaceAll(",", ""));
            } catch (NumberFormatException e) {
                value = 0;
            }
        }
        return (long) value;
    }

}
