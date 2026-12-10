public class fori {
    public static void main(String[] args){
        for(int i=1; i<=20; i++){
            if(i==2 || i==8 || i==18){
                continue;
            }
            System.out.println("numri"+i);
        }
    }
}
