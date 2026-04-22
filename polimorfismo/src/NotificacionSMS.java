public class NotificacionSMS extends Notificacion {
    private String numeroTelefono;

    public NotificacionSMS(String codigo, Usuario destinatario, String mensaje,
                           TipoSituacion tipoSituacion, MedioNotificacion medio,
                           String numeroTelefono) {
        super(codigo, destinatario, mensaje, tipoSituacion, medio);
        this.numeroTelefono = numeroTelefono;
    }

    @Override
    public String getDetalleMedio() {
        return "Numero destino: " + numeroTelefono;
    }

    public String getNumeroTelefono() { return numeroTelefono; }
    public void setNumeroTelefono(String numeroTelefono) { this.numeroTelefono = numeroTelefono; }
}
