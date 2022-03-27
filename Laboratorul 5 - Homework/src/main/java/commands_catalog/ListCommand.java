package commands_catalog;

import catalog_item.Catalog;
import catalog_item.Item;
import custom_exceptions.InvalidCatalogList;

public abstract class ListCommand {
    public static void list(Catalog catalog)
    {
        if(catalog.items.size() == 0) throw new InvalidCatalogList();
        for(Item item : catalog.items){
            System.out.println(item);
        }
    }
}
