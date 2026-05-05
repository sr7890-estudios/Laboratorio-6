//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        RegistroDisquera departamentoMarketing = RegistroDisquera.getInstance();
        RegistroDisquera departamentoProduccion = RegistroDisquera.getInstance();


        departamentoMarketing.registrarArtista("Faraon Love Shady");
        departamentoMarketing.registrarArtista("The Weeknd");
        departamentoProduccion.registrarArtista("Rosalía");


        departamentoProduccion.mostrarArtistas();

        System.out.println(departamentoMarketing == departamentoProduccion);
    }
}