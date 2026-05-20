package com.example.dam.gs.psp.servidor;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

import com.example.dam.gs.psp.servidor.impresora.Impresora;
import com.example.dam.gs.psp.utils.excepciones.ServerException;

public class Servidor {

    public static final int PUERTO = 8888;

    public static void main(String[] args) throws IOException, ServerException {
        try (ServerSocket server = new ServerSocket(PUERTO)) {
            while (true) {
                Socket cliente = server.accept();
                new Thread(new Impresora(cliente)).start();
            }
        } catch (ServerException e) {
            throw new ServerException(e.getMessage());
        }
    }
}
