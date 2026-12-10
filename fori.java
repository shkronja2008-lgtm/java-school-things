public class fori {
    public static void main(String[] args){
       for(int x=1; x<=10; x++){
        for(int y=1; y<=10-x; y++){
            System.out.print(" ");
        }
        for(int z=1; z<=x*2;z++){
            System.out.print("*");
        }
        System.out.println();
       }
        }
    }

