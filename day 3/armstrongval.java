public class armstrongval {
    public static void main(String[] args) {

        int n = 153;    
        int dup = n;    
        int sum = 0;

        while (dup > 0) {
            int digit = dup % 10;
            sum += digit * digit * digit;  
            dup /= 10;
        }

        if (sum == n) {
            System.out.println(n + " is an Armstrong number");
        } else {
            System.out.println(n + " is not an Armstrong number");
        }
    }
}
