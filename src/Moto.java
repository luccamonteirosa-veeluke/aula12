public class Moto {
    //atributos
    public String marca;
    public String modelo;
    public String guidao;

    //metodos

    void acelerar(){
        System.out.println("voce acelerou");
    }
    void freiar(){
        System.out.println("voce freiou");
    }

    void status(){
        System.out.println("Marca:   " + this.marca);
        System.out.println("modelo:   " + this.modelo);
        System.out.println("guidao:   " + this.guidao);
    }

    //metodo de construção
    public Moto(String modelo , String marca , String guidao){
        this.modelo = modelo;
        this.marca = marca;
        this.guidao = guidao;
    }
    public Moto(String marca , String guidao){
        this.marca = marca;
        this.guidao = guidao;
    }
}
