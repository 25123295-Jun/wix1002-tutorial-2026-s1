package WIX1002;

public class T6Q1 {
    
}
//a
public static int max(int a, int b, int c){
    return Math.max(a, Math.max(b, c));
}
//b
public static boolean squareCheck(int n){
    if(n<0){
        return false;
    }
    int sqrt = (int)Math.sqrt(n);
    return sqrt * sqrt == n;
}
//c
public static long combination(int n, int k) {
    long factN = 1;
    for (int i = n; i >= 2; i--) {
        factN *= i;
    }

    long factK = 1;
    for (int i = k; i >= 2; i--) {
        factK *= i;
    }

    long factNK = 1;
    for (int i = n - k; i >= 2; i--) {
        factNK *= i;
    }

    return factN / (factK * factNK);
}
//d
public static boolean pentagonCheck(int n){
    if(n<=0){
        return false;
    }
    double x =(1=Math.sqrt(24.0 * n + 1)) / 6.0;
    return x == (int)x;
}
//e
public static void letterDigitsCount(String msg){
    int lt = 0;
    int dig = 0;
    for(int i =0;i<msg.length();i++){
        char p = msg.charAt(i);
        if(Character.isLetter(i)){
            lt++;
        }else if(Character.isDigit(i)){
            dig++;
        }
    }
    System.out.println(lt);
    System.out.println(dig);
}
//f
public static void geRan(int[] list){
    java.util.Random r = new java.util.Random();
    for(int i = 0;i <list.length-1;i++){
        list[i] = r.nextInt(101);
    }
}
//g
public static void circle(double r, double[] ans){
    ans[0] = Math.PI * r * r;
    ans[1] = 2* Math.PI * r;
}
//h
public static int first2() {
    java.util.Random r = new java.util.Random();
    int[] list = new int[12];
    boolean meet = false;
    int duplicate = -1;
    int i = 0;

    while (!meet) {
        list[i] = r.nextInt(11);

        for (int j = 0; j < i; j++) {
            if (list[j] == list[i]) {
                duplicate = list[i];
                meet = true;
                break;
            }
        }
        i++;
    }
    return duplicate;
}