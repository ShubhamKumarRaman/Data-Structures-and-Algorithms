
public class J01OddEven {
    // [Naive Approach] Finding the Remainder - O(1) Time and O(1) Space
    public static boolean isEven(int n) {
        if (n % 2 == 0) {
            return true;
        }
        return false;
    }

    // [Efficient Approach] Bitwise AND Operator - O(1) Time and O(1) Space
    public static boolean isEven2(int n){
        if((n&1)==0){
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println(isEven(10)?"Even":"Odd");
        System.out.println(isEven(13)?"Even":"Odd");
        System.out.println(isEven2(16)?"Even":"Odd");
        System.out.println(isEven2(19)?"Even":"Odd");
    }
}
