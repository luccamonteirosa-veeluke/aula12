import static java.lang.IO.*;

void main() {
    float soma = 0,
            media,
            maior = Float.NEGATIVE_INFINITY,
            menor = Float.POSITIVE_INFINITY,
            somaPares = 0,
            somaImpares = 0;

    for (int i = 1; i <= 10; i++) {

        float num = Float.parseFloat(readln("Insira o " + i + "º número: "));

        soma += num;

        if (num > maior) {
            maior = num;
        }

        if (num < menor) {
            menor = num;
        }

        if (num % 2 == 0) {
            somaPares += num;
        } else {
            somaImpares += num;
        }
    }

    media = soma / 10;

    println("Soma: " + soma);
    println("Média: " + media);
    println("Maior número: " + maior);
    println("Menor número: " + menor);
    println("Soma dos pares: " + somaPares);
    println("Soma dos ímpares: " + somaImpares);
}
