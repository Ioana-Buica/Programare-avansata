
import catalog_item.*;
import commands_catalog.*;
import custom_exceptions.*;

public class Main {

    public static void main(String[] args)
            throws InvalidCatalogException, InvalidTemplate, InvalidTemplatePath, InvalidPath {

        Catalog catalog = insertInfo();

        for (int index = 0; index < args.length; index++) {
                String command = args[index];

                validatorCommand(command);

                if (command.equals("list")) {
                    ListCommand.list(catalog);
                }
                if (command.equals("toString")) {
                    ToStringCommand.toString(catalog);
                }
                if (command.equals("report")) {
                    ReportCommand.report(catalog);
                }
                if (command.equals("view")) {
                    String path = args[++index];
                    ViewCommand.view(path);
                }
                if (command.equals("save")) {
                    String path = args[++index];
                    SaveCommand.save(catalog, path);
                    System.out.println("The catalog was saved at path '" + path + "' .");
                }
                if (command.equals("load")) {
                    String path = args[++index];
                    Catalog catalog1 = LoadCommand.load(path);
                    ToStringCommand.toString(catalog1);
                }
                if (command.equals("add")) throw new CommandAccessRestricted(command);
        }
    }
    public static Catalog insertInfo(){
        Catalog catalog = new Catalog("Catalog");

        var article = new Item("123","article1","d:/books/programming/tacp.ps");
        article.setAuthor("author1");
        article.setYear("1896");
        AddCommand.add(catalog,article);

        article = new Item("12","article2","d:/books/programming/tacp.ps");
        //article.setAuthor("autor");
        //article.setYear("1989");
        AddCommand.add(catalog,article);

        return  catalog;
    }
    public static void validatorCommand(String command){
        int validator = 0;

        if (command.equals("load")){validator++;}
        if (command.equals("save")){validator++;}
        if (command.equals("view")){validator++;}
        if (command.equals("report")){validator++;}
        if (command.equals("list")){validator++;}
        if (command.equals("toString")){validator++;}

        if(validator == 0) throw new InvalidCommand(command);
    }
}