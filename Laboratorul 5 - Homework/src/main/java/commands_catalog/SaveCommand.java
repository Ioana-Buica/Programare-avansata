package commands_catalog;

import catalog_item.Catalog;
import custom_exceptions.InvalidCatalogList;
import custom_exceptions.InvalidCatalogName;

import com.fasterxml.jackson.databind.ObjectMapper;
import custom_exceptions.InvalidPath;

import java.io.File;
import java.io.IOException;

public abstract class SaveCommand {
    public static void save(Catalog catalog, String path)
            throws InvalidPath {
        if(catalog.name == null) throw new InvalidCatalogName();
        if(catalog.items.size() == 0) throw new InvalidCatalogList();

        ObjectMapper objectMapper = new ObjectMapper();
        try {
            objectMapper.writeValue(
                    new File(path),
                    catalog);
        } catch (IOException e) {
            throw new InvalidPath(e, path);
        }
    }
}
