public class AssociativityOfOperatorsInJava {
public static void main(String[] args){
   //precedence & associativity
   int a = 6*5-34/2;
   /* 
   = 30-34/2
   =30-17
   =13
    */
   int b = 60/5-34*2;  //agar dono operator same precedence ka ho toh 
                       // associativity use hota h i.e. left to right 
   /*
   =12-34*2
   =12-68 
   =-56
   */
  System.out.println(a);
  System.out.println(b);


}    
}
