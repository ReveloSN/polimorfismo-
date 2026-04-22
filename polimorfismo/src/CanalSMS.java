public class CanalSMS implements MedioNotificacion {
    @Override
    public void enviar(Notificacion notificacion) {
        System.out.println("Enviando SMS a: " + notificacion.getDestinatario().getTelefono());
        System.out.println("Mensaje: " + notificacion.getMensaje());
        System.out.println("Detalle: " + notificacion.getDetalleMedio());
    }

    @Override
    public String getNombre() {
        return "Mensaje de Texto";
    }
}
