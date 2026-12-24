package ashwin.lld.design_patterns.creational.abstract_pattern.factory;

import ashwin.lld.design_patterns.creational.abstract_pattern.classes.WindowCheckbox;
import ashwin.lld.design_patterns.creational.abstract_pattern.classes.WindowsButton;
import ashwin.lld.design_patterns.creational.abstract_pattern.interfaces.Button;
import ashwin.lld.design_patterns.creational.abstract_pattern.interfaces.Checkbox;

public class WindowsFactory implements UIFactory{
    @Override
    public Button createButton() {
        return new WindowsButton();
    }

    @Override
    public Checkbox createCheckbox() {
        return new WindowCheckbox();
    }
}
