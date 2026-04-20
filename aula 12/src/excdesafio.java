import static java.lang.IO.*;
void main() {
   int valor = 0 , soma = 0 , media , menor =0 , maior = 0;
   while (valor != -1){
       valor = Integer.parseInt(readln("insira os valores:"));
       if (valor == -1){
           break;
       }
       if (valor > maior){
           valor = maior;
       }
       if (valor<menor){
           valor=menor;

       }
       if (valor %2 ==0){
           
       }
              soma += valor;

   }

println("soma=" + soma);
println("fim programa");
    }
