package org.example;

import org.openqa.selenium.chrome.ChromeDriver;

public class LaunchTest
{

    public void launch_Browser() {
        ChromeDriver driver = new ChromeDriver();
        driver.get("");
    }
}

