public class NotificacionPush extends Notificacion {
    private String tokenDispositivo;
    private String titulo;

    public NotificacionPush(String codigo, Usuario destinatario, String mensaje,
                            TipoSituacion tipoSituacion, MedioNotificacion medio,
                            String tokenDispositivo, String titulo) {
        super(codigo, destinatario, mensaje, tipoSituacion, medio);
        this.tokenDispositivo = tokenDispositivo;
        this.titulo = titulo;
    }

    @Override
    public String getDetalleMedio() {
        return "Titulo: " + titulo + ", Token: " + tokenDispositivo;
    }

    public String getTokenDispositivo() { return tokenDispositivo; }
    public void setTokenDispositivo(String tokenDispositivo) { this.tokenDispositivo = tokenDispositivo; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
}
