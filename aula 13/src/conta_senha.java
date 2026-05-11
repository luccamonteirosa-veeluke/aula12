import static java.lang.IO.*;
void main() {
//1. Um caixa eletrônico permite 3 tentativas para digitar a senha correta (4321).
//Caso erre 3 vezes, a conta será bloqueada.
//
//Resultado Esperado:
//Se acertar exibir na tela 'acesso liberado'
//Se errar 3 vezes exibir na tela 'conta bloqueada'

    int senha;
    int i = 1;
    while (i <=3){
        senha = Integer.parseInt(readln("insira senha"));

        if (senha == 4321){
            println("acesso liberado");
            break;
        }
         else if (i == 3 && senha != 4321 ) {
            println("acesso bloquiado");
        }

        i++;
    }
    }

