package TestRunner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		features = "src/test/resources/Features",
		glue = {"com.cucumber.stepdefinitions", "com.cucumber.hooks"},
		tags = "@Sandeep",
		plugin = {
				"pretty",
				"html:target/cucumber-report.html",
				"json:target/cucumber.json",
				"rerun:target/rerun.txt"
		},
		monochrome = true,
		dryRun = true
)
public class MyRunner {
}