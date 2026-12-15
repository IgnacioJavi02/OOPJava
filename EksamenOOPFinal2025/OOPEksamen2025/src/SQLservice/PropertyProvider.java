package SQLservice;
// Kandidatnr:376
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertyProvider {
    public static final Properties PROPS;

    static {
        PROPS = new Properties();
        try {
            PROPS.load(new FileInputStream("application.properties"));
            System.out.println("Properties lastet inn med suksess");
            System.out.println("  ");
        } catch (IOException e) {
            System.out.println("Kunne ikke laste inn application.properties: " + e.getMessage());
            throw new RuntimeException("Feilet med å laste properties", e);
        }
    }
}
