package commands_catalog;

import catalog_item.Catalog;
import catalog_item.Item;
import custom_exceptions.*;

public abstract class AddCommand {
    public static void add(Catalog catalog,Item item)
    {
        if(catalog.name == null) throw new InvalidCatalogName();

        if(item.getId() == null) throw new InvalidItemId();
        if(item.getLocation() == null) throw new InvalidItemLocation();
        if(item.getTitle() == null) throw new InvalidItemTitle();

        catalog.add(item);
    }
}
