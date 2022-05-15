package svg;

import commands.Send;
import database.Database;
import org.apache.batik.dom.GenericDOMImplementation;
import org.apache.batik.svggen.SVGGraphics2D;
import org.w3c.dom.DOMImplementation;
import org.w3c.dom.Document;

import java.awt.*;
import java.awt.font.GlyphVector;
import java.io.*;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class Draw {

    private static List<String> getUsers() throws SQLException {
        Connection con = Database.getConnection();

        List<String> nameList = new ArrayList<String>();

        try (Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(
                     "select name from game where id > 0")) {

            while(rs.next()) {
                nameList.add(rs.getString(1));
            }
            return nameList;
        }
    }

    private static List<String> searchFriends(String name) throws SQLException {
        Connection con = Database.getConnection();

        List<String> nameList = new ArrayList<String>();

        try (Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(
                     "select fromname from friends where toname ='" + name + "'")) {

            while(rs.next()) {
                nameList.add(rs.getString(1));
            }
            return nameList;
        }
    }

    public static void drawSVG() throws IOException {

        // Get a DOMImplementation.
        DOMImplementation domImpl = GenericDOMImplementation.getDOMImplementation();

        // Create an instance of org.w3c.dom.Document.
        String svgNS = "http://www.w3.org/2000/svg";
        Document document = domImpl.createDocument(svgNS, "svg", null);

        // Create an instance of the SVG Generator.
        SVGGraphics2D g = new SVGGraphics2D(document);

        List<String> users = new ArrayList<>();
        try {
            users = getUsers();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        int indexOneX = 1;
        int indexOneY = 1;

        // draw the circles
        // one circle for each user
        for (String user : users) {

            g.setColor(Color.BLUE);
            g.drawOval(indexOneX * 200, indexOneY * 200, 50, 50);

            g.setColor(Color.black);
            g.drawString(user, indexOneX * 200 + 25 , indexOneY * 200 + 25);

            if(indexOneX == 2){
                indexOneY++;
                indexOneX = 0;
            }

            indexOneX++;
        }

        indexOneX = 1;
        indexOneY = 1;
        g.setColor(Color.GREEN);

        for (String user : users) {

            // find the friends for each player
            List<String> friends = new ArrayList<>();
            try {
                friends = searchFriends(user);
            } catch (SQLException e) {
                e.printStackTrace();
            }

            // find the friend's circle position
            // draw a line between them
            for (String friend : friends){
                for (int index = 0; index < users.size(); index ++){

                    if(users.get(index).equals(friend)){

                        int poz = index + 1;
                        int x,y = index + 1;
                        if(poz % 2 == 1){
                            y++;
                            x = 1;
                        }
                        else x = 2;

                            g.drawLine(indexOneX * 200 + 20, indexOneY * 200 + 20,
                                    x * 200 + 20,y / 2 * 200 + 20);
                    }
                }
            }

            if(indexOneX == 2){
                indexOneY++;
                indexOneX = 0;
            }

            indexOneX++;
        }

        // we want to use CSS style attributes
        boolean useCSS = true;

        // Finally, stream out SVG to the standard output using
        // UTF-8 encoding.
        Writer out = new OutputStreamWriter(new FileOutputStream(new File("C:\\Users\\Io\\Desktop\\scoala\\Prog. avansata\\file.svg")), "UTF-8");

        g.stream(out, useCSS);
    }
}
