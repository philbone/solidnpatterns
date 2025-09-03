package filesystem;

public abstract class CompositeDemo
{
    public static void main() {
        // Crear archivos
        File file1 = new File("documento.txt");
        File file2 = new File("foto.jpg");
        File file3 = new File("presentacion.pptx");

        // Crear carpetas
        Folder folder1 = new Folder("Mis Documentos");
        Folder folder2 = new Folder("Imágenes");

        // Armar la jerarquía
        folder1.add(file1);
        folder2.add(file2);
        folder1.add(folder2); // carpeta dentro de otra
        folder1.add(file3);

        // Mostrar la estructura
        folder1.showDetails();
    }
}