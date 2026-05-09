package cucumber;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features="src/test/java/cucumber", glue="endToEndSelenium.stepDefinitions", monochrome=true
, plugin= {"html:target/cucumber.html"}, tags="@Error")
public class TestRunnerTest extends AbstractTestNGCucumberTests{

}
