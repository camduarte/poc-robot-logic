/*
 * Copyright (c) 2026 chuduapps. All rights reserved.
 * Licensed under GNU GPL v3.
 */
package ar.com.chuduapps;

import java.awt.Robot;
import java.awt.event.KeyEvent;

/**
 * Esta clase realiza pruebas de automatización periférica utilizando la API Robot de Java.
 * Sirve como base técnica para el desarrollo de un teclado virtual.
 * @author chudu
 * @version 1.0-SNAPSHOT
 */
public class App {

	/**
     * Punto de entrada principal de la aplicación.
     * Configura el entorno de simulación y ejecuta una secuencia de tipeo.
     * @param args Argumentos de línea de comandos (no utilizados).
     */
    public static void main(String[] args) {
    	try {
            Robot robot = new Robot();

            // Imprime el servidor gráfico en uso para diagnóstico.
            System.out.println("Iniciando prueba de Robot en: " 
            		+ System.getenv("XDG_SESSION_TYPE"));

            robot.setAutoDelay(250); // Pausa automática entre eventos

            // Simulación inicial de movimiento
            robot.mouseMove(500, 500);
            System.out.println("¡Mouse movido!");

            // Secuencia de escritura
            typeUpperCase(robot, KeyEvent.VK_C);
            typeLowerCase(robot, KeyEvent.VK_O);
            typeLowerCase(robot, KeyEvent.VK_W);
            typeLowerCase(robot, KeyEvent.VK_A);
            typeLowerCase(robot, KeyEvent.VK_B);
            typeLowerCase(robot, KeyEvent.VK_U);
            typeLowerCase(robot, KeyEvent.VK_N);
            typeLowerCase(robot, KeyEvent.VK_G);
            typeLowerCase(robot, KeyEvent.VK_A);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Simula la pulsación de una tecla en minúscula.
     * @param robot Instancia de la clase Robot para enviar eventos al sistema.
     * @param keyCode Código de la tecla (constante de KeyEvent) a ser pulsada.
     */
    private static void typeLowerCase(Robot robot, int keyCode) {
        robot.keyPress(keyCode);
        robot.keyRelease(keyCode);
    }

    /**
     * Simula la pulsación de una tecla en mayúscula utilizando la tecla SHIFT.
     * @param robot Instancia de la clase Robot para enviar eventos al sistema.
     * @param keyCode Código de la tecla (constante de KeyEvent) a ser pulsada.
     */
    private static void typeUpperCase(Robot robot, int keyCode) {
        robot.keyPress(KeyEvent.VK_SHIFT);
        typeLowerCase(robot, keyCode); // Reutiliza la lógica de pulsación simple
        robot.keyRelease(KeyEvent.VK_SHIFT);
    }
}
