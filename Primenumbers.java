public class Primenumbers {
    public static void main(String[] args){
        int num=10;
        if(num > 1 && num % 2!=0 && num % 3!=0){
            System.out.println("the number"+num+ "is a prime number");
        }else{
            System.out.println("the number"+num+ "is not prime number");
        }
    }
}
