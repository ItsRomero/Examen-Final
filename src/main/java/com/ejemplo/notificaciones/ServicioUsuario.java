package com.ejemplo.notificaciones;

public class ServicioUsuario {
    private final NotificadorEmail notificadorEmail;

    public ServicioUsuario(NotificadorEmail notificadorEmail) {
        this.notificadorEmail = notificadorEmail;
    }

    public void notificarPorEmail(String mensaje) {
        notificadorEmail.enviarEmail(mensaje);
    }

}
