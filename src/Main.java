import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Entrez votre nom : ");
        String nom = scanner.nextLine(); // nom = input()

        int age;
        System.out.println("Veuillez entrer votre age : ");
        age = scanner.nextInt();

        System.out.println("Bonjour " + nom + ", vous avez "+  age + " ans");
        System.out.printf("Bonjour %s, vous avez %d ans", nom, age);
// print(f"Bonjour {nom}")
    }
}