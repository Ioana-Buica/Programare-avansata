package commands_catalog;

import catalog_item.Catalog;
import custom_exceptions.InvalidCatalogList;
import custom_exceptions.InvalidCatalogName;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;

public abstract class SaveCommand {
    public static void save(Catalog catalog, String path)
            throws IOException {
        if(catalog.name == null) throw new InvalidCatalogName();
        if(catalog.items.size() == 0) throw new InvalidCatalogList();

        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.writeValue(
                new File(path),
                catalog);
    }
}
