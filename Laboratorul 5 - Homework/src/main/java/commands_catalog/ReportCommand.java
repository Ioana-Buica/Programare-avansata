package commands_catalog;

import catalog_item.Catalog;

import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;

import java.io.*;
import java.net.URISyntaxException;

public abstract class ReportCommand {
    public static void report(Catalog catalog)
            throws IOException, URISyntaxException, TemplateException {
        Configuration configuration = new Configuration();

        configuration.setDirectoryForTemplateLoading(new File(
               ReportCommand.class.getResource("/templates").toURI()));

        Template template = configuration.getTemplate("catalog.ftl");
        Writer writer = new OutputStreamWriter(System.out);
        template.process(catalog, writer);
    }
}
