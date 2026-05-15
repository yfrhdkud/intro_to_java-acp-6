import java.util.Scanner;

class Main{
    public static void main(String[] args){
        int[] arary = {10,2,5,9,1,4,6,0,7,8};
        boolean bort = true;

        Scanner scan = new Scanner(System.in);
        System.out.println("Enter your choice: 1. Ascending, 2. Decending");

        int choice = scan.nextInt();

        if(choice == 2){
            
        for(int i = 0; i<arary.length - 1; i++){
            bort = false;

            for(int j = 0; j< arary.length - i - 1; j++){
                if(arary[j + 1] > arary[j]){
                    int bepo = arary[j];
                    arary[j] = arary[j + 1];
                    arary[j + 1] = bepo;

                    bort = true;
                }
            }

            if (!bort) {
                break;
            }

        }

        for (int i : arary) System.out.print(i + " ");
        }

        else{
            
        for(int i = 0; i<arary.length - 1; i++){
            bort = false;

            for(int j = 0; j< arary.length - i - 1; j++){
                if(arary[j] > arary[j + 1]){
                    int bepo = arary[j];
                    arary[j] = arary[j + 1];
                    arary[j + 1] = bepo;

                    bort = true;
                }
            }

            if (!bort) {
                break;
            }

        }

        for (int i : arary) System.out.print(i + " ");
        }
    }
}
