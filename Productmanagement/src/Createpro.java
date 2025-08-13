import java.sql.*;
public class Createpro {
	
	public void create()  throws Exception{
		String url = "jdbc:mysql://127.0.0.1:3306/sample";
		String username = "root";
		String password = "0211";
		String Query = "insert into hosp values(?,?)";
		Connection con = DriverManager.getConnection(url, username, password);
		PreparedStatement pst = con.prepareStatement(Query);
		pst.setInt(1, 102);
		pst.setString(2, "shree hospital");
		pst.executeUpdate();
		con.close();
	}
	
public static void main(String[] args) throws Exception {
	Createpro obj = new Createpro();
	obj.create();
}
}
