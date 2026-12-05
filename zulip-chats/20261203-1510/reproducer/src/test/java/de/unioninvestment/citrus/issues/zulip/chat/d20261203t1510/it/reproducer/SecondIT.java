package de.unioninvestment.citrus.issues.zulip.chat.d20261203t1510.it.reproducer;

import org.citrusframework.annotations.CitrusTest;
import org.citrusframework.testng.spring.TestNGCitrusSpringSupport;
import org.springframework.context.annotation.Configuration;
import org.springframework.test.context.ContextConfiguration;
import org.testng.annotations.Test;

@ContextConfiguration(classes = {SecondIT.Config.class})
public class SecondIT extends TestNGCitrusSpringSupport {

    @Configuration
    static class Config {}

    @Test
    @CitrusTest
    public void two() {
    }

}
