public class Circulo extends Figura{
    private double radio;

    public Circulo(String nombre, double radio){
        super(nombre);
        this.radio = radio;
    }

    @Override
    public double calcularArea(){
        return 3.1416 * radio * radio;
    }

    @Override
    public double calcularPerimetro() {
        return 2 * 3.1416 * radio;
    }
}
