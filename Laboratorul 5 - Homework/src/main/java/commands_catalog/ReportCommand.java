package commands_catalog;

import catalog_item.Catalog;

import custom_exceptions.InvalidCatalogList;
import custom_exceptions.InvalidCatalogName;
import custom_exceptions.InvalidTemplate;

import custom_exceptions.InvalidTemplatePath;
import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;

import java.io.*;

public abstract class ReportCommand {
    public static void report(Catalog catalog)
            throws InvalidTemplate, InvalidTemplatePath {
        Configuration configuration = new Configuration();

        configuration.setClassForTemplateLoading(ReportCommand.class,"/templates");
        Template template = null;
        try {
            template = configuration.getTemplate("catalog.ftl");
        } catch (IOException e) {
            throw new InvalidTemplatePath(e);
        }

        Writer writer = new OutputStreamWriter(System.out);

        try {
            try {
                template.process(catalog, writer);
            } catch (IOException e) {
                throw new InvalidTemplatePath(e);
            }
        } catch (TemplateException e) {
            throw new InvalidTemplate(e);
        }
    }
}
