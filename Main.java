import java.util.Date;
import java.util.Scanner;;
public class Main {

    public static void main(String[] args) {
        Date fecha = new Date(27, 12, 2026);

        Reserva r = new Reserva("Estharlyn", 4, fecha);

        Scanner sc = new Scanner(System.in);
        

        int opcion;
        do{
            System.out.println("1. Registrar reserva");
            System.out.println("2. Mostrar reservas");
            System.out.println("0. Salir");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    r.MostrarFecha(r.getFechaReserva());
                    break;
                case 2:
                    
                    break;
            
                default:
                    break;
            }
        }while(opcion != 0);
    }
}