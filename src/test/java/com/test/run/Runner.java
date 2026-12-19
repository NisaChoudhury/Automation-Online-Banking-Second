
//package com.test.run;

//public class Runner {}

package com.test.run;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
plugin = { "json:target/cucumber.json" }, // for report
features = { "./src/main/resources/LoginScenarioOutline.feature"}, //
glue = { "com.cucumber.stepdef" }, 
//tags = "@Smoke and Positive", 
dryRun = false, // true only when no step def
//strict = true, // only step def
monochrome = true
)
public class Runner extends AbstractTestNGCucumberTests {
// cucumber hook
}