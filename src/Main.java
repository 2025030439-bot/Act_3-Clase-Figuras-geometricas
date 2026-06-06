public class Main {
    public static void main(String[] args){
        Figura F1 = new Rectangulo("Rectangulo", 5, 3);
        Figura F2 = new Triangulo("Triangulo", 4, 6, 5, 5);
        Figura F3 = new Circulo("Circulo", 7);

        System.out.println("Area Rectangulo: "+ F1.calcularArea());
        System.out.println("Perimetro Rectangulo: "+ F1.calcularPerimetro());

        System.out.println("Area Triangulo: "+ F2.calcularArea());
        System.out.println("Perimetro Triangulo: "+ F2.calcularPerimetro());

        System.out.println("Area Circulo: "+ F3.calcularArea());
        System.out.println("Perimetro circulo: "+ F3.calcularPerimetro());
    }
}
