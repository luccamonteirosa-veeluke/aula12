import static java.lang.IO.*;
void main() {
    int soma = 0;

    for (int i = 1; i <= 100; i++) {
        if (i % 3 == 0) {
            System.out.println(i);
            soma += i;
        }
    }

    println("Soma = " + soma);
}
