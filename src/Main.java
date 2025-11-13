
import com.ejercicios.Usuario.InterfazDeUsuario;
import com.ejercicios.Usuario.Tarjeta;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Tarjeta userCard = new Tarjeta();
        userCard.setTitularTarjeta("Pepe Tapia");
        userCard.setPinTarjeta(1234);
        InterfazDeUsuario.populateList();

        Scanner sc = new Scanner(System.in);
        InterfazDeUsuario.printSaludo(userCard, sc);
        boolean close = true;
        while(close) {
            close = InterfazDeUsuario.printOpciones(userCard,sc);
        }
    }
}