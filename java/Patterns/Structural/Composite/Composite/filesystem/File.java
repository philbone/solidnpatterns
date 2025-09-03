package filesystem;

class File implements FileSystemComponent
{
    private String name;

    public File(String _name) {
        this.name = _name;
    }

    @Override
    public void showDetails() {
        System.out.println("- Archivo: " + name);
    }
}
