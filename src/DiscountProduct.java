import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DiscountProduct extends Product {
    private  String productName;
    private int productCost;
    private int discount;
    private LocalDate discountDate;
    private String[] discountProductArray;
    private String discountProductEntered;
    List<DiscountProduct> discountProductList = new ArrayList<>();
    List<Product> prodList = new ArrayList<>();

    public DiscountProduct(boolean isDiscount) {
        //super(this);
        if(isDiscount == true) {
            Scanner scanner = new Scanner(System.in);
            System.out.println("Введите данные для скидки по шаблону \"наименование_товара = скидка в процентах = дата окончания скидки\"\nПример: Хлеб = 10 = 2025-08-20; Молоко = 50 = 2025-08-15");
            discountProductEntered = scanner.nextLine();
            String delimiter = "; ";
            discountProductArray = discountProductEntered.split(delimiter);

            for (int i = 0; i < discountProductArray.length; i++) {
                String[] parts = discountProductArray[i].split(" = ");

                if (parts.length == 3) {
                    String firstPart = parts[0];
                    String secondPart = parts[1];
                    String thirdPart = parts[2];

                    try {
                        if (firstPart.isBlank() || firstPart.isEmpty()) {
                            System.err.println("Не введено наименование товара! Товар будет исключён из списка акционных товаров.");
                            productName = "";
                            discount = 0;
                        } else {
                            productName = firstPart;
                        }
                    } catch (NumberFormatException e) {
                        System.err.println("Ошибка!");
                    }

                    try {
                        int number = Integer.parseInt(secondPart);
                        if (number < 0) {
                            System.err.println("Скидка не может быть отрицательной!" + number + " Товар " + productName + " исключён из списка акционных товаров.");
                            discount = 0;
                        } else {
                            productCost = getCostWithoutDiscount(productName) - (int) (getCostWithoutDiscount(productName) * discount / 100);
                            // System.out.println("firstPart = " + firstPart + " getCostWithoutDiscount(firstPart) = " + getCostWithoutDiscount(firstPart) + " productCost = " + productCost + " productName = " + productName);
                            discount = Integer.parseInt(secondPart);
                        }
                    } catch (NumberFormatException e) {
                        System.err.println("Введено не число!");
                    }

                    try {
                        if (thirdPart.isBlank() || thirdPart.isEmpty()) {
                            System.err.println("Не введена дата окончания акции! Товар будет исключён из списка акционных товаров.");
                            discountDate = LocalDate.parse("1900-01-01");
                        } else {
                            if(LocalDate.parse(thirdPart).isBefore(LocalDate.now())){
                                System.err.println("Срок действия акции для товара " + firstPart.toLowerCase() + " истёк! Товар будет исключён из списка акционных товаров.");
                                productName = "";
                                discountDate = LocalDate.parse("1900-01-01");
                            }else {
                                discountDate = LocalDate.parse(thirdPart);
                            }

                        }
                    } catch (NumberFormatException e) {
                        System.err.println("Неверный ввод даты!");
                    }

                    if (productName.isBlank() || productName.isEmpty() || (discount == 0) || (discountDate.equals("1900-01-01"))) {
                        //System.err.println("Ошибка в заведении продукта!");
                    } else {
                        //System.err.println("///Добавление в список!");
                        discountProductList.add(new DiscountProduct(productName, discount, discountDate, productCost));
                    }
                } else {
                    System.err.println("Ошибка в заведении акционных товаров!");
                }
            }
        }

    }

    public DiscountProduct(String productName, int discount, LocalDate discountDate) {
        this.productName = productName;
        this.discount = discount;
        this.discountDate = discountDate;
    }

    public DiscountProduct(String productName, int discount, LocalDate discountDate, int productCost) {
        this.productName = productName;
        this.discount = discount;
        this.discountDate = discountDate;
        this.productCost = productCost;
    }

    public DiscountProduct() {

    }

    public String toString() {
        String str="";
        for (DiscountProduct prod : discountProductList) {
            System.out.println("Акционный товар: " + prod.getProductName() + ", скидка " + prod.getDiscount() + " рублей до " + prod.getDiscountDate() + ".");

        }
        return str;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName){
        this.productName = productName;
    }

    public int getDiscount(){
        return discount;
    }
    public void setDiscount(int discount){
        this.discount = discount;
    }

    public LocalDate getDiscountDate() {
        return discountDate;
    }

    public void setDiscountDate(LocalDate discountDate){
        this.discountDate = discountDate;
    }

    public int getProductCost(){
        return productCost;
    }
    public void setProductCost(int productCost){
        this.productCost = productCost;
    }

    public int getCostWithoutDiscount(String prodName){
        int productCost = 0;
        //  Product prod1 = new Product();
        // System.out.println(" prod - " + super.getProductName() + " cost = " + prod1.getProductCost());
        for (Product prod : productList) {
            //System.out.println("Товар: " + prod.getProductName() + ", стоимость " + prod.getProductCost() + " рублей.");
            System.out.println(" prod.getProductName(): " + prod.getProductName());
            if(prod.getProductName().equals(prodName)){
                productCost = prod.getProductCost();
            }

        }
        return productCost;
    }
}
