public class Questao {
    private String id;
    private String enuciado;
    private int pontos;

    public Questao (String id, String enuciado, int pontos){
        this.id = id;
        this.enuciado = enuciado;
        this.pontos = pontos;
    }
    public String getId(){
        return id;
    }
    public String getEnuciado(){
        return enuciado;
    }
    public void setEnuciado(String enuciado){
        this.enuciado = enuciado;
    }
    public int getPontos(){
        return pontos;
    }
    public void setPontos(int pontos){
        this.pontos = pontos;
    }

    public Questao copiar(){
        return new Questao(this.id, this.enuciado, this.pontos);
    }
    @Override
    public String toString(){
        return "ID: " + id + " Pontos: " + pontos + " Enuciado: " + enuciado;
    }

}
