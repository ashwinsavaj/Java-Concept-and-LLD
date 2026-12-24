package ashwin.lld.design_patterns.creational.abstract_pattern;

import ashwin.lld.design_patterns.creational.abstract_pattern.factory.UIFactory;
import ashwin.lld.design_patterns.creational.abstract_pattern.factory.WindowsFactory;

public class MainClass {
    public static void main(String[] args) {
        UIFactory factory = new WindowsFactory();
        Application app = new Application(factory);
        app.renderUI();
    }
}
