public class Main {
    public static void main(String[] args) {
        Usuario estudiante = new Usuario(
                "U001",
                "Carlos Perez",
                "carlos.perez@universidad.edu",
                "3001234567",
                "TOKEN-ABC-123"
        );

        ServicioNotificaciones servicio = new ServicioNotificaciones();

        servicio.crearYEnviar(
                TipoSituacion.PUBLICACION_CALIFICACIONES,
                new CanalEmail(),
                "N001",
                estudiante,
                "Se han publicado sus calificaciones del semestre."
        );

        System.out.println("-----------------------------------");

        servicio.crearYEnviar(
                TipoSituacion.RECORDATORIO_PAGO_MATRICULA,
                new CanalSMS(),
                "N002",
                estudiante,
                "Recuerde realizar el pago de su matricula antes de la fecha limite."
        );

        System.out.println("-----------------------------------");

        servicio.crearYEnviar(
                TipoSituacion.CANCELACION_CLASE,
                new CanalPush(),
                "N003",
                estudiante,
                "La clase de Diseno de Software ha sido cancelada el dia de hoy."
        );

        System.out.println("-----------------------------------");

        servicio.crearYEnviar(
                TipoSituacion.CONFIRMACION_INSCRIPCION_EVENTO,
                new CanalEmail(),
                "N004",
                estudiante,
                "Su inscripcion al evento academico ha sido confirmada."
        );

        System.out.println("\n===== HISTORIAL DE NOTIFICACIONES =====");
        for (Notificacion notificacion : servicio.getHistorial()) {
            System.out.println(notificacion);
        }
    }
}
