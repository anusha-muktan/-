package VendMachine;

import java.util.Map;
import java.util.Scanner;

public class VendingMachine {

    public static void main(String[] args) throws Exception {

        ProductDAO productDAO = new ProductDAO();
        MoneyDAO moneyDAO = new MoneyDAO();

        Map<String, Product> products = productDAO.loadProducts();
        Map<Integer, Money> moneyMap = moneyDAO.loadMoney();

        VendingService service = new VendingService();

        Scanner sc = new Scanner(System.in);

        while (true) {

            clearScreen();
            displayMain(products, service);

            System.out.print("入力してください >> ");
            String input = sc.nextLine().trim().toUpperCase();

            switch (input) {

            case "1":
                service.insertMoney(10);
                pause(sc);
                break;

            case "2":
                service.insertMoney(50);
                pause(sc);
                break;

            case "3":
                service.insertMoney(100);
                pause(sc);
                break;

            case "4":
                service.insertMoney(500);
                pause(sc);
                break;

            case "5":
                service.insertMoney(1000);
                pause(sc);
                break;

            case "A":
            case "B":
            case "C":
            case "D":
            case "E":

                if (service.getCurrentAmount() <= 0) {
                    System.out.println();
                    System.out.println("先にお金を投入してください。");
                    pause(sc);
                    break;
                }

                Product p = products.get(input);

                if (p == null) {
                    System.out.println();
                    System.out.println("存在しない商品です。");
                    pause(sc);
                    break;
                }

                boolean result = service.buyProduct(p, moneyMap);

                if (result) {
                    productDAO.updateStock(p);
                }

                pause(sc);
                break;

            case "9":

                String refund = service.refund();

                System.out.println();

                if (!refund.isEmpty()) {
                    System.out.println(refund);
                } else {
                    System.out.println("返金するお金はありません。");
                }

                System.out.println("ご利用ありがとうございました。");

                sc.close();
                Thread.sleep(2000);
                System.exit(0);
                break;

            case "0":

                openAdminMenu(sc, products, moneyMap, service);
                break;

            default:

                System.out.println();
                System.out.println("正しい番号または商品コードを入力してください。");
                pause(sc);
                break;
            }
        }
    }

    private static void displayMain(
            Map<String, Product> products,
            VendingService service) {

        System.out.println("┌──────────────────────────────┐");
        System.out.println("│          自動販売機           │");
        System.out.println("└──────────────────────────────┘");
        System.out.println();

        System.out.println("現在の投入金額 : " + service.getCurrentAmount() + "円");

        if (!service.getMessage().isEmpty()) {
            System.out.println("メッセージ     : " + service.getMessage());
        }

        service.clearMessage();

        System.out.println();
        System.out.println("========== 商品一覧 ==========");

        for (String key : products.keySet()) {

            Product p = products.get(key);

            String status;

            if (p.getStock() <= 0) {
                status = "売り切れ";
            } else if (service.getCurrentAmount() >= p.getPrice()) {
                status = "購入できます";
            } else {
                status = "購入不可";
            }

            System.out.printf(
                    "%s : %-8s  %4d円  在庫:%2d  [%s]%n",
                    key,
                    p.getName(),
                    p.getPrice(),
                    p.getStock(),
                    status
            );
        }

        System.out.println("==============================");
        System.out.println();

        if (service.getCurrentAmount() <= 0) {

            System.out.println("まずお金を投入してください。");
            System.out.println();

            System.out.println("【お金を入れる】");
            System.out.println("1 : 10円");
            System.out.println("2 : 50円");
            System.out.println("3 : 100円");
            System.out.println("4 : 500円");
            System.out.println("5 : 1000円");

        } else {

            System.out.println("商品を選ぶ、または追加でお金を投入してください。");
            System.out.println();

            System.out.println("【商品を買う】");
            System.out.println("A / B / C / D / E");
            System.out.println();

            System.out.println("【追加でお金を入れる】");
            System.out.println("1 : 10円   2 : 50円   3 : 100円   4 : 500円   5 : 1000円");
        }

        System.out.println();
        System.out.println("【その他】");
        System.out.println("9 : 返金して終了");
        System.out.println("0 : 管理者メニュー");
        System.out.println();
    }

    private static void openAdminMenu(
            Scanner sc,
            Map<String, Product> products,
            Map<Integer, Money> moneyMap,
            VendingService service) {

        AdminService admin = new AdminService();

        clearScreen();

        if (!admin.login(sc)) {
            System.out.println();
            System.out.println("管理者コードが違います。");
            pause(sc);
            return;
        }

        while (true) {

            clearScreen();

            System.out.println("┌──────────────────────────────┐");
            System.out.println("│        管理者メニュー         │");
            System.out.println("└──────────────────────────────┘");
            System.out.println();

            System.out.println("1 : 商品の在庫を補充");
            System.out.println("2 : 釣銭用のお金を補充");
            System.out.println("3 : 商品一覧を確認");
            System.out.println("4 : 釣銭在庫を表示");
            System.out.println("5 : 売上を確認");
            System.out.println("0 : 通常メニューに戻る");
            System.out.println();

            System.out.print("入力してください >> ");

            String input = sc.nextLine().trim();

            switch (input) {

            case "1":
                admin.replenishProduct(sc, products);
                pause(sc);
                break;

            case "2":
                admin.replenishMoney(sc, moneyMap);
                pause(sc);
                break;

            case "3":
                admin.showProducts(products, sc);
                break;

            case "4":
                admin.showMoney(moneyMap, sc);
                break;

            case "5":
                admin.showSales(service.getTotalSales(), sc);
                break;

            case "0":
                return;

            default:
                System.out.println();
                System.out.println("正しい番号を入力してください。");
                pause(sc);
                break;
            }
        }
    }

    private static void pause(Scanner sc) {
        System.out.println();
        System.out.print("Enterキーで続行 >> ");
        sc.nextLine();
    }

    private static void clearScreen() {
        for (int i = 0; i < 30; i++) {
            System.out.println();
        }
    }
}