package VendMachine;

import java.util.Map;

public class VendingService {

    public static final int MAX_MONEY = 1990;

    private int currentAmount = 0;
    private int totalSales = 0;
    private String message = "";

    public int getCurrentAmount() {
        return currentAmount;
    }

    public int getTotalSales() {
        return totalSales;
    }

    public String getMessage() {
        return message;
    }

    public void clearMessage() {
        message = "";
    }

    public void insertMoney(int value) {

        if(currentAmount + value > MAX_MONEY) {
            message = "投入金額の上限を超えています";
            return;
        }

        currentAmount += value;

        message = value + "円が投入されました";
    }

    public boolean buyProduct(
            Product product,
            Map<Integer, Money> moneyMap) {

        if(product.getStock() <= 0) {
            message = "商品は売り切れです";
            return false;
        }

        if(currentAmount < product.getPrice()) {
            message = "投入金額が不足しています。";
            return false;
        }

        int change =
                currentAmount - product.getPrice();

        product.setStock(
                product.getStock() - 1);

        totalSales += product.getPrice();

        currentAmount = 0;

        message =
                product.getName()
                + "の購入ありがとうございました。お釣りは"
                + change
                + "円です。";

        return true;
    }

    public String refund() {

        if(currentAmount <= 0) {
            return "";
        }

        String result =
                currentAmount + "円返却します。";

        currentAmount = 0;

        return result;
    }
}