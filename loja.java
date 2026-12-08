import java.util.Scanner;
public class loja{
    public static void main(String[] args){
        System.out.println("mirsevini ne lojen e numrave. Ju keni 5 tentativat per te gjetur numrin sekret. Numri sekret eshte nga 1 deri ne 30");
        int sekreti= (int)(Math.random() * 30) + 1;
        int numri;
        int tentativat=0;
        Scanner lexo = new Scanner(System.in);
        do{
            System.out.println("shkruani nje numer");
            numri = lexo.nextInt();
            tentativat++;
            if(tentativat==5){
                System.out.println("ke humbur, numri sekret ishte: " + sekreti);
                break;
            }
            if(numri>sekreti){
                System.out.println("numri eshte me i madh se sekreti");
            }else if(numri<sekreti){
                System.out.println("numri eshte me i vogel se sekreti");
            }
        }while(numri!=sekreti);
        System.out.println("Ky eshte numri sekret: " + sekreti);
        
        lexo.close();
    }
}