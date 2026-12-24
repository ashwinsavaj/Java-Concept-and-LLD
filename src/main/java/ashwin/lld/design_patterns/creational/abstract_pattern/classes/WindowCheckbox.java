package ashwin.lld.design_patterns.creational.abstract_pattern.classes;

import ashwin.lld.design_patterns.creational.abstract_pattern.interfaces.Checkbox;

public class WindowCheckbox implements Checkbox {
    @Override
    public void check() {
        System.out.println("Checking Windows-style checkbox");
    }
}
