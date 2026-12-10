public class fori {
    public static void main(String[] args){
       for(int x=10; x>=1; x--){
        for(int y=10; y>x; y--){
            System.out.print(" ");
        }
        for(int z=1; z<=x*2;z++){
            System.out.print("*");
        }
        System.out.println();
       }
        }
    }

