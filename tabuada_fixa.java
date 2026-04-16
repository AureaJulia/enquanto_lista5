package lista_enquanto;

public class tabuada_fixa {
    public static void main(String[] args) {
        int x = 1;
         int mult;
         int cont = 0;
         while (x < 11){
             cont = cont + 1;
             mult = cont * 7;
             System.out.println( "a sua multiplicação foi: " + mult);
             x++;
         }

        }
    }

