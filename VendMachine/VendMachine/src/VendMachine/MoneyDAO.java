package VendMachine;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.LinkedHashMap;
import java.util.Map;

public class MoneyDAO {
	
	public Map<Integer, Money> loadMoney()throws Exception {
		
		Map<Integer, Money> moneyMap = new LinkedHashMap<>();
		
		Connection conn = DBtest.getConnection();
		
		String sql = "SELECT * FROM お金 ORDER BY 金種";
		
		PreparedStatement ps = conn.prepareStatement(sql);
		
		ResultSet rs = ps.executeQuery();
		
		while(rs.next()) {
			
			int value = rs.getInt("金種");
			
			moneyMap.put(value, new Money(value, rs.getInt("在庫枚数")));
		}
		
		conn.close();
		
		return moneyMap;
	}
	
	public void updateMoney(Money money)throws Exception {
		
		Connection conn = DBtest.getConnection();
		
		String sql = "UPDATE お金 SET 在庫枚数=? WHERE 金種=?";
		
		PreparedStatement ps = conn.prepareStatement(sql);
		
		ps.setInt(1, money.getCount());
		ps.setInt(2, money.getValue());
		
		ps.executeUpdate();
		
		conn.close();
	}
}
