package composite;

public class Main {
    private static final long MB = 1024 * 1024;

    public static void main(String[] args) {
        Directory root = new Directory("root");
        Directory docs = new Directory("docs");
        Directory fotos = new Directory("fotos");
        Directory familia = new Directory("familia");

        docs.add(new File("projeto.pdf", 2 * MB));
        docs.add(new File("relatorio.docx", 1 * MB));

        familia.add(new File("casal.jpg", 2 * MB));
        familia.add(new File("filhos.jpg", 1 * MB));

        fotos.add(new File("vacacao.jpg", 3 * MB));
        fotos.add(familia);

        root.add(docs);
        root.add(fotos);
        root.add(new File("readme.txt", MB / 2));

        root.display("");

        System.out.println();
        System.out.println("Tamanho total: " + SizeFormatter.toMegabytes(root.getSize()) + " MB");
        System.out.println("Tamanho da pasta 'docs': " + SizeFormatter.toMegabytes(docs.getSize()) + " MB");
        System.out.println("Tamanho da pasta 'familia': " + SizeFormatter.toMegabytes(familia.getSize()) + " MB");
    }
}
