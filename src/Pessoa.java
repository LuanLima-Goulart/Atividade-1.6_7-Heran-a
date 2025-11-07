public class Pessoa {
    private String nome;
    private int idade;
    private String sexo;
    boolean fazerAniversario;

    public Pessoa(String nome, int idade, String sexo) {
        this.nome = nome;
        this.idade = idade;
        this.sexo = sexo;
    }

    public void fazerAniversario(){
        System.out.println("Parabéns! hoje é seu aniversário!");
    }

    @Override
    public String toString() {
        return "Pessoa{" +
                "nome='" + nome + '\'' +
                ", idade=" + idade +
                ", sexo='" + sexo + '\'' +
                ", fazerAniversario=" + fazerAniversario +
                '}';
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public boolean isFazerAniversario() {
        return fazerAniversario;
    }

    public void setFazerAniversario(boolean fazerAniversario) {
        this.fazerAniversario = fazerAniversario;
    }
}