import java.util.ArrayList;
import java.util.Scanner;

public class ToDoList {
  
    public static void main(String[] args) {

        ArrayList<String> gorevler = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        int secim;

        do {

            System.out.println("\n--- TO DO LIST ---");
            System.out.println("1- Gorev ekle");
            System.out.println("2- Gorevleri listele");
            System.out.println("3- Gorev sil");
            System.out.println("4- Cikis");

            System.out.print("Seciminizi girin: ");
            secim = scanner.nextInt();
            scanner.nextLine();

            switch (secim) {

                case 1:
                    System.out.print("Gorevi yaz: ");
                    String gorev = scanner.nextLine();
                    gorevler.add(gorev);
                    System.out.println("Gorev eklendi.");
                    break;

                case 2:
                    System.out.println("\nGorevler:");

                    for (int i = 0; i < gorevler.size(); i++) {
                        System.out.println((i + 1) + ". " + gorevler.get(i));
                    }
                    break;

                case 3:
                    System.out.print("Silinecek gorev numarasi: ");
                    int numara = scanner.nextInt();

                    if (numara > 0 && numara <= gorevler.size()) {
                        gorevler.remove(numara - 1);
                        System.out.println("Gorev silindi.");
                    } else {
                        System.out.println("Hatali numara.");
                    }
                    break;

                case 4:
                    System.out.println("Program kapatiliyor...");
                    break;

                default:
                    System.out.println("Hatali secim.");
            }

        } while (secim != 4);

    }
}
    
    
