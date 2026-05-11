import static java.lang.IO.*;
void main() {
    int joao = 0, maria = 0, nulo = 0;
    for (int i = 0; i < 10; i++) {
        int voto = Integer.parseInt(readln("insira seu voto : 1 = João ; 2 = Maria ; qrl =nulo "));
        if (voto == 1) {
            joao += 1;
        } else if (voto == 2) {
            maria += 1;
        } else {
            nulo +=1;
        }
    }
    if (joao > maria && joao > nulo) {
        println("joao e o ditador do mundo");
    } else if (maria>joao&& maria>nulo) {
println("maria e a ditadora do mundo");
    }
    else {
        println("deu nulo ");
    }
}
