
public class Filme extends Gravacao {
    public String diretor;
    public String data;
    public String distribuidor;

    public Filme(int numeroCatalogo, int numeroDeCopias, String titulo, String midia, String diretor, int dia, int mes, int ano, String distribuidor) {
        super(numeroCatalogo, numeroDeCopias, titulo, midia);
        this.diretor = diretor;

        String newDia = "";
        String newMes = "";

        if(String.valueOf(dia).length() == 1){
            newDia = "0" + dia;
        }else{newDia = String.valueOf(dia);}
        
        if(String.valueOf(mes).length() == 1)
        {
            newMes = "0" + mes;
        }else{newMes = String.valueOf(mes);}

        this.data = newDia + "/" + newMes + "/" + ano;
        this.distribuidor = distribuidor;
    }

    @Override
    public String toString() {
        return super.toString() + "; " + diretor + "; " + data + "; " + distribuidor;
    }
    
}
