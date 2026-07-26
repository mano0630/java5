public class logically {

    public static void main(String[] args) {

        boolean isstudent = true;
        boolean hasid = false;

        System.out.println("and: " + (isstudent && hasid));
        System.out.println("or: " + (isstudent || hasid));
        System.out.println("Not: " + (!isstudent));
        System.out.println("Not: " + (!hasid));
    }
}