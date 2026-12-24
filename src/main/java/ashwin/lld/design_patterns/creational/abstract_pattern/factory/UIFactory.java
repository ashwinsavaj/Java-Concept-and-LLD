package ashwin.lld.design_patterns.creational.abstract_pattern.factory;

import ashwin.lld.design_patterns.creational.abstract_pattern.interfaces.Button;
import ashwin.lld.design_patterns.creational.abstract_pattern.interfaces.Checkbox;

public interface UIFactory {
    Button createButton();
    Checkbox createCheckbox();
}
