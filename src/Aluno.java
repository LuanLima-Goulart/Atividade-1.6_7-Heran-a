public class Aluno extends Pessoa{
    private int matricula;
    private String curso;
    private boolean pagarMensalidade;

    public Aluno(String nome, int idade, String sexo, int matricula, String curso) {
        super(nome, idade, sexo);
        this.matricula = matricula;
        this.curso = curso;
    }

    public void pagarMensalidade(){
        System.out.println("Você pagou a Mensalidade!");
    }

    @Override
    public String toString() {
        return "Aluno{" +
                "matricula=" + matricula +
                ", curso='" + curso + '\'' +
                '}';
    }

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public boolean isPagarMensalidade() {
        return pagarMensalidade;
    }

    public void setPagarMensalidade(boolean pagarMensalidade) {
        this.pagarMensalidade = pagarMensalidade;
    }
}