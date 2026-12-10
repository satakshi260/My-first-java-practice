public class IncrementAndDecrementOperators {
    public static void main(String[] args) {
        /* Resulting data type: byte + string = int
           Resulting data type: string + int =  int
           Resulting data type: long + float =  float
           Resulting data type: int + float =  float
           Resulting data type: char + int =  int
           Resulting data type: char + string =  int
           Resulting data type: long + double =  double
           Resulting data type: float + double =  double
           */

        // increment and decrement operators
        int i = 45;
        System.out.println(i++); //pehle same value use krta krta hai fir baad me increment..
        System.out.println(i);
        System.out.println(++i); //pehle increment krta hai fir value use krta haii..
        System.out.println(i);
        //using char
        char ch = 'A';
        System.out.println(++ch);
    }
}