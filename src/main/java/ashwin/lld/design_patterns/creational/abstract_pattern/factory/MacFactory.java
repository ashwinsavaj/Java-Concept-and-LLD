package ashwin.lld.design_patterns.creational.abstract_pattern.factory;

import ashwin.lld.design_patterns.creational.abstract_pattern.classes.MacButton;
import ashwin.lld.design_patterns.creational.abstract_pattern.classes.MacCheckbox;
import ashwin.lld.design_patterns.creational.abstract_pattern.classes.WindowCheckbox;
import ashwin.lld.design_patterns.creational.abstract_pattern.classes.WindowsButton;
import ashwin.lld.design_patterns.creational.abstract_pattern.interfaces.Button;
import ashwin.lld.design_patterns.creational.abstract_pattern.interfaces.Checkbox;

public class MacFactory implements UIFactory{
    @Override
    public Button createButton() {
        return new MacButton();
    }

    @Override
    public Checkbox createCheckbox() {
        return new MacCheckbox();
    }
}