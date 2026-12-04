import java.util.Scanner;

public class main {
    public static void main(String[] args) {

                Scanner scanner = new Scanner(System.in);

                int age;

                boolean isEmployed;
                String name;

                System.out.print("Enter yo name: ");
                name = scanner.nextLine();

                System.out.println("enter yo age: ");
                age = scanner.nextInt();

                System.out.println("do you have a job? (TRUE OR FALSE ONLY) ");
                isEmployed = scanner.nextBoolean();


                if (name.isEmpty()){
                    System.out.println("buddy enter your name");
                }
                else{
                    System.out.println("helloooo " + name);
                }

        if(age >= 18){
                    System.out.println("your an adult habibi");
                }
                else if(age == 0){
                    System.out.println("your a damn baby go drink milk or something");
                }
                else if(age < 0) {
                    System.out.println("how are you typing this");
                }
                else{
                    System.out.println("your a child habibi");
                }

                if(isEmployed == true){
                    System.out.println("yes you are employed ok nice");
                }
                else {
                    System.out.println("yea your not employed go get a job");
                }


                scanner.close();









    }
}






//ctrl + k to commit locally
//ctrl + shift + k to commit to github java.test repo
