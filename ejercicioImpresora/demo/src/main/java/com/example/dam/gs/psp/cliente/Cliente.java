package com.example.dam.gs.psp.cliente;

import java.net.Socket;

import com.example.dam.gs.psp.servidor.common.Conexion;
import com.example.dam.gs.psp.utils.excepciones.ClienteException;
import com.example.dam.gs.psp.utils.logs.LogsUtils;

public class Cliente {

    public static final int PUERTO = 8888;
    public static final String HOST = "localhost";

    public static void main(String[] args) {
        try (Socket cliente = new Socket(HOST, PUERTO)) {
            Conexion conexion = new Conexion();
            String impresion = "Negro,50";
            String respuesta;

            conexion.enviarMensaje(cliente, impresion);
            respuesta = conexion.leerString(cliente);
            System.out.println(respuesta);
        } catch (Exception e) {
            LogsUtils.getLogger().info(e.getMessage());
            throw new ClienteException(e.getMessage());
        }
    }
}
