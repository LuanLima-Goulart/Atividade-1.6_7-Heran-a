public class Tecnico extends Aluno{
    private String registroProfissional;
    private boolean praticar;

    public Tecnico(String nome, int idade, String sexo, int matricula, String curso, String registroProfissional) {
        super(nome, idade, sexo, matricula, curso);
        this.registroProfissional = registroProfissional;
    }

    public void praticar(){
        System.out.println("Praticando...");
    }

    @Override
    public String toString() {
        return "Tecnico{" +
                "registroProfissional='" + registroProfissional + '\'' +
                '}';
    }

    public String getRegistroProfissional() {
        return registroProfissional;
    }

    public void setRegistroProfissional(String registroProfissional) {
        this.registroProfissional = registroProfissional;
    }

    public boolean isPraticar() {
        return praticar;
    }

    public void setPraticar(boolean praticar) {
        this.praticar = praticar;
    }
}