package ashwin.lld.design_patterns.creational.abstract_pattern;

import ashwin.lld.design_patterns.creational.abstract_pattern.factory.UIFactory;
import ashwin.lld.design_patterns.creational.abstract_pattern.interfaces.Button;
import ashwin.lld.design_patterns.creational.abstract_pattern.interfaces.Checkbox;

public class Application {
    private final Button button;
    private final Checkbox checkbox;

    public Application(UIFactory factory) {
        this.button = factory.createButton();
        this.checkbox = factory.createCheckbox();
    }

    public void renderUI() {
        button.render();
        checkbox.check();
    }
}
