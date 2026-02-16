package weeklyassessment;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        //features = "src/test/resources/feature",
        features = "src/test/resources/feature/login1.feature",
        		//"src/test/resources/feature/sauce.feature",
        glue = "weeklyassessment",
        plugin = {"venna","html:target/cucumber-reports.html"},
        monochrome = true)
public class testrunner {
}

