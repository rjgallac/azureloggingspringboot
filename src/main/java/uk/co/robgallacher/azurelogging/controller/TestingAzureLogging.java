package uk.co.robgallacher.azurelogging.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.apache.commons.logging.Log;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/test-logging")
public class TestingAzureLogging {

    private static final org.slf4j.Logger LOGGER = org.slf4j.LoggerFactory.getLogger(TestingAzureLogging.class);

    @GetMapping
    public String getMethodName(@RequestParam String param) {
        
        LOGGER.info("This is an info log message with param: " + param);
        LOGGER.warn("This is a warn log message with param: " + param);
        LOGGER.error("This is an error log message with param: " + param);  
        return new String("test");
    }
    

}
