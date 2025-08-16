import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        String[] products = {"Хлеб", "Молоко", "Яблоки"};
        int[] prices = {100, 200, 300};
        int[] quantities = new int[products.length];

        productsAndGoods(products, prices);

        infFromTheConsol(quantities);

        showCart(products, prices, quantities);

    }

    private static void showCart(String[] products, int[] prices, int[] quantities) {
        System.out.println("Корзина:");
        int total = 0;
        for (int i = 0; i < products.length; i++) {
            if(quantities[i] > 0) {
                int currentPrice = quantities[i] * prices[i];
                total += currentPrice;
                System.out.printf("%s %d шт %d руб/шт %d руб в сумме\n",
                        products[i],
                        quantities[i],
                        prices[i],
                        currentPrice);
            }
            
        }
        System.out.printf("Итог: " + total + " руб " );
    }


    private static void infFromTheConsol(int[] quantities) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("Введите товар и количество или введите 'end'");
            String meaning = sc.nextLine();
            if ("end".equals(meaning)) {
                break;
            }
            String[] positionAndCounter = meaning.split(" ");
            int position = Integer.parseInt(positionAndCounter[0]) - 1;
            int counter = Integer.parseInt(positionAndCounter[1]);
            quantities[position] += counter;
        }
    }

        private static void productsAndGoods (String[]products,int[] prices){
            for (int i = 0; i < products.length; i++) {
                System.out.printf("%d %s %d руб/шт.\n", i + 1, products[i], prices[i]);
            }

        }
    }
