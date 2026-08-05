public class Caminhao {
    //atributos
    public String modelo;
    public String marca;
    public int quant_carreta;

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
        System.out.println("quantidade de carretas suportadas:   " + this.quant_carreta);
    }
    //metodos de construção

    public Caminhao(String modelo , String marca , int quant_carreta){
        this.modelo = modelo;
        this.marca = marca;
        this.quant_carreta = quant_carreta;
    }
    public Caminhao(String marca , int quant_carreta){
        this.marca = marca;
        this.quant_carreta = quant_carreta;
    }
}
