package com.example.dam.gs.psp.utils.hash;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import com.example.dam.gs.psp.utils.excepciones.FormatoMensajeException;
import com.example.dam.gs.psp.utils.excepciones.HashException;

public class HashUtil {

    private static final String ALGORITMO_SHA = "SHA-256";
    private static final int FACTOR_LONG_HEX = 2;
    private static final int INDICE_INICIO = 0;
    private static final int LONGITUD_BYTE = 1;
    private static final int MASK_BYTE = 0xff;
    private static final char CHAR_PAD_HEX = '0';

    public static String convertirSHA256(String cadena) throws FormatoMensajeException {
        try {
            MessageDigest md = MessageDigest.getInstance(ALGORITMO_SHA);
            byte[] hash = md.digest(cadena.getBytes(StandardCharsets.UTF_8));
            return bytestoHex(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new HashException(e.getMessage());

        }
    }

    private static String bytestoHex(byte[] hash) {
        StringBuilder hexString = new StringBuilder(FACTOR_LONG_HEX * hash.length);
        for (int i = INDICE_INICIO; i < hash.length; i++) {
            String hex = Integer.toHexString(MASK_BYTE & hash[i]);
            if (hex.length() == LONGITUD_BYTE) {
                hexString.append(CHAR_PAD_HEX);
            }
            hexString.append(hex);
        }
        return hexString.toString();
    }

    public static String comprobarHash(String cadena) throws HashException {
        return convertirSHA256(cadena);
    }
}
