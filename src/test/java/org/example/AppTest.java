package org.example;
import org.example.base.MobileBase;
import org.testng.annotations.Test;

public class AppTest extends MobileBase
{
    @Test
    public void launchApplication()
    {
        setup();
        System.out.println("Automation Assessment Test Executed");
    }
}