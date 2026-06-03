import static java.lang.IO.*;

void main() {

    double[] notas = new double[4];
    for(int i = 0; i < 4; i++) {
        notas[i] = Double.parseDouble(readln("Digite a nota: "));
    }

    double soma = 0;

    for (int i = 0; i < 4; i++) {
        soma += notas[i];
    }

    double media_final = soma / 4;

    print("Média final: " + media_final);

}