public class Bolsista extends Aluno{
    private String bolsa;
    private boolean renovarBolsa;
    private boolean pagarMensalidade;

    public Bolsista(String nome, int idade, String sexo, int matricula, String curso, String bolsa) {
        super(nome, idade, sexo, matricula, curso);
        this.bolsa = bolsa;
    }

    public void renovarBolsa(){
        System.out.println("Você renovou sua bolsa!");
    }

    public void pagarMensalidade(){
        System.out.println("Você pagou a mensalidade!");
    }

    @Override
    public String toString() {
        return "Bolsista{" +
                "bolsa='" + bolsa + '\'' +
                '}';
    }

    public String getBolsa() {
        return bolsa;
    }

    public void setBolsa(String bolsa) {
        this.bolsa = bolsa;
    }

    public boolean isRenovarBolsa() {
        return renovarBolsa;
    }

    public void setRenovarBolsa(boolean renovarBolsa) {
        this.renovarBolsa = renovarBolsa;
    }

    @Override
    public boolean isPagarMensalidade() {
        return pagarMensalidade;
    }

    @Override
    public void setPagarMensalidade(boolean pagarMensalidade) {
        this.pagarMensalidade = pagarMensalidade;
    }
}