package com.example.dam.gs.psp.servidor.impresora;

import java.net.Socket;

import com.example.dam.gs.psp.servidor.common.Conexion;
import com.example.dam.gs.psp.utils.constantes.ConstantUtil;
import com.example.dam.gs.psp.utils.excepciones.FormatoMensajeException;

public class Impresora extends Conexion implements Runnable {

    private Socket cliente = null;
    private static final GestionImpresora gestion = new GestionImpresora();

    public Impresora(Socket c) {
        this.cliente = c;
    }

    public String[] dividir(String msg) {
        return msg.split(ConstantUtil.SEPARADOR);
    }

    public int parsear(String msg) {
        return Integer.parseInt(msg);
    }

    @Override
    public void run() {
        String mensaje;
        try {
            mensaje = leerString(cliente);

            System.out.println("MENSAJE: " + mensaje);

            String[] partes = dividir(mensaje);

            if (partes.length < 2) {
                throw new FormatoMensajeException("Mensaje incompleto");
            }

            String tipo = partes[0];

            int numero = parsear(partes[1]);
            String mensajeRespuesta = gestion.imprimir(tipo, numero);
            enviarMensaje(cliente, mensajeRespuesta);
        } catch (Exception e) {
            throw new FormatoMensajeException(e.getMessage());
        }

    }
}
