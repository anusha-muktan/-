package VendMachine;

import java.util.Map;
import java.util.Scanner;

public class AdminService {

	private static final String ADMIN_CODE = "0000";
	private ProductDAO productDAO = new ProductDAO();
	private MoneyDAO moneyDAO = new MoneyDAO();
	
	public boolean login(Scanner sc) {
		
		System.out.print("管理者コードを入力 >> ");
		
		String code = sc.nextLine();
		
		return ADMIN_CODE.equals(code);
	}
	
	public void showProducts(Map<String, Product> products,Scanner sc) {
		
		System.out.println();
		System.out.println("―――――商品在庫――――――");
		
		for(String key : products.keySet()) {
			
			Product p = products.get(key);
			
			System.out.printf("%s. %s | %d円 |在庫:%d|%n", key, p.getName(), p.getPrice(), p.getStock());
		}
		
		System.out.print("\nEnterキーで管理者メニューへ >> ");
		
		sc.nextLine();
	}
	
	public void showMoney(Map<Integer, Money> moneyMap,Scanner sc) {
		
		System.out.println();
		System.out.println("--- 釣銭用金銭残数 ---");
		
		for(Money money : moneyMap.values()) {
			
			System.out.printf("%d円 : %d枚%n", money.getValue(), money.getCount());
		}
		
		System.out.print("\nEnterキーで管理者メニューへ >> ");
		
		sc.nextLine();
	}
	
	public void showSales(int sales, Scanner sc) {
		
		System.out.println("現在の売上金額 : " + sales + "円");
		System.out.print("\nEnterキーで管理者メニューへ >> ");
		
		sc.nextLine();
	}
	public void replenishProduct(
			Scanner sc,
			Map<String, Product> products) {
		try {
			
			System.out.print("補充する商品を選択してください >> ");
			
			String id = sc.nextLine().trim().toUpperCase();
			
			Product product = products.get(id);
			
			if(product == null) {
				System.out.println("一致する商品がありません。");
				return;
			}
			
			System.out.print("補充する数を入力してください >> ");
			
			String value = sc.nextLine().trim();
			
			int amount;
			
			try {
				amount = Integer.parseInt(value);
				
			} catch(Exception e) {
				System.out.println("不正な値です。");
				return;
			}
			
			product.setStock(product.getStock() + amount);
			
			productDAO.updateStock(product);
			
			System.out.println(product.getName() + "を" + amount + "本補充しました。");
			
		} catch(Exception e) {
			
			System.out.println("補充処理に失敗しました。");
		}
	    
	}
	
	private int getMoneyValue(String id) {
		
		switch(id) {
		
		case "1":
			return 10;
			
		case "2":
			return 50;
			
		case "3":
			return 100;
			
		case "4":
			return 500;
			
		case "5":
			return 1000;
			
		default:
			return -1;
		}
	}
	
	public void replenishMoney(
			Scanner sc,
			Map<Integer, Money> moneyMap) {
		
		try {
			
			System.out.print("補充する金種を選択してください >> ");
			
			String id = sc.nextLine().trim();
			
			int value = getMoneyValue(id);
			
			if(value == -1) {
				
				System.out.println("一致する金種がありません。");
				
				return;
			}
			
			Money money = moneyMap.get(value);
			
			System.out.print("補充する枚数を入力してください >> ");
			
			String amountStr = sc.nextLine();
			
			int amount;
			
			try {
				
				amount = Integer.parseInt(amountStr);
				
			} catch(Exception e) {
				
				System.out.println("不正な値です。");
				
				return;
			}
			
			money.setCount(money.getCount() + amount);
			
			moneyDAO.updateMoney(money);
			
			System.out.println(value + "円を" + amount + "枚補充しました。");
			
		} catch(Exception e) {
			
			System.out.println("補充処理に失敗しました。");
		}
	}
}