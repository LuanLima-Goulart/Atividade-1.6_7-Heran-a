//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Pessoa Capivara = new Pessoa("Maria", 19, "Feminino");
        Capivara.fazerAniversario();

        Visitante Eminem = new Visitante("Eminem", 89, "Masculino");
        System.out.println(Eminem.toString());
        System.out.println(Eminem.getNome());
        System.out.println(Eminem.getIdade());

        Professor Brusky = new Professor("Gustavo", 6699, "Sapo", "CPzada", 6969);
        System.out.println(Brusky.toString());
        Brusky.receberAumento();
        System.out.println(Brusky.toString());

        Aluno Luan = new Aluno("Luan", 21, "Jacaré", 88473, "Técnico em Free Fire");
        System.out.println(Luan.toString());
        Luan.pagarMensalidade();

        Bolsista Luiz = new Bolsista("Luiz", 67, "Rato", 37495, "Farmácia", "Gratuita");
        System.out.println(Luiz.toString());
        Luiz.renovarBolsa();

        Tecnico Alessandro = new Tecnico("Alessandro", 34, "Masculino", 83475, "Metalurgica", "Em andamento");
        System.out.println(Alessandro.toString());
        Alessandro.praticar();
    }
}