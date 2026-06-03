import static java.lang.IO.*;
void main() {

    String[] nomes = new String[5];

    for (int i = 0; i < nomes.length; i++) {
        nomes[i] = readln("Digite um nome: ");
    }

    String pesquisa = readln("Digite o nome para pesquisa: ");

    int encontrado = 0;

    for (int i = 0; i < nomes.length; i++) {
        if (nomes[i].equals(pesquisa)) {
            encontrado = 1;
            break;
        }
    }

    if (encontrado == 1) {
        println("Nome encontrado!");
    } else {
        println("Nome não encontrado!");
    }
}