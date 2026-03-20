import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int multiplos = 0;
        
        for(int i = 1; i <= 100; i++ ){
            if(i % 3 == 0){
                multiplos++;
            }
        }
        
        System.out.println("numero de multiplos: " + multiplos);
    }
}