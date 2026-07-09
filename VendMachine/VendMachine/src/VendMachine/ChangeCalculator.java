package VendMachine;

import java.util.Map;
import java.util.TreeMap;

public class ChangeCalculator{
	
	public static Map<Integer,Integer> calculate(int amount, Map<Integer,Integer> moneyStock){
		Map<Integer,Integer> result = new TreeMap<>((a,b) -> b-a);
		
		int remain = amount;
		
		for(Integer value : result.keySet()) {
			int stock = moneyStock.get(value);
			
			int use = Math.min(remain / value, stock);
			
			
			if(use > 0) {
				result.put(value, use);
				remain -= value * use;
			}
		}
		
		if(remain > 0) {
			return null;
		}
		
		return result;
	}
}
