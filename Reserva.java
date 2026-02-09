import java.util.ArrayList;
import java.util.Date;
import java.util.List;


public class Reserva {
    private String nombreCliente;
    private int cantidadPersonas;
    private Date fechaReserva;
    private List<Reserva> reserva = new ArrayList<>();

    public Reserva(String nombreCliente, int cantidadPersona, Date fechaReserva){
        this.nombreCliente = nombreCliente;
        this.cantidadPersonas = cantidadPersona;
        this.fechaReserva = fechaReserva;
    }

    public void setNombreCliente(String nombreCliente){
        if (nombreCliente == null || nombreCliente.trim().isEmpty()) {
            throw new IllegalArgumentException("No puede ser nulo o vacío.");
        }
        else{
            this.nombreCliente = nombreCliente;
        }
    }

    public void setCantidadPersonas(int cantidadPersonas){
        if(cantidadPersonas > 0){
            throw new IllegalArgumentException("El numero de personas debe ser mayor.");
        }
        this.cantidadPersonas = cantidadPersonas;
    }

    public void setFechaReserva(Date fechaReserva){
        this.fechaReserva = fechaReserva;

    }

    public String getNombreCliente(){
        return nombreCliente;

    }

    public int getCantidadPersonas(){
        return cantidadPersonas;
    }

    public Date getFechaReserva(){
        return fechaReserva;
    }

    public void ReservaRegistrar(String nombre, int cantidad, Date fecha){
        Reserva rv = new Reserva(nombre, cantidad, fecha);
        
    }

    public void MostrarFecha(Date fechaReserva){
        System.out.println(fechaReserva.getDate() + "/" +(fechaReserva.getMonth()+ 1)+ "/" +(fechaReserva.getYear()+ 1900));
    }

}
