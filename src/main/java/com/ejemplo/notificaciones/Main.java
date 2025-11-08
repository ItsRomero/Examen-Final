package com.ejemplo.notificaciones;
public class Main {
    public static void main(String[] args) {
        // Crear implementaciones concretas
        NotificadorEmail email = new EmailNotificador();
        NotificadorSMS sms = new SMSNotificador();
        NotificadorPush push = new PushNotificador();

        // Inyectar la dependencia en el constructor (DIP)
        ServicioUsuario servicio = new ServicioUsuario(email);

        // Usar el servicio que depende de la abstracción
        servicio.notificarPorEmail("Bienvenido al sistema - ejemplo");

        // Usar directamente otras implementaciones (demostración)
        sms.enviarSMS("Este es un SMS de prueba");
        push.enviarPush("Este es un push de prueba");

        System.out.println("Ejecución finalizada.");
    }
}
