import java.util.Scanner;
public class loja{
    public static void main(String[] args){
        int sekreti= (int)(Math.random() * 100) + 1;
        int numri;
        Scanner lexo = new Scanner(System.in);
        do{
            System.out.println("shkruani nje numer");
            numri = lexo.nextInt();
            if(numri>sekreti){
                System.out.println("numri eshte me i madh se sekreti");
            }else if(numri<sekreti){
                System.out.println("numri eshte me i vogel se sekreti");
            }
        }while(numri!=sekreti);
        System.out.println("Urime! e gjetet numrin sekret");
        lexo.close();
    }
}