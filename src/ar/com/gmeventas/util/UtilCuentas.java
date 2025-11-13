package ar.com.gmeventas.util;

import java.text.DecimalFormat;

/**
 *
 * @author MARIO
 */
public class UtilCuentas {

    private static DecimalFormat df = new DecimalFormat("#0.00");

    public static Double getRedondearDouble(Double importe) {
        Double total;
        String importeStr = df.format(importe);
        total = Double.valueOf(importeStr.replace(",", "."));
        return total;
    }

    public Float getRedondearFloat(Float importe) {
        Float total;
        String importeStr = df.format(importe);
        total = Float.valueOf(importeStr.replace(",", "."));
        return total;
    }
}
