package runner;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.FeatureWrapper;
import io.cucumber.testng.PickleWrapper;
import io.cucumber.testng.TestNGCucumberRunner;
import listeners.RetryAnalyzer;
import listeners.TestListener;

@Listeners(TestListener.class)
@CucumberOptions(features = "src/test/resources/features", 
glue = { "stepdefinitions", "hooks" }, 
plugin = {
		"pretty" }, 
monochrome = true)

public class TestRunner {

	private TestNGCucumberRunner runner;

	@BeforeClass
	public void setup() {

		runner = new TestNGCucumberRunner(this.getClass());
	}

	@Test(dataProvider = "scenarios", retryAnalyzer = RetryAnalyzer.class)
	public void runScenario(PickleWrapper scenario, FeatureWrapper feature) {

		runner.runScenario(scenario.getPickle());
	}

	@DataProvider(name = "scenarios", parallel = true)
	public Object[][] getScenarios() {

		return runner.provideScenarios();
	}

	@AfterClass
	public void tearDown() {

		runner.finish();
	}
}