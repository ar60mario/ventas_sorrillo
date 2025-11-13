package ar.com.gmeventas.main;

import ar.com.gmeventas.frame.AbmProductosTopFrame;
import ar.com.gmeventas.frame.AbmProveedoresFrame;
import ar.com.gmeventas.frame.AbmTipoDocForm;
import ar.com.gmeventas.frame.CobranzaPorPeriodoFrame;
import ar.com.gmeventas.frame.ComprobantesComprasFrame;
import ar.com.gmeventas.frame.ConsultaPrecioFrame;
import ar.com.gmeventas.frame.CuentaCorrienteClientesFrame;
import ar.com.gmeventas.frame.FacturaVentaFrame;
import ar.com.gmeventas.frame.FacturarFrame;
import ar.com.gmeventas.frame.ListaPreciosFrame;
import ar.com.gmeventas.frame.ListadoDeudoresFrame;
import ar.com.gmeventas.frame.ModificarConfiguracionTopFrame;
import ar.com.gmeventas.frame.ProductosUtilizadosInactivosFrame;
import ar.com.gmeventas.frame.StockFrame;
import ar.com.gmeventas.frame.StockPeriodoProductoCompraFrame;
import ar.com.gmeventas.frame.StockPeriodoProductoFrame;
import ar.com.gmeventas.frame.VentasPeriodoFrame;
import ar.com.gmeventas.frame.VerProductosFrame;

public class Main2Frame extends javax.swing.JFrame {

