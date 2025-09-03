package filesystem;

import java.util.ArrayList;
import java.util.List;

// Compuesto
class Folder implements FileSystemComponent
{
    private String name;
    private List<FileSystemComponent> children = new ArrayList<>();

    public Folder(String name) {
        this.name = name;
    }

    public void add(FileSystemComponent component) {
        children.add(component);
    }

    public void remove(FileSystemComponent component) {
        children.remove(component);
    }

    @Override
    public void showDetails() {
        System.out.println("Carpeta: " + name);
        for (FileSystemComponent component : children) {
            component.showDetails();
        }
    }
}