
package com.cibertec.api.runner;

import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

import io.cucumber.junit.CucumberOptions;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
    features = "src/test/resources/features",
    glue = "com.cibertec.api.steps",
    plugin = {"pretty"}
)
public class TestRunnerTest {
}
