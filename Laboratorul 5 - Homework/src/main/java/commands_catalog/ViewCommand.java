package commands_catalog;

import custom_exceptions.InvalidCatalogException;

import java.awt.*;
import java.io.File;
import java.io.IOException;

public abstract class ViewCommand {
    public static void view(String path)
            throws InvalidCatalogException {
        File file = new File(path);
        Desktop desktop = Desktop.getDesktop();
        try {
            desktop.open(file);
        } catch (IOException e) {
            throw new InvalidCatalogException(e);
        }
    }
}
