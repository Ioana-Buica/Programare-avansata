package commands_catalog;

import catalog_item.Catalog;
import com.fasterxml.jackson.databind.ObjectMapper;
import custom_exceptions.InvalidCatalogException;

import java.io.File;
import java.io.IOException;

public abstract class LoadCommand {
    public static Catalog load(String path)
            throws InvalidCatalogException {
        ObjectMapper objectMapper = new ObjectMapper();
        Catalog catalog = new Catalog();
        try {
            catalog = objectMapper.readValue(
                    new File(path),
                    Catalog.class);
        } catch (IOException e) {
            throw new InvalidCatalogException(e);
        }
        return catalog;
    }
}
