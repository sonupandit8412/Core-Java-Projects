package properties_map_collection;
import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;
public class PropertiesDemo2 {

	public static void main(String[] args) throws Exception {
		Properties p=new Properties();
		FileInputStream fis=new FileInputStream("Db.Properties");
        p.load(fis);
        String url=p.getProperty("URL");
        String user=p.getProperty("user");
        String pwd=p.getProperty("pwd");
        Connection con=DriverManager.getConnection(url,user,pwd);
	}

}
