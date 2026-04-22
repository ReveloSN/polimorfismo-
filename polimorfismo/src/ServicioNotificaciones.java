import java.util.ArrayList;
import java.util.List;

public class ServicioNotificaciones {
    private FabricaNotificaciones fabricaNotificaciones;
    private List<Notificacion> historial;

    public ServicioNotificaciones() {
        this.fabricaNotificaciones = new FabricaNotificaciones();
        this.historial = new ArrayList<>();
    }

    public Notificacion crearYEnviar(TipoSituacion tipoSituacion,
                                     MedioNotificacion medio,
                                     String codigo,
                                     Usuario usuario,
                                     String mensaje) {
        Notificacion notificacion = fabricaNotificaciones.crearNotificacion(
                tipoSituacion, medio, codigo, usuario, mensaje
        );
        notificacion.enviar();
        historial.add(notificacion);
        return notificacion;
    }

    public FabricaNotificaciones getFabricaNotificaciones() { return fabricaNotificaciones; }
    public void setFabricaNotificaciones(FabricaNotificaciones fabricaNotificaciones) { this.fabricaNotificaciones = fabricaNotificaciones; }
    public List<Notificacion> getHistorial() { return historial; }
    public void setHistorial(List<Notificacion> historial) { this.historial = historial; }
}
