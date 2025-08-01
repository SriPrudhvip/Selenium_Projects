package t04_FileReading_seperateClasses;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class C11_FileReader {
    public static String getProperty(String key) {
        try{
            FileInputStream fis = new FileInputStream("testdata/config.properties");
            Properties p = new Properties();
            p.load(fis);
            return p.getProperty(key);
        }
        catch(IOException e){
            throw new RuntimeException(e);
        }
    }
}
