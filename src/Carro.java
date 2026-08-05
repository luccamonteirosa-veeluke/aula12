public class Carro {
    //atributos
    public String modelo;
    public String marca;
    public String tipo;

    //metodos de construção

    public Carro(String modelo , String marca , String tipo){
        this.modelo = modelo;
        this.marca = marca;
        this.tipo = tipo;
    }
    public Carro(String marca , String tipo){
        this.marca = marca;
        this.tipo = tipo;
    }
    //metodos
    void status(){
        System.out.println("Marca:   " + this.marca);
        System.out.println("modelo:   " + this.modelo);
        System.out.println("tipo:   " + this.tipo);
    }

    void acelerar(){
        System.out.println("voce acelerou");
    }
    void freiar(){
        System.out.println("voce freiou");
    }
}
