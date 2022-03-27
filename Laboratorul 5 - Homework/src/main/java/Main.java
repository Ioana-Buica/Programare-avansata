import catalog_item.Catalog;
import catalog_item.Item;
import commands_catalog.*;
import custom_exceptions.InvalidCatalogException;
import freemarker.template.TemplateException;

import java.io.IOException;
import java.net.URISyntaxException;

public class Main {

    public static void main(String[] args)
            throws IOException, InvalidCatalogException, TemplateException, URISyntaxException {
        Catalog catalog = new Catalog("MyRefs");

        var article = new Item("123","article1","d:/books/programming/tacp.ps");
        catalog.add(article);

        article = new Item("12","article2","d:/books/programming/tacp.ps");
        article.setAuthor("autor");
        article.setYear("1989");
        catalog.add(article);

        article = new Item();
        //catalog.add(article);

        System.out.println(catalog);

        Catalog emptycatalog = new Catalog("empty catalog");
        Catalog nonamecatalog = new Catalog();

        //SaveCommand.save(nonamecatalog,"D:\\JSON\\catalog.json");

        Catalog catalog1 = LoadCommand.load("D:\\JSON\\catalog.json");
        //System.out.println(catalog1);
        //ViewCommand.view("D:\\JSON\\catalog.json");
        //ListCommand.list(catalog);

        //ListCommand.list(emptycatalog);
        //ReportCommand.report(catalog);
    }
}