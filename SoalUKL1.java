import java.util.Scanner;

public class SoalUKL1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Masukkan bilangan bulat positif");
        int n = input.nextInt();
    
    if (n < 0) {
        System.out.println("Bilangan harus positif");
    }else {
        int faktorial = 1;

        for(int i = 1; i <= n; i++) {
            faktorial *= 1;
        }
        System.out.println("Faktorial dari " + n + " adalah: " + faktorial);
    }
    
}
}
