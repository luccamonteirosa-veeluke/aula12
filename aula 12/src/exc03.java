import static java.lang.IO.*;
void main() {
    int i = 15;
    while (i <= 50){
        println( i + "^" + "2="  + (Math.pow(i , 2)));
        i++;
    }
}