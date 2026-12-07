import java.util.Scanner;

public class StringInput {
    private Scanner scanner = new Scanner(System.in);

    public void setScanner(Scanner scanner) {
        this.scanner = scanner;
    }
    public String text(String txt){
        while (true){
            System.out.println(txt);
            if(!scanner.hasNextLine()){
                return "";
            }
            String input = scanner.nextLine();
            if(!input.isBlank()){
                return input;
            }
            System.out.println("Ошибка");
        }
    }

}
