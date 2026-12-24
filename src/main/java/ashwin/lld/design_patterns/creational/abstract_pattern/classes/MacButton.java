package ashwin.lld.design_patterns.creational.abstract_pattern.classes;

import ashwin.lld.design_patterns.creational.abstract_pattern.interfaces.Button;

public class MacButton implements Button {
    @Override
    public void render() {
        System.out.println("Rendering Mac-style button");
    }
}
