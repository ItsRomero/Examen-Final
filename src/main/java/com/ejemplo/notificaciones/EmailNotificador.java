package com.ejemplo.notificaciones;

public class EmailNotificador implements NotificadorEmail {
    @Override
    public void enviarEmail(String mensaje) {
        System.out.println("[Email] Enviando correo: " + mensaje);
    }
}
