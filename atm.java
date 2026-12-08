import java.util.Scanner;
public class atm {
    public static void main(String[] args){
        System.out.println("mirsevini ne bankomat");
        int opsioni;
        double gjendja = 300.00;
        Scanner lexo = new Scanner (System.in);
        
        do{
        System.out.println("OPSIONI(1): shiko gjendjen e llogarise");
        System.out.println("OPSIONI(2): depozito para");
        System.out.println("OPSIONI(3): terhiq para");  
        System.out.println("SHTYP(0): per te dal nga bankomati");
        System.out.println("Zgjidhni nje opsion");
        opsioni = lexo.nextInt();
        
        switch(opsioni){
            case 1:
                System.out.println("gjendja e llogarise tuaj eshte: " + gjendja);
                break;
                case 2:
                    System.out.println("shkruani shumen qe doni te depozitoni");
                    double depozito = lexo.nextDouble();
                    gjendja += depozito;
                    System.out.println("gjendja e llogarise tuaj eshte:"+ gjendja);
                    break;
                    case 3:
                        System.out.println("shkruani shumen qe doni te terhiqni");
                        double terhiq = lexo.nextDouble();
                        if(terhiq > gjendja){
                            System.out.println("transaksioni nuk realozihet, provo perseri");
                        }else{
                            gjendja -= terhiq;
                            System.out.println("gjendja e llogarise tuaj eshte:"+ gjendja);
                        }

                        break;
                        case 0:
                            System.out.println("mirupafshim");
                            break;
                            default:
                                System.out.println("zgjedhni nje nga opsionet e dhena");
                                break;
        }  

        }while(opsioni != 0);
        
               
        
    
    lexo.close();
    }
    
    }
