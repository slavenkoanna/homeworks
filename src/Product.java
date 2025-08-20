import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Product {

    private  String productName;
    private int productCost;
    private String[] productArray;
    private String productEntered;
    List<Product> productList = new ArrayList<>();

    public Product(boolean isDiscount) {
        if (isDiscount == false) {
            Scanner scanner = new Scanner(System.in);
            System.out.println("Введите название продукта и его стоимость. Пример: Хлеб = 40; Молоко = 60; Торт = 1000; Кофе растворимый = 879; Масло = 150");
            productEntered = scanner.nextLine();
            String delimiter = "; ";
            productArray = productEntered.split(delimiter);

            for (int i = 0; i < productArray.length; i++) {
                String[] parts = productArray[i].split(" = ");

                if (parts.length == 2) {
                    String firstPart = parts[0];
                    String secondPart = parts[1];

                    try {
                        if (firstPart.isBlank() || firstPart.isEmpty()) {
                            System.err.println("Не введено наименование товара! Товар будет исключён из списка товаров.");
                            productName = "";
                        } else {
                            productName = firstPart;
                        }
                    } catch (NumberFormatException e) {
                        System.err.println("Ошибка!");
                    }

                    try {
                        if (isValidWord(firstPart)) {
                            System.err.println("Не введено наименование товара! Товар будет исключён из списка товаров.");
                            productName = "";
                        } else {
                            productName = firstPart;
                        }
                    } catch (NumberFormatException e) {
                        System.err.println("Ошибка!");
                    }

                    try {
                        int number = Integer.parseInt(secondPart);
                        if (number < 0) {
                            System.err.println("Стоимость товара не может быть отрицательной!" + number + " Товар " + productName + " исключён из списка товаров.");
                            productCost = 0;
                        } else {
                            productCost = number;
                        }
                    } catch (NumberFormatException e) {
                        System.err.println("Ведено не число!");
                    }

                    if (productName.isBlank() || productCost == 0) {
                        // System.err.println("Ошибка в заведении продукта!");
                    } else {
                        productList.add(new Product(productName, productCost));
                    }
                } else if (parts.length == 1) {
                    try {
                        if ((parts[0].toString().replaceAll(" ", "").trim().startsWith("="))) {
                            System.err.println("Не введен товар! Товар будет исключён из списка товаров.");
                            productName = "";
                        } else {
                            System.err.println("Не введена стоимость товара " + parts[0] + ". Товар будет исключён из списка товаров.");
                            productCost = 0;
                        }
                    } catch (NumberFormatException e) {
                        System.err.println("Ошибка!");
                    }
                    if (productName.isBlank() || productName.isEmpty() || productCost == 0) {
                        // System.err.println("Ошибка в заведении продукта!");
                    } else {
                        productList.add(new Product(productName, productCost));
                    }
                } else {
                    System.err.println("Строка не содержит разделитель или содержит более одного разделителя.");
                }
            }
        }else{
            System.out.println("Ввод списка ационных товаров.");
        }
    }

    public Product(String productName, int productCost) {
        this.productName = productName;
        this.productCost = productCost;
    }

    public Product() {

    }
    public String getProductName() {
        return productName;
    }
    public int getProductCost() {
        return productCost;
    }

    public String toString() {
        String str="";

        for (Product prod : productList) {
            System.out.println("Товар: " + prod.getProductName() + ", стоимость " + prod.getProductCost() + " рублей.");

        }
        return str;
    }

    public String getProductArray(){
        String str="";
        for(int i =0; i<productArray.length;i++){
            str = str + productArray[i] + ";";
        };
        return str;
    }

    public static int hashCode(String o) {
        return o != null ? o.hashCode() : 0;
    }

    public static boolean equals(String a, String b) {
        return (a == b) || (a != null && a.equals(b));
    }


    private static boolean isValidWord(String word) {
        return word.matches("[а-яА-Я]+"); // если говорим о Латинице
    }
}