    public Main2Frame() {
        initComponents();
        limpiarCampos();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        facturaAutomaticaBtn = new javax.swing.JButton();
        volverBtn = new javax.swing.JButton();
        ventasBtn = new javax.swing.JButton();
        cobranzaBtn = new javax.swing.JButton();
        preciosBtn = new javax.swing.JButton();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        productosUtilizadosMnu = new javax.swing.JMenuItem();
        prodUtilizadosInactivosMnu = new javax.swing.JMenuItem();
        configuracionMnu = new javax.swing.JMenuItem();
        tipoDocumMnu = new javax.swing.JMenuItem();
        productosMnu = new javax.swing.JMenuItem();
        jMenu2 = new javax.swing.JMenu();
        stockMnu = new javax.swing.JMenuItem();
        stockPerioProdVtaMnu = new javax.swing.JMenuItem();
        stockPerioProdCpraMnu = new javax.swing.JMenuItem();
        ventasPorPeriodoBtn = new javax.swing.JMenuItem();
        cobranzaPorPeriodoMnu = new javax.swing.JMenuItem();
        listadoDeudoresMnu = new javax.swing.JMenuItem();
        listaDePreciosMnu = new javax.swing.JMenuItem();
        jMenu3 = new javax.swing.JMenu();
        proveedoresMnu = new javax.swing.JMenuItem();
        comprobantesMnu = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("MENU PRINCIPAL - MOSTRADOR");

        facturaAutomaticaBtn.setText("Facturación Automática");
        facturaAutomaticaBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                facturaAutomaticaBtnActionPerformed(evt);
            }
        });

        volverBtn.setText("VOLVER");
        volverBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                volverBtnActionPerformed(evt);
            }
        });

        ventasBtn.setText("Ventas");
        ventasBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ventasBtnActionPerformed(evt);
            }
        });

        cobranzaBtn.setText("Cobranza");
        cobranzaBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cobranzaBtnActionPerformed(evt);
            }
        });

        preciosBtn.setText("Precios");
        preciosBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                preciosBtnActionPerformed(evt);
            }
        });

        jMenu1.setText("ARCHIVO");

        productosUtilizadosMnu.setText("PRODUCTOS UTILIZADOS");
        productosUtilizadosMnu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                productosUtilizadosMnuActionPerformed(evt);
            }
        });
        jMenu1.add(productosUtilizadosMnu);

        prodUtilizadosInactivosMnu.setText("PRODUCTOS UTILIZADOS INACTIVOS");
        prodUtilizadosInactivosMnu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                prodUtilizadosInactivosMnuActionPerformed(evt);
            }
        });
        jMenu1.add(prodUtilizadosInactivosMnu);

        configuracionMnu.setText("CONFIGURACION");
        configuracionMnu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                configuracionMnuActionPerformed(evt);
            }
        });
        jMenu1.add(configuracionMnu);

        tipoDocumMnu.setText("TIPO DOCUMENTO");
        tipoDocumMnu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tipoDocumMnuActionPerformed(evt);
            }
        });
        jMenu1.add(tipoDocumMnu);

        productosMnu.setText("PRODUCTOS");
        productosMnu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                productosMnuActionPerformed(evt);
            }
        });
        jMenu1.add(productosMnu);

        jMenuBar1.add(jMenu1);

        jMenu2.setText("INFORMES");

        stockMnu.setText("STOCK");
        stockMnu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                stockMnuActionPerformed(evt);
            }
        });
        jMenu2.add(stockMnu);

        stockPerioProdVtaMnu.setText("STOCK X PERIODO X PRODUCTO X VENTA");
        stockPerioProdVtaMnu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                stockPerioProdVtaMnuActionPerformed(evt);
            }
        });
        jMenu2.add(stockPerioProdVtaMnu);

        stockPerioProdCpraMnu.setText("STOCK X PERIODO X PRODUCTO X COMPRA");
        stockPerioProdCpraMnu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                stockPerioProdCpraMnuActionPerformed(evt);
            }
        });
        jMenu2.add(stockPerioProdCpraMnu);

        ventasPorPeriodoBtn.setText("Ventas por Período");
        ventasPorPeriodoBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ventasPorPeriodoBtnActionPerformed(evt);
            }
        });
        jMenu2.add(ventasPorPeriodoBtn);

        cobranzaPorPeriodoMnu.setText("Cobranza Por Período");
        cobranzaPorPeriodoMnu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cobranzaPorPeriodoMnuActionPerformed(evt);
            }
        });
        jMenu2.add(cobranzaPorPeriodoMnu);

        listadoDeudoresMnu.setText("Listado Deudores");
        listadoDeudoresMnu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                listadoDeudoresMnuActionPerformed(evt);
            }
        });
        jMenu2.add(listadoDeudoresMnu);

        listaDePreciosMnu.setText("Lista de Precios");
        listaDePreciosMnu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                listaDePreciosMnuActionPerformed(evt);
            }
        });
        jMenu2.add(listaDePreciosMnu);

        jMenuBar1.add(jMenu2);

        jMenu3.setText("COMPRAS");

        proveedoresMnu.setText("PROVEEDORES");
        proveedoresMnu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                proveedoresMnuActionPerformed(evt);
            }
        });
        jMenu3.add(proveedoresMnu);

        comprobantesMnu.setText("COMPROBANTES");
        comprobantesMnu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                comprobantesMnuActionPerformed(evt);
            }
        });
        jMenu3.add(comprobantesMnu);

        jMenuBar1.add(jMenu3);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(facturaAutomaticaBtn)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 417, Short.MAX_VALUE)
                        .addComponent(volverBtn))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(ventasBtn)
                            .addComponent(cobranzaBtn)
                            .addComponent(preciosBtn))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(299, Short.MAX_VALUE)
                .addComponent(preciosBtn)
                .addGap(18, 18, 18)
                .addComponent(cobranzaBtn)
                .addGap(18, 18, 18)
                .addComponent(ventasBtn)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(facturaAutomaticaBtn)
                    .addComponent(volverBtn))
                .addGap(14, 14, 14))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void productosUtilizadosMnuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_productosUtilizadosMnuActionPerformed
        productosUtilizados();
    }//GEN-LAST:event_productosUtilizadosMnuActionPerformed

    private void prodUtilizadosInactivosMnuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_prodUtilizadosInactivosMnuActionPerformed
        productosUtilizadosInactivos();
    }//GEN-LAST:event_prodUtilizadosInactivosMnuActionPerformed

    private void configuracionMnuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_configuracionMnuActionPerformed
        configuracion();
    }//GEN-LAST:event_configuracionMnuActionPerformed

    private void tipoDocumMnuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tipoDocumMnuActionPerformed
        tipoDocumento();
    }//GEN-LAST:event_tipoDocumMnuActionPerformed

    private void stockMnuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_stockMnuActionPerformed
        stock();
    }//GEN-LAST:event_stockMnuActionPerformed

    private void stockPerioProdVtaMnuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_stockPerioProdVtaMnuActionPerformed
        stockPerioProdVenta();
    }//GEN-LAST:event_stockPerioProdVtaMnuActionPerformed

    private void stockPerioProdCpraMnuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_stockPerioProdCpraMnuActionPerformed
        stockPerioProdCompra();
    }//GEN-LAST:event_stockPerioProdCpraMnuActionPerformed

    private void proveedoresMnuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_proveedoresMnuActionPerformed
        proveedores();
    }//GEN-LAST:event_proveedoresMnuActionPerformed

    private void comprobantesMnuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_comprobantesMnuActionPerformed
        comprobantes();
    }//GEN-LAST:event_comprobantesMnuActionPerformed

    private void volverBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_volverBtnActionPerformed
        volver();
    }//GEN-LAST:event_volverBtnActionPerformed

    private void facturaAutomaticaBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_facturaAutomaticaBtnActionPerformed
        facturAuto();
    }//GEN-LAST:event_facturaAutomaticaBtnActionPerformed

    private void productosMnuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_productosMnuActionPerformed
        productos();
    }//GEN-LAST:event_productosMnuActionPerformed

    private void ventasBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ventasBtnActionPerformed
        facturaVentas();
    }//GEN-LAST:event_ventasBtnActionPerformed

    private void ventasPorPeriodoBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ventasPorPeriodoBtnActionPerformed
        ventasPorPeriodo();
    }//GEN-LAST:event_ventasPorPeriodoBtnActionPerformed

    private void preciosBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_preciosBtnActionPerformed
        precios();
    }//GEN-LAST:event_preciosBtnActionPerformed

    private void cobranzaBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cobranzaBtnActionPerformed
        cobranza();
    }//GEN-LAST:event_cobranzaBtnActionPerformed

    private void cobranzaPorPeriodoMnuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cobranzaPorPeriodoMnuActionPerformed
        cobranzaPeriodo();
    }//GEN-LAST:event_cobranzaPorPeriodoMnuActionPerformed

    private void listadoDeudoresMnuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_listadoDeudoresMnuActionPerformed
        deudores();
    }//GEN-LAST:event_listadoDeudoresMnuActionPerformed

    private void listaDePreciosMnuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_listaDePreciosMnuActionPerformed
        listaPrecios();
    }//GEN-LAST:event_listaDePreciosMnuActionPerformed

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
            java.util.logging.Logger.getLogger(Main2Frame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Main2Frame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Main2Frame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Main2Frame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Main2Frame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton cobranzaBtn;
    private javax.swing.JMenuItem cobranzaPorPeriodoMnu;
    private javax.swing.JMenuItem comprobantesMnu;
    private javax.swing.JMenuItem configuracionMnu;
    private javax.swing.JButton facturaAutomaticaBtn;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenu jMenu3;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenuItem listaDePreciosMnu;
    private javax.swing.JMenuItem listadoDeudoresMnu;
    private javax.swing.JButton preciosBtn;
    private javax.swing.JMenuItem prodUtilizadosInactivosMnu;
    private javax.swing.JMenuItem productosMnu;
    private javax.swing.JMenuItem productosUtilizadosMnu;
    private javax.swing.JMenuItem proveedoresMnu;
    private javax.swing.JMenuItem stockMnu;
    private javax.swing.JMenuItem stockPerioProdCpraMnu;
    private javax.swing.JMenuItem stockPerioProdVtaMnu;
    private javax.swing.JMenuItem tipoDocumMnu;
    private javax.swing.JButton ventasBtn;
    private javax.swing.JMenuItem ventasPorPeriodoBtn;
    private javax.swing.JButton volverBtn;
    // End of variables declaration//GEN-END:variables

    private void productosUtilizados() {
        AbmProductosTopFrame apt = new AbmProductosTopFrame();
        apt.setVisible(true);
        this.dispose();
    }

    private void productosUtilizadosInactivos() {
        ProductosUtilizadosInactivosFrame puif = new ProductosUtilizadosInactivosFrame();
        puif.setVisible(true);
        this.dispose();
    }

    private void configuracion() {
        ModificarConfiguracionTopFrame mctf = new ModificarConfiguracionTopFrame();
        mctf.setVisible(true);
        this.dispose();
    }

    private void tipoDocumento() {
        AbmTipoDocForm atdf = new AbmTipoDocForm();
        atdf.setVisible(true);
        this.dispose();
    }

    private void volver() {
        MainFrame mf = new MainFrame();
        mf.setVisible(true);
        this.dispose();
    }

    private void comprobantes() {
        ComprobantesComprasFrame nccf = new ComprobantesComprasFrame();
        nccf.setVisible(true);
        this.dispose();
    }

    private void proveedores() {
        AbmProveedoresFrame apf = new AbmProveedoresFrame();
        apf.setVisible(true);
        this.dispose();
    }

    private void stockPerioProdCompra() {
        StockPeriodoProductoCompraFrame sppcf = new StockPeriodoProductoCompraFrame();
        sppcf.setVisible(true);
        this.dispose();
    }

    private void stockPerioProdVenta() {
        StockPeriodoProductoFrame sppf = new StockPeriodoProductoFrame();
        sppf.setVisible(true);
        this.dispose();
    }

    private void stock() {
        StockFrame sf = new StockFrame();
        sf.setVisible(true);
        this.dispose();
    }

    private void facturAuto() {
        FacturarFrame ff = new FacturarFrame();
        ff.setVisible(true);
        this.dispose();
    }

    private void productos() {
        VerProductosFrame vpf = new VerProductosFrame(null, null, null);
        vpf.setVisible(true);
        this.dispose();
    }

    private void facturaVentas() {
        FacturaVentaFrame fvf = new FacturaVentaFrame();
        fvf.setVisible(true);
        this.dispose();
    }

    private void ventasPorPeriodo() {
        VentasPeriodoFrame vfefpdf = new VentasPeriodoFrame(null, null, null, null);
        vfefpdf.setVisible(true);
        this.dispose();
    }

    private void precios() {
        ConsultaPrecioFrame cpf = new ConsultaPrecioFrame();
        cpf.setVisible(true);
        this.dispose();
    }

    private void cobranza() {
        CuentaCorrienteClientesFrame cccf = new CuentaCorrienteClientesFrame();
        cccf.setVisible(true);
        this.dispose();
    }

    private void cobranzaPeriodo() {
        CobranzaPorPeriodoFrame cppf = new CobranzaPorPeriodoFrame();
        cppf.setVisible(true);
        this.dispose();
    }

    private void deudores() {
        ListadoDeudoresFrame ldf = new ListadoDeudoresFrame();
        ldf.setVisible(true);
        this.dispose();
    }

    private void limpiarCampos() {
        this.setLocationRelativeTo(null);
    }

    private void listaPrecios() {
        ListaPreciosFrame lpf = new ListaPreciosFrame();
        lpf.setVisible(true);
        this.dispose();
    }
}
