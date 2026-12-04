package steps;

import io.cucumber.java.Before;

public class Hooks {

    private final ScenarioContext context;

    public Hooks(ScenarioContext context) {
        this.context = context;
    }

    @Before
    public void resetState() {
        context.reset();
    }
}
