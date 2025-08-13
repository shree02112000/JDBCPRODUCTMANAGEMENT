import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Updatepro {
	public void update()  throws Exception{
		String url = "jdbc:mysql://127.0.0.1:3306/sample";
		String username = "root";
		String password = "0211";
		String Query = "update hosp set name = 'rk hospital' where id = 102 ";
		Connection con = DriverManager.getConnection(url, username, password);
		PreparedStatement pst = con.prepareStatement(Query);
		pst.executeUpdate();
		con.close();
	}
	
public static void main(String[] args) throws Exception {
	Updatepro obj = new Updatepro();
	obj.update();;
}
}
