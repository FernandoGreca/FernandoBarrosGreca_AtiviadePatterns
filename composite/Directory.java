package composite;

import java.util.ArrayList;
import java.util.List;

public class Directory implements FileSystemComponent {
    private final String name;
    private final List<FileSystemComponent> components = new ArrayList<>();

    public Directory(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public long getSize() {
        long total = 0;

        for (FileSystemComponent component : components) {
            total += component.getSize();
        }

        return total;
    }

    @Override
    public void display(String indentation) {
        System.out.println(indentation + name + "/");

        String childIndentation = indentation + "  ";
        for (FileSystemComponent component : components) {
            component.display(childIndentation);
        }
    }

    @Override
    public void add(FileSystemComponent component) {
        components.add(component);
    }

    @Override
    public void remove(FileSystemComponent component) {
        components.remove(component);
    }
}
