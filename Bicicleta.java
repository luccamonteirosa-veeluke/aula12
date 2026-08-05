public class Bicicleta {
//atributos
    public String marca;
    public String tipo_roda;
    public String modelo;

//metodos
void pedalar(){
    System.out.println("voce pedalar");
}
    void freiar(){
        System.out.println("voce freiou");
    }

    void status(){
        System.out.println("Marca:   " + this.marca);
        System.out.println("modelo:   " + this.modelo);
        System.out.println("tipo_roda:   " + this.tipo_roda);
    }

    //metodos de construção

    public Bicicleta(String modelo , String marca , String tipo_roda){
        this.modelo = modelo;
        this.marca = marca;
        this.tipo_roda = tipo_roda;
    }
    public Bicicleta(String marca , String tipo_roda){
        this.marca = marca;
        this.tipo_roda = tipo_roda;
    }

}
