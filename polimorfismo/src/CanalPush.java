public class CanalPush implements MedioNotificacion {
    @Override
    public void enviar(Notificacion notificacion) {
        System.out.println("Enviando PUSH al dispositivo: " + notificacion.getDestinatario().getTokenDispositivo());
        System.out.println("Mensaje: " + notificacion.getMensaje());
        System.out.println("Detalle: " + notificacion.getDetalleMedio());
    }

    @Override
    public String getNombre() {
        return "Notificacion Movil";
    }
}
