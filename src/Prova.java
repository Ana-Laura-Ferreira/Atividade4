import java.util.ArrayList;
import java.util.List;

public class Prova {
    private String titulo;
    private String turma;
    private String data;
    private String versao;
    private List<String> questoes;

    public Prova (String titulo, String turma, String data, String versao, List<String> questoes){
        this.titulo = titulo;
        this.turma = turma;
        this.data = data;
        this.versao = versao;
        this.questoes = questoes;
        }
    public Prova copiar(){
        return new Prova(this.titulo = titulo, this.turma = turma, this.data = data, this.versao = versao, new ArrayList<>(this.questoes));
    }
    public int totalPontos(){

    }
    public void substituirQuestao(String id, Questao nova){

    }
    public void printResumo()

}
