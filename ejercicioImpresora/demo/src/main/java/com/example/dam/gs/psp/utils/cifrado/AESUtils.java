package com.example.dam.gs.psp.utils.cifrado;

import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.SecretKeySpec;

import com.example.dam.gs.psp.utils.excepciones.CifradoException;
import com.example.dam.gs.psp.utils.excepciones.DescifradoException;

public class AESUtils {

    private static final String ALGORITMO = "AES";
    private static final String TRANSFORMACION = "AES/ECB/PKCS5Padding";
    private static final int LONGITUD_CLAVE = 16;
    private static final int POSICION_INICIO = 0;
    private static final int MODO_ENCRIPTAR = Cipher.ENCRYPT_MODE;
    private static final int MODO_DESENCRIPTAR = Cipher.DECRYPT_MODE;

    public static String cifrar(String mensaje, String pass) throws CifradoException {
        try {
            Key key = new SecretKeySpec(pass.getBytes(StandardCharsets.UTF_8), POSICION_INICIO, LONGITUD_CLAVE, ALGORITMO);
            Cipher aes = Cipher.getInstance(TRANSFORMACION);
            aes.init(MODO_ENCRIPTAR, key);

            byte[] cifrado = aes.doFinal(mensaje.getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(cifrado);
        } catch (InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e) {
            throw new CifradoException(e.getMessage());
        }
    }

    public static String descifrar(String mensaje, String pass) throws DescifradoException {
        try {
            Key key = new SecretKeySpec(pass.getBytes(StandardCharsets.UTF_8), POSICION_INICIO, LONGITUD_CLAVE, ALGORITMO);
            Cipher aes = Cipher.getInstance(TRANSFORMACION);
            aes.init(MODO_DESENCRIPTAR, key);

            byte[] cifrado = Base64.getDecoder().decode(mensaje);
            byte[] descifrado = aes.doFinal(cifrado);

            return new String(descifrado, StandardCharsets.UTF_8);
        } catch (InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e) {
            throw new DescifradoException(e.getMessage());
        }
    }
}
