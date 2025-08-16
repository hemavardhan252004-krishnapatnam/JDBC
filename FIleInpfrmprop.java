import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class FIleInpfrmprop {
    public static void main(String[] args)throws FileNotFoundException{
        FileInputStream fifp=new FileInputStream("C:\\Users\\HEMA VARDHAN\\OneDrive\\Desktop\\Jdbc2\\jdbcpart\\jdbc\\src\\Mysqllib\\application.properties");
        Properties prp=new Properties();
        try {
            prp.load(fifp);
        } catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println("url is :: "+prp.getProperty("url"));
        System.out.println("username is :: "+prp.getProperty("username"));
        System.out.println("password is :: "+prp.getProperty("password"));
        
    }
}
