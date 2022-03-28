package commands_catalog;

import catalog_item.Catalog;

public abstract class ToStringCommand {
    public static void toString(Catalog catalog)
    {
        System.out.println(catalog);
    }
}
