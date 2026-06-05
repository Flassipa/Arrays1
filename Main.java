public class Main {
    public static void main(String[] args){

        int[] numbers = new int[10];
        for (int i = 0; i < 10; i++){
            numbers[i] = i + 1;
        }

        for (int j = 9; j >= 0; j--){
            System.out.println(numbers[j] + " ");
        }



    }
}
