public class FabricaNotificaciones {
    public Notificacion crearNotificacion(TipoSituacion tipoSituacion,
                                          MedioNotificacion medio,
                                          String codigo,
                                          Usuario usuario,
                                          String mensaje) {

        if (medio instanceof CanalEmail) {
            return new NotificacionEmail(
                    codigo,
                    usuario,
                    mensaje,
                    tipoSituacion,
                    medio,
                    "Notificacion universitaria"
            );
        } else if (medio instanceof CanalSMS) {
            return new NotificacionSMS(
                    codigo,
                    usuario,
                    mensaje,
                    tipoSituacion,
                    medio,
                    usuario.getTelefono()
            );
        } else if (medio instanceof CanalPush) {
            return new NotificacionPush(
                    codigo,
                    usuario,
                    mensaje,
                    tipoSituacion,
                    medio,
                    usuario.getTokenDispositivo(),
                    "Aviso importante"
            );
        } else {
            throw new IllegalArgumentException("Medio de notificacion no soportado");
        }
    }
}
