public class fori {
    public static void main(String[] args){
        for(int x=1; x<=6; x++){
            if(x==1 || x==3 || x==4){
                continue;
            }
           
            for(int y=1; y<=10;y++){
                System.out.println(x+"x"+y+"="+(x*y));

            }
         }
        }
    }

