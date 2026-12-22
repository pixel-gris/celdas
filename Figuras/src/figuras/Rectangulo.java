package figuras;

public class Rectangulo {

    private double altura;
    private double anchura;

    public Rectangulo() {
        this(1, 1);
    }

    public Rectangulo(double altura, double anchura) {
        this.altura = altura;
        this.anchura = anchura;
    }

    public double calcularPerimetro() {
        return 2 * (altura + anchura);
    }

    public double calcularArea() {
        return altura * anchura;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public double getAnchura() {
        return anchura;
    }

    public void setAnchura(double anchura) {
        this.anchura = anchura;
    }
}
