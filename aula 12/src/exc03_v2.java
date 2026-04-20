import static java.lang.IO.println;

void main() {
    int i = 15;
    do {
        println( i + "^" + "2="  + (Math.pow(i , 2)));
        i++;
    }while( i <= 50);
}