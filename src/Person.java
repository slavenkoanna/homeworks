import java.util.*;

public class Person {

    private  String personName;
    private int personMoneyCount;
    private String[] personArray;
    private String personEntered;
    public List<Person> personList = new ArrayList<>();

    public Person() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите покупателя и количество его денег. Пример: Павел Андреевич = 10000; Анна Петровна = 2000; Борис = 10");
        personEntered = scanner.nextLine();
        String delimiter = "; ";
        personArray = personEntered.split(delimiter);
        flkPerson(personArray);



    }

    public Person(String personName, int personMoneyCount) {
        this.personName = personName;
        this.personMoneyCount = personMoneyCount;
    }

    public List<Person> flkPerson(String[] personArray){
        this.personArray = personArray;
        for (int i = 0; i < personArray.length; i++) {
            String[] parts = personArray[i].split(" = ");

            if (parts.length == 2) {
                String firstPart = parts[0];
                String secondPart = parts[1];

                try {
                    if (firstPart.isBlank() || firstPart.isEmpty()) {
                        System.err.println("Не введено имя покупателя!" + firstPart);
                    }
                    personName = firstPart;
                } catch (NumberFormatException e) {
                    System.err.println("Ошибка!");
                }

                try {
                    int number = Integer.parseInt(secondPart);
                    personMoneyCount = number;
                    if (number < 0) {
                        System.err.println("Деньги не могут быть отрицательными! " + number + " рублей. Баланс покупателя изменён на 0 рублей.");
                        personMoneyCount = 0;

                    }
                } catch (NumberFormatException e) {
                    System.err.println("Ведено не число!");
                }


                personList.add(new Person(personName,personMoneyCount));

            }else if(parts.length == 1){
                try {
                    //System.out.println("!!! +" + parts[0].toString().replaceAll(" ","").trim() + "!!!");
                    if (parts[0].toString().replaceAll(" ","").trim().startsWith("=")) {
                        System.err.println("Не введен покупатель!" );
                        //personMoneyCount = Integer.parseInt(parts[0]);
                        personName = "";

                    }else{
                        System.err.println("Не введен баланс покупателя " + parts[0] + ". Баланс покупателя изменён на 0 рублей.");
                        personMoneyCount = 0;
                        personName = parts[0];
                    }

                } catch (NumberFormatException e) {
                    System.err.println("Ошибка!");
                }
                if(personName.isBlank() || personName.isEmpty()){
                    // System.err.println("Ошибка в заведении продукта!");
                }else {
                    personList.add(new Person(personName, personMoneyCount));
                }
            } else {
                System.err.println("Строка не содержит разделитель или содержит более одного разделителя.");
            }
        }
        return personList;
    }

    public String getPersonName() {
        return personName;
    }
    public int getPersonMoneyCount() {
        return personMoneyCount;
    }

    public String toString() {
        String str="";
        for (Person pers : personList) {
            System.out.println("Покупатель: " + pers.getPersonName() + ", на его счету " + pers.getPersonMoneyCount() + " рублей.");

        }
        return str;
    }

    public String getPersonArray(){
        String str="";
        for(int i =0; i<personArray.length;i++){
            str = str + personArray[i] + ";";
        };
        return str;
    }

    public List<Person> getPersonList(){
        return personList;
    }

    public void setPersonList(){
        this.personList = personList;
    }

    public static int hashCode(String o) {
        return o != null ? o.hashCode() : 0;
    }

    public static boolean equals(String a, String b) {
        return (a == b) || (a != null && a.equals(b));
    }

}
