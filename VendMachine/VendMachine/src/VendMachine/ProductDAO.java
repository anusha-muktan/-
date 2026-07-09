package VendMachine;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.LinkedHashMap;
import java.util.Map;

public class ProductDAO{
	private static final String[] IDS = {"A","B","C","D","E"};
	public Map<String, Product> loadProducts() throws Exception{
		Map<String, Product> products = new LinkedHashMap<>();
	
		Connection conn = DBtest.getConnection();
		String sql = "SELECT * FROM 商品";
		PreparedStatement ps = conn.prepareStatement(sql);
	
		ResultSet rs = ps.executeQuery();
	
		int index = 0;
	
		while(rs.next()) {
			Product p = new Product(IDS[index],
					rs.getString("商品名"),
					rs.getInt("値段"),
					rs.getInt("在庫"));
			products.put(IDS[index], p);
			index++;
		}
		
		conn.close();
		return products;
	}
	
	public void updateStock(Product product) throws Exception{
		Connection conn = DBtest.getConnection();
		String sql = "UPDATE 商品 SET 在庫=? WHERE 商品名=?";
		
		PreparedStatement ps = conn.prepareStatement(sql);
		
		ps.setInt(1, product.getStock());
		ps.setString(2, product.getName());
		
		ps.executeUpdate();
		
		conn.close();
	}
}