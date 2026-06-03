import static java.lang.IO.*;

void main() {

    int[] numeros = new int[5];
    for(int i = 0; i < 5; i++) {
        numeros[i] = Integer.parseInt(readln("Digite um número: "));
    }

    int maior = numeros[0];

    for (int i = 1; i < numeros.length; i++) {
        if (numeros[i] > maior) {
            maior = numeros[i];
        }
    }

    print("Maior número: " + maior);
    
}