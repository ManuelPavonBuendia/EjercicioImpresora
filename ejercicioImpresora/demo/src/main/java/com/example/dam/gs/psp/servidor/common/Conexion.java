package com.example.dam.gs.psp.servidor.common;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;

import com.example.dam.gs.psp.utils.cifrado.AESUtils;
import com.example.dam.gs.psp.utils.constantes.ConstantUtil;
import com.example.dam.gs.psp.utils.excepciones.FormatoMensajeException;
import com.example.dam.gs.psp.utils.excepciones.SeguridadException;
import com.example.dam.gs.psp.utils.hash.HashUtil;

public class Conexion {

    public String leerString(Socket socket) throws Exception {
        DataInputStream dis = new DataInputStream(socket.getInputStream());
        int size = dis.readInt();
        byte[] data = new byte[size];
        dis.readFully(data);
        String cifrado = new String(data);
        return descifrarMensaje(cifrado);
    }

    public void enviarMensaje(Socket socket, String msg) throws Exception {
        String cifrado = cifradoMensaje(msg);
        DataOutputStream dos = new DataOutputStream(socket.getOutputStream());
        byte[] data = cifrado.getBytes();
        dos.writeInt(data.length);
        dos.write(data);
        dos.flush();
    }

    private String cifradoMensaje(String mensaje) {
        String hash = HashUtil.convertirSHA256(mensaje);
        String mensajeConHash = mensaje + ConstantUtil.SEPARADOR + hash;
        return AESUtils.cifrar(mensajeConHash, ConstantUtil.CLAVE);
    }

    private String descifrarMensaje(String mensajeCifrado) {
        String descifrado = AESUtils.descifrar(mensajeCifrado, ConstantUtil.CLAVE);
        String[] partes = descifrado.split(ConstantUtil.SEPARADOR);
        if (partes.length < 2) {
            throw new FormatoMensajeException(ConstantUtil.FORMATO_INCORRECTO);
        }

        String hashRecibido = partes[partes.length - 1];
        StringBuilder msgBuilder = new StringBuilder();

        for (int i = 0; i < partes.length - 1; i++) {
            msgBuilder.append(partes[i]);

            if (i < partes.length - 2) {
                msgBuilder.append(ConstantUtil.SEPARADOR);
            }
        }

        String msg = msgBuilder.toString();
        String hashCalculado = HashUtil.convertirSHA256(msg);

        if (!hashCalculado.equals(hashRecibido)) {
            throw new SeguridadException(ConstantUtil.HASH_NO_VALIDO);
        }
        return msg;
    }
}
