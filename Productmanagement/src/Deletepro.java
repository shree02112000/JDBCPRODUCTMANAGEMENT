import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Deletepro {
	public void delete()  throws Exception{
		String url = "jdbc:mysql://127.0.0.1:3306/sample";
		String username = "root";
		String password = "0211";
		String Query = "delete from hosp where id = 102 ";
		Connection con = DriverManager.getConnection(url, username, password);
		PreparedStatement pst = con.prepareStatement(Query);
		pst.executeUpdate();
		con.close();
	}
	
public static void main(String[] args) throws Exception {
	Deletepro obj = new Deletepro();
	obj.delete();;
}
}
