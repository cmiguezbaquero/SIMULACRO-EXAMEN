//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        int[] numeros = {1, 2, 3, -1};

        boolean resultado = hayUnNegativo(numeros);
        if(resultado) {
            System.out.println("Hay número negativo");
        }else {
            System.out.println("No hay número negativo");
        }
    }

    public static boolean hayUnNegativo(int[]nums) {
        for (int i = 0; i < nums.length; i++) {
            if (nums [i] < 0){
                return true;
            }
        }

        return false;


    }
}