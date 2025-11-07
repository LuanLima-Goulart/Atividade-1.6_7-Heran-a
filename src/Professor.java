public class Professor extends Pessoa{
   private String especialidade;
   private float salario;
   private boolean receberAumento;

    public Professor(String nome, int idade, String sexo, String especialidade, float salario) {
        super(nome, idade, sexo);
        this.especialidade = especialidade;
        this.salario = salario;
    }

    public void receberAumento(){
        System.out.println("Parabéns você teve um aumento de 50R$ no salário!");
        setSalario(getSalario() + 50);
    }

    @Override
    public String toString() {
        return "Professor{" +
                "especialidade='" + especialidade + '\'' +
                ", salario=" + salario +
                '}';
    }

    public float getSalario() {
        return salario;
    }

    public void setSalario(float salario) {
        this.salario = salario;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public boolean isReceberAumento() {
        return receberAumento;
    }

    public void setReceberAumento(boolean receberAumento) {
        this.receberAumento = receberAumento;
    }
}