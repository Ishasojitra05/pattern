package structural.composite;

import java.util.ArrayList;
import java.util.List;

public class Composite implements Component {
    private List<Component> children = new ArrayList<>();

    public void add(Component c) {
        children.add(c);
    }

    @Override
    public void show() {
        for (Component c : children) {
            c.show();
        }
    }
}
