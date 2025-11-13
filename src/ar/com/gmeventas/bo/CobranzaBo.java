package ar.com.gmeventas.bo;

import ar.com.gmeventas.entities.Cliente;
import ar.com.gmeventas.entities.Configuracion;
import ar.com.gmeventas.entities.CuentaCorrienteCliente;
import ar.com.gmeventas.entities.Recibo;
import org.hibernate.HibernateException;

/**
 *
 * @author MARIO
 */
public class CobranzaBo {

    private ReciboBo bo = new ReciboBo();
    private ClienteBO cbo = new ClienteBO();
    private ConfiguracionBO cfgbo = new ConfiguracionBO();
    private CuentaCorrienteClienteBo clibo = new CuentaCorrienteClienteBo();

    public Integer grabarReciboCompleto(Recibo recibo, Cliente cliente, CuentaCorrienteCliente ctaCte,
            Configuracion cfg) throws Exception {
        Integer resultado = 1;
        try {
            Recibo rc = bo.saveRecibo(recibo);
            cbo.updateCliente(cliente);
            cfgbo.updateConfiguracion(cfg);
            ctaCte.setRecibo(rc);
            ctaCte.setCliente(cliente);
            clibo.saveCuentaCorrienteCliente(ctaCte);
        } catch (HibernateException ex) {
            throw new Exception(ex);
        }
        return resultado;
    }
}
