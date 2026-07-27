package org.example.base;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.utils.ConfigReader;

public class BaseTest
{
    private static final Logger logger = LogManager.getLogger(BaseTest.class);

    public void setup() {
        String baseUrl = ConfigReader.getProperty("base.url");
        logger.info("Base URL: {}", baseUrl);
    }
}