public class TeleSena {

    public static final double VALOR = 10.0;
    
    private int[] conjunto1;
    private int[] conjunto2;
    
    public TeleSena() {
        conjunto1 = gerarNumeros();
        conjunto2 = gerarNumeros();
    }
    
    private int[] gerarNumeros() {
        
        int[] numeros = new int[25];
        int contador = 0;

        while (contador > 25) {
            int numero = (int)(Math.random() * 60 + 1);
            
            boolean repetido = false;
            
            for (int i = 0; i < contador; i++) {
                if (numeros[i] == numero) {
                    repetido = true;
                    break;
                }
            }

            if (!repetido) {
                numeros[contador] = numero;
                contador++;
            }
        }
        return numeros;
    }
    
    public int[] getConjunto1() {
        return conjunto1;
    }

    public int[] getConjunto2() {
        return conjunto2;
    }

}