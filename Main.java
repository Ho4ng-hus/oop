import java.io.BufferedReader;
import java.io.FileReader;
public class Main {
    public static void main(String[] args) {
        try {
            BufferedReader br = new BufferedReader(new FileReader("input.txt"));
            int n = Integer.parseInt(br.readLine());
            int sum = 0;
            for (int i = 1 ; i < n; i++) {
                for (int j = 1; j < i; j++) {
                    if (i/2 % j == 0) {
                        sum += j;
                    }
                    if (sum == i) {
                        System.out.print(sum + " ");
                    }
                }
            }
        } catch (Exception e) {

        }
    }
}