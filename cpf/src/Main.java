import static java.lang.IO.*;
void main() {
String cpf = readln("insira um CPF:  ");
if (cpf.length() != 11){
    println("CPF invalido");
    return;
}
//primeiro digito//
    int soma = 0;

for (int i =0 ; i < 9; i++  ){
    int numero = cpf.charAt(i) - '0';
    soma += numero * (10- i);
}
    int resto = soma % 11;
    int digito1;

    if (resto < 2) {
        digito1 = 0;
    } else {
        digito1 = 11 - resto;
    }

    // 2º dígito
    soma = 0;

    for (int i = 0; i < 10; i++) {
        int numero = cpf.charAt(i) - '0';
        soma += numero * (11 - i);
    }

    resto = soma % 11;

    int digito2;

    if (resto < 2) {
        digito2 = 0;
    } else {
        digito2 = 11 - resto;
    }

    // comparação
    int ultimo1 = cpf.charAt(9) - '0';
    int ultimo2 = cpf.charAt(10) - '0';

    if (digito1 == ultimo1 && digito2 == ultimo2) {
        println("CPF válido!");
    } else {
        println("CPF inválido!");
    }
}
