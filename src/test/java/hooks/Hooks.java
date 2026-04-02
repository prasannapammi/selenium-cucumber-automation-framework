package hooks;

import base.BaseTest;
import io.cucumber.java.Before;
import io.cucumber.java.After;

public class Hooks extends BaseTest {

    @Before
    public void beforeScenario() {
        setup();
    }

    @After
    public void afterScenario() {
        teardown();
    }
}