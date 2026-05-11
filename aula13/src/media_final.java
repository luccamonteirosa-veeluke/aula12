import static java.lang.IO.*;

void main() {

    String[] nomes = new String[4];
    double[][] notas = new double[4][4];
    double[] medias = new double[4];

    for (int i = 0; i < 4; i++) {
        nomes[i] = readln("Insira o nome do aluno: ");

        double soma = 0; // zera para cada aluno

        for (int j = 0; j < 4; j++) {
            notas[i][j] = Double.parseDouble(readln("Insira a nota " + (j + 1) + ": "));
            soma += notas[i][j];
        }

        medias[i] = soma / 4;
    }

    // Saída
    for (int i = 0; i < 4; i++) {
        println("\nAluno: " + nomes[i]);
        println("Média final: " + medias[i]);

        if (medias[i] >= 7) {
            println("Situação: Aprovado");
        }
        else if (medias[i] >= 5) {
            println("Situação: Recuperação");
        }
        else {
            println("Situação: Reprovado");
        }
    }
}

