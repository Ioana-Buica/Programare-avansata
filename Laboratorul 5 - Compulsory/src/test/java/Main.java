import java.io.IOException;

public class Main {

    public static void main(String[] args)
            throws IOException, InvalidCatalogException {
        Catalog catalog = new Catalog("MyRefs");

        var article = new Item("123","article1","d:/books/programming/tacp.ps");

        catalog.add(article);
        System.out.println(catalog);

        CatalogUtil.save(catalog,"D:\\JSON\\catalog.json");
        Catalog catalog1 = CatalogUtil.load("D:\\JSON\\catalog.json");
        System.out.println(catalog1);
    }
}