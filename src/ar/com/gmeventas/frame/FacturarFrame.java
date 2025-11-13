package ar.com.gmeventas.frame;

import ar.com.gmeventas.entities.Cliente;
import ar.com.gmeventas.entities.Configuracion;
import ar.com.gmeventas.entities.ConfiguracionTop;
import ar.com.gmeventas.entities.EstadoAfip;
import ar.com.gmeventas.entities.Factura;
import ar.com.gmeventas.entities.IvaVentas;
import ar.com.gmeventas.entities.Producto;
import ar.com.gmeventas.entities.ProductoTop;
import ar.com.gmeventas.entities.RenglonFactura;
import ar.com.gmeventas.entities.RenglonFc;
import ar.com.gmeventas.entities.TicketTime;
import ar.com.gmeventas.entities.TitularCuit;
import ar.com.gmeventas.main.Main2Frame;
import ar.com.gmeventas.services.ClienteService;
import ar.com.gmeventas.services.ConfiguracionService;
import ar.com.gmeventas.services.ConfiguracionTopService;
import ar.com.gmeventas.services.FcService;
import ar.com.gmeventas.services.IvaVentasService;
import ar.com.gmeventas.services.ProductoService;
import ar.com.gmeventas.services.ProductoTopService;
import ar.com.gmeventas.services.RenglonFacturaService;
import ar.com.gmeventas.services.RenglonFcService;
import ar.com.gmeventas.services.TitularCuitService;
import ar.com.gmeventas.util.UtilAfip;
import static java.lang.Math.rint;
import static java.lang.Thread.sleep;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class FacturarFrame extends javax.swing.JFrame {

    private List<RenglonFc> renglones = null;
    private List<Factura> facturas = null;
    private DecimalFormat df = new DecimalFormat("#0.00");
    private SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
    private SimpleDateFormat sd = new SimpleDateFormat("yyyyMMdd");
    private Boolean monotributo = true;
    private Integer hora = 0, minutos = 0, segundos = 0;
    private Date fecha;
    private Date fechaFc;
    private TicketTime tkt = null;
    private String token;
    private String sign;

    private String userdir = "c:/ventasDaniela/crt"; // pto vta 5 
    private String excepcion = "";
    private String tipoComprob;
    private final String letra = "C";
    private String sucursal = "5";
    private Integer comprobanteNumero = 0;
    private String numeroFacturaPapel = "";
    private String numCae = "";
    private String vencCae = "";
    private Cliente cli;
    private int tst = 0; // 1 esta en test
    private int seg = 7;

    public FacturarFrame() {
        initComponents();
        limpiarCampos();
        //go();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tablaFactura = new javax.swing.JTable();
        volverBtn = new javax.swing.JButton();
        nuevoBtn = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        importeTxt = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        codigoTxt = new javax.swing.JTextField();
        confirmarFacturasBtn = new javax.swing.JButton();
        variosRb = new javax.swing.JRadioButton();
        cigarrillosRb = new javax.swing.JRadioButton();
        segundosTxt = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        fechaTxt = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        segun2Txt = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        fechaAnteriorTxt = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setTitle("GENERAR FACTURAS");

        tablaFactura.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Orden", "Gravado", "Impuesto", "Iva", "Total"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.Integer.class, java.lang.Integer.class, java.lang.Integer.class, java.lang.Integer.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tablaFactura);

        volverBtn.setText("Volver");
        volverBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                volverBtnActionPerformed(evt);
            }
        });

        nuevoBtn.setText("Procesar");
        nuevoBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nuevoBtnActionPerformed(evt);
            }
        });

        jLabel1.setText("Importe Total Límite:");

        importeTxt.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        importeTxt.setText("IMPORTE");

        jLabel2.setText("Código Cliente:");

        codigoTxt.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        codigoTxt.setText("COD");

        confirmarFacturasBtn.setText("Confirmar Facturas");
        confirmarFacturasBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                confirmarFacturasBtnActionPerformed(evt);
            }
        });

        variosRb.setText("Vs");
        variosRb.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                variosRbActionPerformed(evt);
            }
        });

        cigarrillosRb.setText("Cig");
        cigarrillosRb.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cigarrillosRbActionPerformed(evt);
            }
        });

        segundosTxt.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        segundosTxt.setText("SEG");

        jLabel3.setText("Segundos entre facturas desde:");

        jLabel4.setText("FECHA FACTURAS:");

        fechaTxt.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        fechaTxt.setText("FECHA");

        jLabel5.setText("hasta:");

        segun2Txt.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        segun2Txt.setText("SEG2");

        jLabel6.setText("FECHA ANTERIOR:");

        fechaAnteriorTxt.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        fechaAnteriorTxt.setText("ULT.FECHA");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(confirmarFacturasBtn)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(segundosTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(segun2Txt, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(volverBtn))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 856, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(importeTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(codigoTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(67, 67, 67)
                        .addComponent(variosRb)
                        .addGap(18, 18, 18)
                        .addComponent(cigarrillosRb)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(fechaTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(fechaAnteriorTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(nuevoBtn)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(importeTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2)
                    .addComponent(codigoTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(variosRb)
                    .addComponent(cigarrillosRb))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(fechaTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6)
                    .addComponent(fechaAnteriorTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(nuevoBtn))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 415, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(volverBtn)
                    .addComponent(confirmarFacturasBtn)
                    .addComponent(segundosTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3)
                    .addComponent(jLabel5)
                    .addComponent(segun2Txt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void volverBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_volverBtnActionPerformed
        volver();
    }//GEN-LAST:event_volverBtnActionPerformed

    private void nuevoBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nuevoBtnActionPerformed
        try {
            fechaFc = sdf.parse(fechaTxt.getText());
//        validar();
        } catch (ParseException ex) {
            JOptionPane.showMessageDialog(this, "ERROR 298 - FECHA");
            return;
        }

        int rows = tablaFactura.getRowCount();
        if (rows > 0) {
            List<ProductoTop> pTop = null;
            int stockCig = 0;
            try {
                if (cigarrillosRb.isSelected()) {
                    pTop = new ProductoTopService().getProductoTopCigarrillosActivos();
                } else {
                    pTop = new ProductoTopService().getProductoTopVariosActivos();
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "ERROR 308");
                return;
            }
            if (pTop != null && !pTop.isEmpty()) {
                for (ProductoTop p : pTop) {
                    int c = p.getCodigo();
                    Producto p1 = null;
                    try {
                        p1 = new ProductoService().getProductoByCodigo(c);
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(this, "ERROR 324 - PRODUCTO BY CODIGO");
                        return;
                    }
                    if (p1 != null) {
                        if (p1.getStock() != null) {
                            p.setStock(p1.getStock());
                            p.setUsado(false);
                            stockCig += p1.getStock();
                            if (p1.getPrecio2() == null) {
                                p1.setPrecio2(p1.getPrecio());
                                p1.setImpuesto2(p1.getImpuesto());
                            }
                            try {
                                new ProductoTopService().updateProductoTop(p);
                                new ProductoService().updateProducto(p1);
                            } catch (Exception ex) {
                                JOptionPane.showMessageDialog(this, "ERROR 331 - PRODUCTOS");
                                return;
                            }
                        }
                    }
                }
                if (cigarrillosRb.isSelected()) {
                    if (stockCig < 1) {
                        JOptionPane.showMessageDialog(this, "NO HAY STOCK");
                        return;
                    }
                }
            }
        }
        nuevo();
    }//GEN-LAST:event_nuevoBtnActionPerformed

    private void confirmarFacturasBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_confirmarFacturasBtnActionPerformed
        fechaFc = new Date();
        if (fechaTxt.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "DEBE INGRESAR FECHA PARA LAS FACTURAS");
            fechaTxt.requestFocus();
            return;
        }
        Calendar cal = Calendar.getInstance();
        cal.setTime(new Date());
        cal.add(Calendar.DATE, -5);
        fecha = cal.getTime();
//        if (fechaAnteriorTxt.getText().length() == 13) {
//            fechaAnteriorTxt.setText(sdf.format(fecha));
//        }
        Date fecha2;
        Configuracion cfg = null;
        try {
            cfg = new ConfiguracionService().getFacturas(1L);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "ERROR 372");
            return;
        }
        if (cfg.getUltimaFecha() != null) {
            fechaAnteriorTxt.setText(sdf.format(cfg.getUltimaFecha()));
        }
        try {
            fecha2 = sdf.parse(fechaAnteriorTxt.getText());
        } catch (ParseException ex) {
            JOptionPane.showMessageDialog(this, "ERROR 382");
            return;
        }
        if (segundosTxt.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "DEBE INDICAR TIEMPO ENTRE FACTURAS");
            segundosTxt.requestFocus();
            return;
        }
        if (segun2Txt.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "DEBE INDICAR TIEMPO ENTRE FACTURAS");
            segun2Txt.requestFocus();
            return;
        }
        String f1 = sd.format(fecha);
        String f2 = sd.format(fechaFc);
        String f3 = sd.format(fecha2);
        Integer f1i = Integer.valueOf(f1);
        Integer f2i = Integer.valueOf(f2);
        Integer f3i = Integer.valueOf(f3);
        if (f2i < f1i) {
            JOptionPane.showMessageDialog(this, "DEBE INDICAR UNA FECHA POSTERIOR");
            fechaTxt.requestFocus();
            return;
        }
        if (f2i < f3i) {
            JOptionPane.showMessageDialog(this, "DEBE INDICAR UNA FECHA POSTERIOR");
            fechaTxt.requestFocus();
            return;
        }
        int a = JOptionPane.showConfirmDialog(this, "VERIFICO LA FECHA DE LAS FACTURAS???", "Atención", JOptionPane.YES_NO_OPTION);
        if (a == 0) {
            confirmar();
            volver();
        }
    }//GEN-LAST:event_confirmarFacturasBtnActionPerformed

    private void variosRbActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_variosRbActionPerformed
        variosRb.setSelected(true);
        cigarrillosRb.setSelected(false);
    }//GEN-LAST:event_variosRbActionPerformed

    private void cigarrillosRbActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cigarrillosRbActionPerformed
        variosRb.setSelected(false);
        cigarrillosRb.setSelected(true);
    }//GEN-LAST:event_cigarrillosRbActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(FacturarFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FacturarFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FacturarFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FacturarFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FacturarFrame().setVisible(true);
            }
        });
    }

    private void go() {
        List<ProductoTop> pTop;
        int stockCig = 0;
        try {
            if (cigarrillosRb.isSelected()) {
                pTop = new ProductoTopService().getProductoTopCigarrillosActivos();
            } else {
                pTop = new ProductoTopService().getProductoTopVariosActivos();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "ERROR  467");
            return;
        }
        if (cigarrillosRb.isSelected()) {
            if (pTop != null && !pTop.isEmpty()) {
                for (ProductoTop p : pTop) {
                    if (p.getStock() != null) {
                        stockCig += p.getStock();
                    }
                }
//                if (stockCig < 1) {
//                    JOptionPane.showMessageDialog(this, "NO HAY STOCK DE CIGARRILLOS");
//                    return;
//                }
            }
        }
        Double maxFactura = Double.valueOf(importeTxt.getText().replace(",", "."));
        int rngVacios = 0;
        int in = 0;
        Double xtGravado = 0.0;
        Double xtIva = 0.0;
        Double xtImpuesto = 0.0;
        Double xtTotal = 0.0;
        DefaultTableModel tbl = (DefaultTableModel) tablaFactura.getModel();
        do {
            String codigo = codigoTxt.getText();
//            fecha = new Date();
            cli = null;
            try {
                cli = new ClienteService().getClienteByCodigo(codigo);
                if (cli == null) {
                    JOptionPane.showMessageDialog(this, "Cliente no encontrado");
                    return;
                }
            } catch (Exception ex) {
                Logger.getLogger(FacturarFrame.class.getName()).log(Level.SEVERE, null, ex);
                return;
            }
            Long l = 1L;
            Configuracion config = null;
            try {
                config = new ConfiguracionService().getFacturas(l);
            } catch (Exception ex) {
                Logger.getLogger(FacturarFrame.class.getName()).log(Level.SEVERE, null, ex);
                return;
            }
            Float pIva = config.getIva();
            ConfiguracionTop cf = null;
            try {
                cf = new ConfiguracionTopService().getConfigTopById(1);
            } catch (Exception ex) {
                Logger.getLogger(FacturarFrame.class.getName()).log(Level.SEVERE, null, ex);
                return;
            }
            int maxNro = cf.getOrderMaximo();
            int n = 0;
            Double maximo = cf.getImporteMaximo();
            Double tempMax = maximo / 2;
            Double importe = 0.00;
            Double tImpuesto = 0.0;
            Double dif = 0.0;
            Double difImp = 0.0;
            renglones = new ArrayList<>();

            Double mx = 0.0;
            Double total = 0.00;
//            Double tGrav1 = 0.0;
//            Double tTot1 = 0.0;
//            Double tIv1 = 0.0;
            do {
                do {
                    Random rnd = new Random();
                    Double prod = rnd.nextDouble() * maxNro;
                    ProductoTop pt = null;
                    if (cigarrillosRb.isSelected()) {
                        try {
                            pt = new ProductoTopService().getProductoTopByOrderC(prod.intValue());
                        } catch (Exception ex) {
//                            Logger.getLogger(FacturarFrame.class.getName()).log(Level.SEVERE, null, ex);
                        }
                    } else {
                        try {
                            pt = new ProductoTopService().getProductoTopByOrder(prod.intValue());
                        } catch (Exception ex) {
//                            Logger.getLogger(FacturarFrame.class.getName()).log(Level.SEVERE, null, ex);
                        }
                    }
                    if (pt.getUsado()) {
                        continue;
                    }
                    float cant;
                    if (pt != null) {
                        if (pt.getCantidad() != null) {
                            cant = 2; //pt.getCantidad();
                        } else {
                            cant = 2; //5
                        }
                        n += 1;
                        Producto pr = null;
                        if (variosRb.isSelected()) {
                            try {
                                pr = new ProductoService().getProductoByCodigoV(pt.getCodigo());
                            } catch (Exception ex) {
                                Logger.getLogger(FacturarFrame.class.getName()).log(Level.SEVERE, null, ex);
                            }
                        } else {
                            try {
                                pr = new ProductoService().getProductoByCodigoC(pt.getCodigo());
                            } catch (Exception ex) {
                                Logger.getLogger(FacturarFrame.class.getName()).log(Level.SEVERE, null, ex);
                            }
                        }
                        if (pr != null) {
//                            System.out.println(pr.getPrecio2());
//                            System.out.println(cant);
                            Double gr = pr.getPrecio2() * cant;
                            Double im = pr.getImpuesto2().doubleValue() * cant;
                            Double iv = (gr) * pIva / 100;
                            Double to = gr + iv + im;
                            importe += to;
                            tImpuesto += im;
                            Random rd = new Random();
                            Double prd = rd.nextDouble() * 9;
                            int y = prd.intValue();
                            if (y == 7 || y == 3) {
                                mx = tempMax;
                            } else {
                                mx = maximo;
                            }
                            if (importe < mx) {
                                RenglonFc rfa = new RenglonFc();
                                rfa.setCantidad(cant);
                                rfa.setDescuento(0.0);
                                rfa.setExento(0.0);
                                if (monotributo) {
                                    gr = to - im;
                                    rfa.setGravado(gr);
                                    rfa.setImpuesto(im);
                                    rfa.setIva(0.0);
                                    rfa.setTotal(to);
                                } else {
                                    rfa.setGravado(gr);
                                    rfa.setImpuesto(im);
                                    rfa.setIva(0.0);
                                    rfa.setTotal(to);
                                }
                                rfa.setItemNro(n);

                                rfa.setNoGravado(0.0);
                                rfa.setProducto(pr);
                                rfa.setSugerido(pr.getSugerido());

                                rfa.setAnulado(false);
                                if (pr.getCostoP() != null) {
                                    rfa.setCostoG(pr.getCostoP() * cant);
                                } else {
                                    rfa.setCostoG(0.0);
                                }
                                if (pr.getCostoI() != null) {
                                    rfa.setCostoI(pr.getCostoI() * cant);
                                } else {
                                    rfa.setCostoI(0.0);
                                }
                                renglones.add(rfa);
                                if (cigarrillosRb.isSelected()) {
//                                    tGrav1 += gr;
//                                    tIv1 += iv;
//                                    tTot1 += to;
                                    Float ca1 = rfa.getCantidad();
                                    Float st1 = pt.getStock();
                                    st1 -= ca1;
                                    pt.setStock(st1);
                                    stockCig -= ca1;
                                    try {
                                        new ProductoTopService().updateProductoTop(pt);
                                    } catch (Exception ex) {
                                        Logger.getLogger(FacturarFrame.class.getName()).log(Level.SEVERE, null, ex);
                                    }
                                } else {
                                    Float ca1 = rfa.getCantidad();
                                    Float st1 = pt.getStock();
                                    st1 -= ca1;
                                    pt.setStock(st1);
                                    stockCig -= ca1;
                                    pt.setUsado(true);
                                    try {
                                        new ProductoTopService().updateProductoTop(pt);
                                    } catch (Exception ex) {
                                        Logger.getLogger(FacturarFrame.class.getName()).log(Level.SEVERE, null, ex);
                                    }
                                }
                            } else {
                                dif = to;
                                difImp = im;
                            }
                        }
                    }
                    if (cigarrillosRb.isSelected()) {
                        if (stockCig < 1) {
//                            break;
                        }
                    }
                    if (!verificarSiHay()) {
                        mx = importe;
                    }
//                    System.out.println(importe);
//                    System.out.println(mx);
//                    JOptionPane.showMessageDialog(this, "xxx");
                } while (importe < mx);
                if (cigarrillosRb.isSelected()) {
                    if (stockCig < 1) {
//                        break;
                    }
                }
                total = rint((importe - dif) * 100) / 100;
                if (!verificarSiHay()) {
                    if (total <= 0.0) {
                        total = 1.0;
                    }
                }
            } while (total < 0.50);
            Double tGravado;
            Double cuenta;
            Double tIva;
            if (monotributo) {
                if (cigarrillosRb.isSelected()) {
//                if (stockCig > 0) {
                    tImpuesto -= difImp;
                    cuenta = total - tImpuesto;
                    tGravado = cuenta;
                    tIva = 0.0;
//                } else {
//                    tGravado = tGrav1;
//                    tIva = tIv1;
//                    total = tTot1;
//                }
                } else {
                    tImpuesto -= difImp;
                    cuenta = total - tImpuesto;
                    tGravado = cuenta;
                    tIva = 0.0;
                }
            } else {
                if (cigarrillosRb.isSelected()) {
//                if (stockCig > 0) {
                    tImpuesto -= difImp;
                    cuenta = total - tImpuesto;
                    tGravado = rint((cuenta / (1 + pIva / 100)) * 100) / 100;
                    tIva = total - (tGravado + tImpuesto);
//                } else {
//                    tGravado = tGrav1;
//                    tIva = tIv1;
//                    total = tTot1;
//                }
                } else {
                    tImpuesto -= difImp;
                    cuenta = total - tImpuesto;
                    tGravado = rint((cuenta / (1 + pIva / 100)) * 100) / 100;
                    tIva = total - (tGravado + tImpuesto);
                }
            }
            if (!renglones.isEmpty()) {
                in += 1;
                Object ob[] = new Object[5];
                ob[0] = in;
                ob[1] = df.format(tGravado);
                ob[2] = df.format(tImpuesto);
                ob[3] = df.format(tIva);
                ob[4] = df.format(total);
                xtGravado += tGravado;
                xtImpuesto += tImpuesto;
                xtIva += tIva;
                xtTotal += total;
                tbl.addRow(ob);
                Factura f = new Factura();
                f.setCliente(cli);
                f.setExento(0.00);
                f.setFecha(fechaFc);
                f.setGravado(tGravado);
                f.setImpuesto(tImpuesto);
                f.setIva(tIva);
                f.setNoGravado(0.00);
                f.setTotal(total);
                f.setAnulado(false);
//            System.out.println(renglones);
//            JOptionPane.showMessageDialog(this, "RENGLONES");

                for (RenglonFc g : renglones) {
                    g.setFactura(f);
                    g.setAnulado(false);
                }
                try {
                    new FcService().saveFactura(f, renglones);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "No esta registrada");
                    Logger.getLogger(FacturarFrame.class.getName()).log(Level.SEVERE, null, ex);
                }
                maxFactura -= total;
            } else {
                rngVacios += 1;
//                System.out.println(rngVacios);
                if (rngVacios > 3) {
                    JOptionPane.showMessageDialog(this, "DEBE CORREGIR LA CONFIGURACION");
                    return;
                }
            }
            if (cigarrillosRb.isSelected()) {
                if (stockCig < 1) {
//                    break;
                }
            }
            if (!verificarSiHay()) {
                maxFactura = -1.0;
            }
        } while (maxFactura > 0.0);
        Object ob[] = new Object[5];
        ob[0] = " ";
        tbl.addRow(ob);
        ob[0] = "TOTAL";
        ob[1] = df.format(xtGravado);
        ob[2] = df.format(xtImpuesto);
        ob[3] = df.format(xtIva);
        ob[4] = df.format(xtTotal);
        tbl.addRow(ob);
        tablaFactura.setModel(tbl);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JRadioButton cigarrillosRb;
    private javax.swing.JTextField codigoTxt;
    private javax.swing.JButton confirmarFacturasBtn;
    private javax.swing.JTextField fechaAnteriorTxt;
    private javax.swing.JTextField fechaTxt;
    private javax.swing.JTextField importeTxt;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton nuevoBtn;
    private javax.swing.JTextField segun2Txt;
    private javax.swing.JTextField segundosTxt;
    private javax.swing.JTable tablaFactura;
    private javax.swing.JRadioButton variosRb;
    private javax.swing.JButton volverBtn;
    // End of variables declaration//GEN-END:variables

    private void volver() {
        Main2Frame mf = new Main2Frame();
        mf.setVisible(true);
        this.dispose();
    }

    private void nuevo() {
        limpiar();
        go();
    }

    private void limpiar() {
        int rows = tablaFactura.getRowCount();
        System.out.println(rows);
        if (rows > 0) {
            DefaultTableModel tbl = (DefaultTableModel) tablaFactura.getModel();
            for (int i = 0; i < rows; i++) {
                tbl.removeRow(0);
            }
            tablaFactura.setModel(tbl);
        }
        renglones = null;
        try {
            renglones = new RenglonFcService().getAllRenglonesActivos();
        } catch (Exception ex) {
            Logger.getLogger(FacturarFrame.class.getName()).log(Level.SEVERE, null, ex);
        }
        if (renglones != null && !renglones.isEmpty()) {
            for (RenglonFc r : renglones) {
                r.setAnulado(true);
                try {
                    new RenglonFcService().updateRenglon(r);
                } catch (Exception ex) {
                    Logger.getLogger(FacturarFrame.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
        facturas = null;
        try {
            facturas = new FcService().getAllFacturasActivas();
        } catch (Exception ex) {
            Logger.getLogger(FacturarFrame.class.getName()).log(Level.SEVERE, null, ex);
        }
        if (facturas != null && !facturas.isEmpty()) {
            for (Factura f : facturas) {
                f.setAnulado(true);
                try {
                    new FcService().updateFactura(f);
                } catch (Exception ex) {
                    Logger.getLogger(FacturarFrame.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
    }

    private void limpiarCampos() {
        codigoTxt.setText("1");
        codigoTxt.setEditable(false);
        importeTxt.setText("100000");
        cigarrillosRb.setSelected(false);
        variosRb.setSelected(true);
        segundosTxt.setText("1");
        segun2Txt.setText("2");
        fechaTxt.setText(sdf.format(new Date()));
        Configuracion co = null;
        try {
            co = new ConfiguracionService().getFacturas(1L);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "ERROR 886 - CONFIGURACION");
            volver();
        }
        if (co != null) {
            if (co.getUltimaFecha() != null) {
                fechaAnteriorTxt.setText(sdf.format(co.getUltimaFecha()));
            } else {
                fechaAnteriorTxt.setText("NO - definida");
                //                        1234567890123
            }
        }
        fechaAnteriorTxt.setEditable(false);
        List<ProductoTop> pTop = null;
        int stockCig = 0;
        try {
            if (cigarrillosRb.isSelected()) {
                pTop = new ProductoTopService().getProductoTopCigarrillosActivos();
            } else {
                pTop = new ProductoTopService().getProductoTopVariosActivos();
            }
        } catch (Exception ex) {
            Logger.getLogger(FacturarFrame.class.getName()).log(Level.SEVERE, null, ex);
        }
        if (pTop != null && !pTop.isEmpty()) {
            for (ProductoTop p : pTop) {
                int c = p.getCodigo();
                Producto p1 = null;
                try {
                    p1 = new ProductoService().getProductoByCodigo(c);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "ERROR 916 - PRODUCTOS");
                    volver();
                }
                if (p1 != null) {
                    if (p1.getStock() != null) {
                        p.setStock(p1.getStock());
                        p.setUsado(false);
                        stockCig += p1.getStock();
                        try {
                            new ProductoTopService().updateProductoTop(p);
                        } catch (Exception ex) {
                            JOptionPane.showMessageDialog(this, "ERROR 927 - PRODUCTOS UTILIZADOS");
                            volver();
                        }
                    }
                }
            }
//            System.out.println(stockCig);
//            JOptionPane.showMessageDialog(this, "WWWW");
            if (cigarrillosRb.isSelected()) {
                if (stockCig < 1) {
                    JOptionPane.showMessageDialog(this, "NO HAY STOCK CIGARRILLOS");
                }
            }
        }
    }

    @SuppressWarnings("SleepWhileInLoop")
    private void confirmar() {
        Configuracion config;
        Cliente cliente;
        try {
            cliente = new ClienteService().getClienteByCodigo("1");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "ERROR 899");
            return;
        }
        try {
            config = new ConfiguracionService().getFacturas(1L);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "ERROR 906");
            return;
        }
        Integer numf = config.getNumeroFacturaC();
        List<Factura> fact;
        try {
            fact = new FcService().getAllFacturasActivas();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "ERROR 915");
            return;
        }
        if (fact != null && !fact.isEmpty()) {
            for (Factura f : fact) {
                Long caeLong = 0L;
                Date caeVencim = new Date();
                List<RenglonFc> renglo;
                String letra = "C";
                try {
                    renglo = new RenglonFcService().getRenglonesByFc(f);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "ERROR 928");
                    return;
                }
//                System.out.println(renglo);
//                if (!segundosTxt.getText().isEmpty()) {
//                    if (!segun2Txt.getText().isEmpty()) {
                int tim = 0;
                int tim1 = Integer.valueOf(segundosTxt.getText());
                int tim2 = Integer.valueOf(segun2Txt.getText());
                do {
                    Random rnd = new Random();
                    Double segu = rnd.nextDouble() * (tim2 + 1);
                    tim = segu.intValue();
                } while (tim < tim1 || tim > tim2);
                try {
                    sleep(tim * 1000);
                } catch (InterruptedException ex) {
//                    Logger.getLogger(FacturarFrame.class.getName()).log(Level.SEVERE, null, ex);
                }

//                int tim = Integer.valueOf(segundosTxt.getText());
//                try {
//                    sleep(tim * 1000);
//                } catch (InterruptedException ex) {
//                    Logger.getLogger(FacturarFrame.class.getName()).log(Level.SEVERE, null, ex);
//                }
//                int tim2 = Integer.valueOf(segundosTxt.getText());
//                try {
//                    sleep(tim2 * 1000);
//                } catch (InterruptedException ex) {
//                    Logger.getLogger(FacturarFrame.class.getName()).log(Level.SEVERE, null, ex);
//                }
//                    }
//                }
                if (tst == 0) {
                    // asignar cae AFIP
                    EstadoAfip ea;
//                    String cuitCliente = cliente.getCuit();
                    TitularCuit titular;
                    titular = new TitularCuitService().getTitular();
//                    Factura factura = new Factura();
                    fechaFc = f.getFecha();
                    try {
                        ea = UtilAfip.enviarFacturaMonotributo(cliente, titular, f);
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(this, "ERROR 973");
                        return;
                    }
                    String respuesta = ea.getEstado();
//                    if (respuesta.equals("A")) {
                    caeLong = ea.getCae();
                    caeVencim = ea.getFechaVtoCae();
                    numf = ea.getNumeroFactura();
//                    } else {
//                        JOptionPane.showMessageDialog(this, "ERROR PRESENTANDO FACTURA");
//                        return;
//                    }
                }
                // FIN ASIGNAR CAE AFIP
                IvaVentas iv = new IvaVentas();
                iv.setCae(caeLong);
                iv.setCliente(f.getCliente());
                iv.setDescuentoGlobal(0.0);
                iv.setExento(0.0);
                iv.setFecha(fechaFc);
                iv.setFechaCae(caeVencim);
                iv.setGravado(f.getGravado());
                iv.setImpuesto(f.getImpuesto());
                iv.setIva(f.getIva());
                iv.setLetra(letra);
                iv.setLetraReferencia("C");
                iv.setNoGravado(0.0);
                //numf += 1;
                iv.setNumeroFactura(numf);
                iv.setTipoDoc(11);
                iv.setNumeroFacturaReferencia(0);
                iv.setNumeroSucursal(5);
                iv.setNumeroSucursalReferencia(5);
                iv.setTotal(f.getTotal());
                config.setNumeroFacturaC(numf);
                config.setUltimaFecha(fechaFc);
                try {
                    iv = new IvaVentasService().saveIvaVentas(iv);
                } catch (Exception ex) {
                    Logger.getLogger(FacturarFrame.class.getName()).log(Level.SEVERE, null, ex);
                    JOptionPane.showMessageDialog(this, "ERROR 1050 - IVA VENTAS");
                    return;
                }
                try {
                    new ConfiguracionService().updateConfiguracion(config);
                } catch (Exception ex) {
                    Logger.getLogger(FacturarFrame.class.getName()).log(Level.SEVERE, null, ex);
                    JOptionPane.showMessageDialog(this, "ERROR 1055 - CONFIGURACION");
                    return;
                }
                int nu = 0;
//                System.out.println(renglones);
//                System.out.println(renglo);
//                System.exit(0);
                for (RenglonFc r : renglo) {
                    nu += 1;
                    RenglonFactura rf = new RenglonFactura();
                    rf.setCantidad(r.getCantidad());
                    rf.setDescripcion(r.getProducto().getDetalle());
                    rf.setDescuento(0.0);
                    rf.setExento(0.0);
                    rf.setGravado(r.getGravado());
                    rf.setImpuesto(r.getImpuesto());
                    rf.setItemNro(nu);
                    rf.setIva(r.getIva());
                    rf.setIvaVentas(iv);
                    rf.setNoGravado(0.0);
                    rf.setProducto(r.getProducto());
                    rf.setSugerido(r.getSugerido());
                    rf.setTotal(r.getTotal());
                    if (r.getCostoG() != null) {
                        rf.setCostoG(r.getCostoG());
                    } else {
                        rf.setCostoG(0.0);
                    }
                    if (r.getCostoI() != null) {
                        rf.setCostoI(r.getCostoI());
                    } else {
                        rf.setCostoI(0.0);
                    }
                    try {
                        new RenglonFacturaService().saveRenglon(rf);
                    } catch (Exception ex) {
                        Logger.getLogger(FacturarFrame.class.getName()).log(Level.SEVERE, null, ex);
                        JOptionPane.showMessageDialog(this, "ERROR 1094 - RENGLONES");
                        return;
                    }
                    Producto p1 = r.getProducto();
                    Float stock = p1.getStock();
                    Float cantidad = r.getCantidad();
                    stock -= cantidad;
                    p1.setStock(stock);
                    try {
                        new ProductoService().updateProducto(p1);
                    } catch (Exception ex) {
                        Logger.getLogger(FacturarFrame.class.getName()).log(Level.SEVERE, null, ex);
                        JOptionPane.showMessageDialog(this, "ERROR 1103 - PRODUCTO");
                        return;
                    }
//                    config.setNumeroFacturaC(numf);
//                    config.setUltimaFecha(fechaFc);
//                    try {
//                        new ConfiguracionService().updateConfiguracion(config);
//                    } catch (Exception ex) {
//                        Logger.getLogger(FacturarFrame.class.getName()).log(Level.SEVERE, null, ex);
//                        JOptionPane.showMessageDialog(this, "ERROR 1112 - CONFIGURACION");
//                    return;
//                    }
                }
            }
            JOptionPane.showMessageDialog(this, "FACTURACION FINALIZADA");
//                System.exit(0);
        }
    }

    private void validar() {

    }

    private Boolean verificarSiHay() {
        List<ProductoTop> listadoVerificacion;
        try {
            listadoVerificacion = new ProductoTopService().getProductosTopActivosNoUsados();
            if (listadoVerificacion.isEmpty()) {
                return false;
            }
        } catch (Exception ex) {
            return false;
        }
        return true;
    }
}
