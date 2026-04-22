public class NotificacionEmail extends Notificacion {
    private String asunto;

    public NotificacionEmail(String codigo, Usuario destinatario, String mensaje,
                             TipoSituacion tipoSituacion, MedioNotificacion medio,
                             String asunto) {
        super(codigo, destinatario, mensaje, tipoSituacion, medio);
        this.asunto = asunto;
    }

    @Override
    public String getDetalleMedio() {
        return "Asunto: " + asunto;
    }

    public String getAsunto() { return asunto; }
    public void setAsunto(String asunto) { this.asunto = asunto; }
}
