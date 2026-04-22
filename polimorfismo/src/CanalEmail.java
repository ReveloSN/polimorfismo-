public class CanalEmail implements MedioNotificacion {
    @Override
    public void enviar(Notificacion notificacion) {
        System.out.println("Enviando EMAIL a: " + notificacion.getDestinatario().getCorreo());
        System.out.println("Mensaje: " + notificacion.getMensaje());
        System.out.println("Detalle: " + notificacion.getDetalleMedio());
    }

    @Override
    public String getNombre() {
        return "Correo Electronico";
    }
}
