package com.ejemplo.notificaciones;

public class SMSNotificador implements NotificadorSMS {
    @Override
    public void enviarSMS(String mensaje) {

        System.out.println("[SMS] Enviando SMS: " + mensaje);
    }
}
