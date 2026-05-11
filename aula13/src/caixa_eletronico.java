import static java.lang.IO.*;
void main() {
    double valores;
    double soma = 0;
    while(true){
        valores = Double.parseDouble(readln("insira os valores de cada produto em R$ (digite 0 quando terminar):   R$"));
       soma += valores;
        if (valores == 0){
            println("soma em R$:   RS" + soma);
            break;
        }
    }
}