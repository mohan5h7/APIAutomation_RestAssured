package hooks;

import core.ApiContext;
import core.ConfigManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import reporting.ExtentReportUtil;

public class Hooks {

    @Before
    public void beforeScenario(Scenario scenario) {

    	String env = System.getProperty("env", "dev");

    	ConfigManager.loadConfig(env);

        ExtentReportUtil.startReport();

        ExtentReportUtil.createTest(scenario.getName());
    }

    @After
    public void afterScenario(Scenario scenario) {

        if (scenario.isFailed()) {

            ExtentReportUtil.fail("Scenario Failed");

        } else {

            ExtentReportUtil.pass("Scenario Passed");
        }

        ApiContext.clear();

        ExtentReportUtil.clearTest();
    }
}