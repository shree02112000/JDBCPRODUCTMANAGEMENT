import java.sql.*;

public class Getpro {
	public void get()  throws Exception{
		String url = "jdbc:mysql://127.0.0.1:3306/sample";
		String username = "root";
		String password = "0211";
		String Query = "select * from hosp";
		Connection con = DriverManager.getConnection(url, username, password);
		Statement st = con.createStatement();
		ResultSet rs = st.executeQuery(Query);
		while(rs.next()) {
			System.out.println("Hospital id : " + rs.getInt(1));
			System.out.println("Hospital name : "+ rs.getString(2));
		}
		con.close();
	}
	
public static void main(String[] args) throws Exception {
	Getpro obj = new Getpro();
	obj.get();;
}
}
