import java.util.Locale;

// TODO 4 (Bajo Acoplamiento por Constructor): Validar usando validador y notificar usando notificacion.
// Si no es valida, retornar "Reserva invalida: " + reserva.getCodigo().
// Si es valida, retornar notificacion.enviar(codigo + " - " + huesped + " ($" + total con 2 decimales + ")").
public class GestorReservas {
    private final ValidadorReserva validador;
    private final ServicioNotificacion notificacion;

    public GestorReservas(ValidadorReserva validador, ServicioNotificacion notificacion) {
        this.validador = validador;
        this.notificacion = notificacion;
    }

    public String procesar(Reserva reserva) {
        if (!validador.esValida(reserva)) {
            String codigo = (reserva != null) ? reserva.getCodigo() : "SIN_CODIGO";
            return "Reserva invalida: " + codigo;
        }
        String total = String.format(Locale.US, "%.2f", reserva.calcularTotal());
        String mensaje = reserva.getCodigo() + " - " + reserva.getHuesped() + " ($" + total + ")";
        return notificacion.enviar(mensaje);
    }
}
