package com.ejemplo.notificaciones;

public class PushNotificador implements NotificadorPush {
    @Override
    public void enviarPush(String mensaje) {
        System.out.println("[Push] Enviando notificación Push: " + mensaje);
    }
}
