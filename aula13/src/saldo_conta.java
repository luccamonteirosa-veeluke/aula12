import static java.lang.IO.*;
void main() {
    float saldo = 500;
      while (true) {
       String operacao= readln("INSIRA O NUMERO DA OPERACAO 1 - SAQUE\n 2-depositar \n 3-saldo \n 4-sair  :    " );
       if (operacao.equals("1")){
         float saque=Float.parseFloat(readln("quanto quer sacar"));
         if (saque <=saldo){
             saldo -=saque;
             println(saldo);
         }
         else {
             println("nao a saldo suficiente!!!!");

         }
       } else if (operacao.equals("2")) {
           float deposito=Float.parseFloat(readln("quanto quer depositar"));
           saldo += deposito;
           println(saldo);

       }
      else if (operacao.equals("3")){
           println(saldo);

       }
      else if (operacao.equals("4")) {
      println("voce saiu da conta");
      break;
       }
    }
}