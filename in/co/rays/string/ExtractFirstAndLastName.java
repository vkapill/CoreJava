package in.co.rays.string;

public class ExtractFirstAndLastName {

    public static void main(String[] args) {

        String name = "Kapil Vishwakarma";

        int index = name.indexOf(" ");

        String firstName = name.substring(0, index);

        String lastName = name.substring(index + 1);

        System.out.println("First Name: " + firstName);

        System.out.println("Last Name: " + lastName);
    }
}