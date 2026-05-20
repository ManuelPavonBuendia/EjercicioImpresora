package com.example.dam.gs.psp.servidor.impresora;

import com.example.dam.gs.psp.utils.constantes.ConstantUtil;

public class GestionImpresora {

    int hojasNegro = 100;
    int hojasColor = 100;

    public synchronized String imprimir(String tipo, int numero) {
        if (tipo.equalsIgnoreCase(ConstantUtil.NEGRO)) {
            if ((hojasNegro - numero) >= 0) {
                hojasNegro -= numero;
                return String.format(ConstantUtil.FORMATO_RESPUESTA, "Se han imprimido", numero);
            } else {
                return ConstantUtil.NO_HAY_HOJAS;
            }
        } else if (tipo.equalsIgnoreCase(ConstantUtil.COLOR)) {
            if ((hojasColor - numero) >= 0) {
                hojasColor -= numero;
                return String.format(ConstantUtil.FORMATO_RESPUESTA, "Se han imprimido", numero);

            } else {
                return ConstantUtil.NO_HAY_HOJAS;
            }
        }
        return ConstantUtil.TIPO_INCORRECTO;
    }

}
