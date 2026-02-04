import java.sql.*;

public class Crud_Operations {
	private Connection cn;
	private Statement st;

	public Crud_Operations() {

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			cn = DriverManager.getConnection("jdbc:mysql://localhost:3306/master", "scott", "tiger");
			st = cn.createStatement();
		} catch (Exception e) {
			System.out.println(e);
		}
	}

	// Displaying Records
	public void display_Records() throws Exception {
		ResultSet rs = st.executeQuery("select * from products");
		while (rs.next())
			System.out.println(rs.getInt(1) + "\t" + rs.getString(2) + "\t" + rs.getFloat(3) + "\t" + rs.getInt(4));
		rs.close();
	}

	// Inserting the records with auto filling the pcode
	public int insert_Records(String pname, float price, int quantity) throws Exception {
		ResultSet rs = st.executeQuery("select max(pcode) from products");
		rs.next();
		int pcode = rs.getInt(1) + 1;
		rs.close();
		String qry = String.format("insert into products values(%d,'%s',%f,%d)", pcode, pname, price, quantity);
		int n = st.executeUpdate(qry);
		return n;

	}

	// Deleting the Records
	public int delete_Record(int pcode) throws Exception {
		String qry = String.format("delete from products where pcode=%d", pcode);
		int n = st.executeUpdate(qry);
		return n;

	}

	// Updating Record (price)
	public int update_Records(int pcode, float price) throws Exception {
		String qry = String.format("update products set price = %f where pcode=%d", price, pcode);
		int n = st.executeUpdate(qry);
		return n;

	}

	// updating record(Quantity)
	public int update_Records(int pcode, int quantity) throws Exception {
		String qry = String.format("update products set quantity = %d where pcode=%d", quantity, pcode);
		int n = st.executeUpdate(qry);
		return n;

	}

	// updating record(price & quantity)
	public int update_Records(int pcode, float price, int quantity) throws Exception {
		String qry = String.format("update products set price = %f quantity=%d where pcode=%d", price, quantity, pcode);
		int n = st.executeUpdate(qry);
		return n;

	}

	public void close() throws Exception {
		st.close();
		cn.close();
	}

}
