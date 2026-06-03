import static java.lang.IO.*;
void main() {

    int[] numeros = new int[6];
    for(int i = 0; i < 6; i++) {
        numeros[i] = Integer.parseInt(readln("Digite um número: "));
    }

    int qtdpar = 0;

    for (int i = 0; i < numeros.length; i++) {
        if (numeros[i] % 2 == 0) {
            qtdpar++;
        }
    }

    println("Quantidade de pares = " + qtdpar);
}