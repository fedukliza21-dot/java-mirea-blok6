package praktika24.task1;
public class ConcreteFactory implements ComplexAbstractFactory {
    public Complex createComplex() {
        return  createComplex(0, 0);
    }

    public Complex createComplex(int real, int imaginary) {
        return new Complex(real, imaginary);
    }
}