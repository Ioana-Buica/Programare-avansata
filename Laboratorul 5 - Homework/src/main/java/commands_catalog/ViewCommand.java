package commands_catalog;

import catalog_item.Catalog;

import java.awt.*;
import java.io.File;
import java.io.IOException;

public abstract class ViewCommand {
    public static void view(String path)
            throws IOException {
        File file = new File(path);
        Desktop desktop = Desktop.getDesktop();
        desktop.open(file);
    }
}
