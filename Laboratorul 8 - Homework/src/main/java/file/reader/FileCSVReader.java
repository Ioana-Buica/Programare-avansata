package file.reader;

import dao.CitiesDAO;
import com.opencsv.CSVReader;
import com.opencsv.CSVReaderBuilder;

import java.io.FileReader;
import java.util.List;

public class FileCSVReader {
    // add the info readed in the database
    // CSV file as a parameter
    public static void readAndInsertCapitals(String file)
    {
        try {
            // Create an object of file reader
            FileReader filereader = new FileReader(file);

            // create csvReader object and skip first Line
            CSVReader csvReader = new CSVReaderBuilder(filereader)
                    .withSkipLines(1)
                    .build();

            List<String[]> allData = csvReader.readAll();

            // save capitals info(country,name,latitude,longitude)
            // in the database
            for (String[] row : allData) {

                int columnNumber = 1;

                String name = null;
                String country = null;
                float latitude = 0;
                float longitude = 0;

                for (String cell : row) {
                    if(columnNumber == 1) {
                        country = cell;
                    }
                    if(columnNumber == 2){
                        name = cell;
                    }
                    if(columnNumber == 3){
                        latitude = Float.parseFloat(cell);
                    }
                    if(columnNumber == 4){
                        longitude = Float.parseFloat(cell);
                    }
                    columnNumber++;
                }

                var city = new CitiesDAO();

                city.create(country,name,1,latitude,longitude);
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}
