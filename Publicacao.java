public class Publicacao extends Biblioteca{
    @SuppressWarnings("FieldMayBeFinal")
    private String titulo;
    @SuppressWarnings("FieldMayBeFinal")
    private String editor;

    public Publicacao(int numeroCatalogo, int numeroDeCopias, String titulo, String editor)
    {
        super(numeroCatalogo, numeroDeCopias);
        this.titulo = titulo;
        this.editor = editor;
    }

    @Override
    public String toString()
    {
        return super.toString() + "; " + titulo + "; " + editor;
    }
}
