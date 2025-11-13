package ar.com.gmeventas.services;

import ar.com.gmeventas.entities.TitularCuit;

public class TitularCuitService {

    public TitularCuit getTitular() {
        TitularCuit tc = new TitularCuit();
        tc.setCalleNro("LAS HERAS 1351");
        tc.setCategAfip(6);
        tc.setCodigoPostal("1646");
        tc.setCuit("24-24911480-0");
        tc.setFechaIncioActividades("17/06/2024");
        tc.setIibb("24-24911480-0");
        tc.setLocalidad("SAN FERNANDO");
        tc.setProvincia("Buenos Aires");
        tc.setPutoVenta(5);
        tc.setRazonSocial("SORRILLO DANIELA PATRICIA");
        tc.setCrt("dany2024_a332ed1b47812e2.crt");
        tc.setKey("clave_privada_24249114800_202406170548.key");
        return tc;
        /*
        1 iva inscripto
        4 exento
        5 cf
        6 monotributo
        
        80 cuit
        96 dni
        99 otro cf
         */
    }
}
