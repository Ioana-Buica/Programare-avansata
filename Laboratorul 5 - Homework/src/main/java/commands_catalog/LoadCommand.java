package commands_catalog;

import catalog_item.Catalog;
import com.fasterxml.jackson.databind.ObjectMapper;
import custom_exceptions.InvalidCatalogException;

import java.io.File;
import java.io.IOException;

public abstract class LoadCommand {
    public static Catalog load(String path)
            throws InvalidCatalogException, IOException {
        ObjectMapper objectMapper = new ObjectMapper();
        Catalog catalog = objectMapper.readValue(
                new File(path),
                Catalog.class);
        return catalog;
    }
}
