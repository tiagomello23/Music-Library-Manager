public class Biblioteca {
    protected int numeroCatalogo;
    protected int numeroDeCopias;

    public Biblioteca(int numeroCatalogo, int numeroDeCopias)
    {
        this.numeroCatalogo = numeroCatalogo;
        this.numeroDeCopias = numeroDeCopias;
    }

    public void Adquirir()
    {

    }

    public void Retornar()
    {

    }

    @Override
    public String toString()
    {
        return numeroCatalogo + "; " + numeroDeCopias;
    }
}
