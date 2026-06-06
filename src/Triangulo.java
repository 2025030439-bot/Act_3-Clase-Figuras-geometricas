public class Triangulo extends Figura{
    private double lado1;
    private double lado2;
    private double altura;
    private double base;

    public Triangulo(String nombre, double base, double altura, double lado1, double lado2){
        super(nombre);
        this.base = base;
        this.altura = altura;
        this.lado1 = lado1;
        this.lado2 = lado2;
    }

    @Override
    public double calcularArea(){
        return (base * altura) / 2;
    }

    @Override
    public double calcularPerimetro(){
        return base + lado1 + lado2;
    }

}
