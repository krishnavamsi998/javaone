package Ztesting;

public class Nothing {
    public static void main(String[] args) {
        System.out.println("started");
        for(long i = 0; i >= Integer.MIN_VALUE; i--) {
            if(~i < 0)System.out.println(~i);
        }
        System.out.println("ended");
    }
}
