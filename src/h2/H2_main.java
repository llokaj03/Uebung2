package h2;

public class H2_main {
    public static void main(String[] args) {
        int i = 1;
        int j = 2;
        int k = 3;
        int min = 4;
        int max = 5;

        if(i<j && i<k){
            min = i;
        } else if (j<k){
            min = j;
        } else{
            min = k;
        }

        System.out.println(min);

        if(i>j && i>k){
            max = i;
        } else if (j>k) {
            max = j;
        } else{
            max = k;
        }
        System.out.println(max);

    }

}
