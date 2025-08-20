import java.util.*;

public class App {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        List<Person> person = new ArrayList<>();
        List<Product> product = new ArrayList<>();
        List<List<Product>> basket = new ArrayList<>();
        String delimiter = " "; //разделитель для покупок
        List<Person> pers = new ArrayList<>();
        List<Product> prod = new ArrayList<>();

        Person personEnter = new Person();
        System.out.println(personEnter.toString());

        Product productEnter = new Product(false);
        System.out.println(productEnter.toString());

        DiscountProduct discountProductEnter = new DiscountProduct(true);
        System.out.println(discountProductEnter.toString());


        System.out.println("Введите продукты, которые покупает клиент. Для завершения программы введите END. Пример: Павел Андреевич Хлеб");

        int arraySize = personEnter.getPersonList().size();
        String[][] basketArray = new String[arraySize][2];
        for (int i = 0; i < arraySize; i++) {
            basketArray[i][0] = personEnter.getPersonList().get(i).getPersonName();
        }


        while(scanner.hasNext()) {
            String str = "";
            int col = 1;

            String lineEntered = scanner.nextLine();
            String[] basketEntered = lineEntered.split(delimiter);


            if(lineEntered.equals("END")){
                break;
            }else{

                if (basketEntered.length == 2) {
                    if ((isEqualsePersone(personEnter, basketEntered[0]) == true) && (isEqualseProduct(productEnter, basketEntered[1]) == true)){
                        int row = getRow(personEnter, basketEntered[0]);
                        System.out.println("Покупатель "+ basketEntered[0] +" " + getEnding(basketEntered[0]) + " товар "+basketEntered[1]);
                        if(basketArray[row][1] == null) {
                            basketArray[row][1] = basketEntered[1];
                        }else{
                            basketArray[row][1] = basketArray[row][1].toString() + ", " + basketEntered[1];
                        }

                    } else {
                        System.out.println("??? а вот тут вопросы! " + basketEntered[0]);
                    }
                } else {
                    //System.out.println("Тут два пробела! " + basketEntered[0] + " " + basketEntered[1]);
                    String strCustomer = basketEntered[0].toString().trim() + " " + basketEntered[1].toString().trim();

                    if ((isEqualsePersone(personEnter, strCustomer) == true) && (isEqualseProduct(productEnter, basketEntered[2]) == true)) {
                        //  basketArray[0][0] = strCustomer;
                        int row = getRow(personEnter, strCustomer);
                        System.out.println("Покупатель "+ strCustomer + " " + getEnding(strCustomer) + " товар "+basketEntered[2]);
                        if(basketArray[row][1] == null) {
                            basketArray[row][1] =  basketEntered[2];
                        }else{
                            basketArray[row][1] = basketArray[row][1].toString() + ", " + basketEntered[2];
                        }
                    } else {
                        System.out.println("??? а вот тут вопросы! ");// + basketEntered[0].toString().trim() + " " + basketEntered[1].toString().trim());
                    }

                }

            }
        }

        System.out.println("Список покупок:");
        for(int m = 0; m<basketArray.length;m++){
            System.out.print(basketArray[m][0] + " - ");
            for(int n = 1; n<basketArray[m].length;n++){
                System.out.print(basketArray[m][n] );
            }
            System.out.println();
        }

        System.out.println("Работа программы завершена");


    }

    public static int getRow(Person person, String customer){
        int row =-1;
        for(int i = 0; i < person.getPersonList().size();i++){
            if(person.getPersonList().get(i).getPersonName().equals(customer)){
                row = i;
            }
        }
        return row;
    }

    public static boolean isEqualsePersone(Person pers,String customer){
        boolean bool;
        if(pers.getPersonArray().indexOf(customer + " = ") >=0){
            bool = true;
            // System.out.println("Покупатель  " + customer + " найден в списке.");
        }else{
            bool = false;
        }
        return bool;
    }

    public static boolean isEqualseProduct(Product prod,String product){
        boolean bool;
        if(prod.getProductArray().indexOf(product + " = ") >=0){
            bool = true;
            // System.out.println("Товар  " + product + " найден в списке.");
        }else{
            bool = false;
        }
        return bool;
    }

    public static String getEnding(String customer){
        String ends = "";
        if(customer.endsWith("а") || customer.endsWith("А")){
            ends = "купила";
        }else{
            ends = "купил";
        }
        return ends;
    }

}