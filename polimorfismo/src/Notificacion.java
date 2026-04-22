import java.time.LocalDateTime;

public abstract class Notificacion {
    private String codigo;
    private Usuario destinatario;
    private String mensaje;
    private LocalDateTime fechaEnvio;
    private EstadoNotificacion estado;
    private TipoSituacion tipoSituacion;
    private MedioNotificacion medio;

    public Notificacion(String codigo, Usuario destinatario, String mensaje,
                        TipoSituacion tipoSituacion, MedioNotificacion medio) {
        this.codigo = codigo;
        this.destinatario = destinatario;
        this.mensaje = mensaje;
        this.tipoSituacion = tipoSituacion;
        this.medio = medio;
        this.estado = EstadoNotificacion.PENDIENTE;
    }

    public void enviar() {
        try {
            this.fechaEnvio = LocalDateTime.now();
            medio.enviar(this);
            this.estado = EstadoNotificacion.ENVIADA;
        } catch (Exception e) {
            this.estado = EstadoNotificacion.FALLIDA;
            System.out.println("Error al enviar la notificacion: " + e.getMessage());
        }
    }

    public abstract String getDetalleMedio();

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public Usuario getDestinatario() { return destinatario; }
    public void setDestinatario(Usuario destinatario) { this.destinatario = destinatario; }
    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }
    public LocalDateTime getFechaEnvio() { return fechaEnvio; }
    public void setFechaEnvio(LocalDateTime fechaEnvio) { this.fechaEnvio = fechaEnvio; }
    public EstadoNotificacion getEstado() { return estado; }
    public void setEstado(EstadoNotificacion estado) { this.estado = estado; }
    public TipoSituacion getTipoSituacion() { return tipoSituacion; }
    public void setTipoSituacion(TipoSituacion tipoSituacion) { this.tipoSituacion = tipoSituacion; }
    public MedioNotificacion getMedio() { return medio; }
    public void setMedio(MedioNotificacion medio) { this.medio = medio; }

    @Override
    public String toString() {
        return "Notificacion{" +
                "codigo='" + codigo + '\'' +
                ", destinatario=" + destinatario.getNombre() +
                ", mensaje='" + mensaje + '\'' +
                ", fechaEnvio=" + fechaEnvio +
                ", estado=" + estado +
                ", tipoSituacion=" + tipoSituacion +
                ", medio=" + medio.getNombre() +
                '}';
    }
}
