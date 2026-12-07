import java.util.Scanner;
public class atm {
    public static void main(String[] args){
        System.out.println("mirsevini ne bankomat");
        int opsioni;
        Scanner lexo = new Scanner (System.in);
        System.out.println("OPSIONI(1): shiko gjendjen e llogarise");
        System.out.println("OPSIONI(2): depozito para");
        System.out.println("OPSIONI(3): terhiq para");  
        System.out.println("SHTYP(0): per te dal nga bankomati");
        System.out.println("Zgjidhni nje opsion");
        opsioni = lexo.nextInt();
        switch(opsioni){
            case 1:
                System.out.println("gjendja e llogarise tuaj eshte");
                break;
                case 2:
                    System.out.println("shkruani shumen qe doni te depozitoni");
                    break;
                    case 3:
                        System.out.println("shkruani shumen qe doni te terhiqni");
                        break;
                        case 0:
                            System.out.println("mirupafshim");
                            break;
                            default:
                                System.out.println("zgjedhni nje nga opsionet e dhena");
                                break;
                                

        
               
        }
lexo.close();
    }
    
}
