package ar.com.gmeventas.frame;

import ar.com.gmeventas.entities.Cliente;
import ar.com.gmeventas.entities.ComprobanteVenta;
import ar.com.gmeventas.entities.Configuracion;
import ar.com.gmeventas.entities.EstadoAfip;
import ar.com.gmeventas.entities.Producto;
import ar.com.gmeventas.entities.RenglonComprobanteVenta;
import ar.com.gmeventas.entities.TitularCuit;
import ar.com.gmeventas.main.Main2Frame;
import ar.com.gmeventas.main.MainFrame;
import ar.com.gmeventas.services.ClienteService;
import ar.com.gmeventas.services.ComprobanteVentaService;
import ar.com.gmeventas.services.ConfiguracionService;
import ar.com.gmeventas.services.ProductoService;
import ar.com.gmeventas.services.TitularCuitService;
import ar.com.gmeventas.util.MyPrintable;
import ar.com.gmeventas.util.PDFBuilder2;
import ar.com.gmeventas.util.UtilFacturas;
import ar.com.gmeventas.util.UtilFrame;
import ar.com.gmeventas.util.UtilImprime;
import ar.com.gmeventas.util.UtilProducto;
import com.google.zxing.Writer;
import com.google.zxing.WriterException;
import com.itextpdf.text.DocumentException;
import java.awt.Rectangle;
import java.awt.event.KeyEvent;
import java.awt.print.PageFormat;
import java.awt.print.Paper;
import java.awt.print.PrinterException;
import java.awt.print.PrinterJob;
import static java.lang.Math.rint;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import java.awt.image.BufferedImage;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import javax.imageio.ImageIO;

/**
 *
 * @author Mario
 */
public class ConsultaPrecioFrame extends javax.swing.JFrame {

    public List<RenglonComprobanteVenta> renglonFactura = new ArrayList<RenglonComprobanteVenta>();
    private static final int qrTamAncho = 150;
    private static final int qrTamAlto = 150;
    private static final String formato = "png";
    private static final String ruta = "c://qr//codigoQR";
    private static final String extension = ".png";
    private static final SimpleDateFormat sdf_qr = new SimpleDateFormat("yyyy-MM-dd");
    private static final SimpleDateFormat sdf_d = new SimpleDateFormat("yyyyMMdd");
    private final DecimalFormat df_qr = new DecimalFormat("00000000");
    private DecimalFormat df_matriz = new DecimalFormat("00000000");
    private final String url_qr = "https://www.afip.gob.ar/fe/qr/?p=";
    private final String ver_qr = "1";
    private String fecha_qr;
    private final String cuit_qr = "24249114800";
    private String puntoVenta_qr = "5";
    private String tipoComprobante_qr;
    private String numeroComprobante_qr;
    private String importe_qr;
    private final String moneda_qr = "PES";
    private final String cotiz_qr = "1";
    private String tipoDoc_qr;
    private String numeroDoc_qr;
    private final String tipoCodigoAutoriz_qr = "E";
    private String nroCae_qr;
    private String textoFacturaPapel;
    private String tpd = "";
    private String fechaFacturaPapel;
    private String clienteFacturaPapel;
    private String codigoClienteFacturaPapel;
    private String direccionFacturaPapel;
    private String cuitFacturaPapel;
    private String condicionVentaFacturaPapel;
    private String inscripcionClienteFacturaPapel;
    private String nombresColumnaFacturaPapel;
    private String letraFacturaPapel;
    private String sucursalFacturaPapel;
    private String numeroFacturaPapel = "0";
    private String[] renglones = null;
    private String texto1FacturaPapel;
    private String texto2FacturaPapel;
    private String texto3FacturaPapel;
    private String lineaTotalesFacturaPapel;
    private String importeTotalFacturaPapel;
    private Date fecha;
    private SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
    private Cliente clienteFactura = null;
    private Producto producto = null;
//    private DefaultTableModel tabla = null;
    private Double totalFactura = 0.00;
    private Double totalImpuesto = 0.00;
    private Double totalIva = 0.00;
    private Double totalGravado = 0.00;
    private Double gravado = 0.00;
    private final Double noGravado = 0.00;
    private Double iva = 0.00;
    private Float porcentualIva;
    private Double impuesto = null;
    private Double totalLinea = 0.00;
//    private final Boolean tieneDto = false;
    private Cliente clienteSeleccionado;
    private Producto productoSeleccionado;
    private Float cantidad = 1F;
    private Integer categoriaIva;
    private final DecimalFormat df = new DecimalFormat("#0.00");
    private final DecimalFormat df1 = new DecimalFormat("#0");
    private final DecimalFormat dfs = new DecimalFormat("0000");
    private final DecimalFormat dfn = new DecimalFormat("00000000");
    private Double saldoCliente = 0.00;
    private String filtro = "";
    private Integer sucursalFactura;
    private Integer numeroFactura;
    private Configuracion config = null;
    private Double precioFinal = 0.0;
    private Integer nro = 0;
    private Integer maxNro = 41;
    private Integer cantidadAtadosMassalin;
    private Integer cantidadAtadosNobleza;
    public Boolean encontrado;
    private String numCae = "0";
    private String texto1Cae = "";
    private String texto2Cae = "";
    private String vencCae = "";
    private String tipoComprob = "";
    private int tst = 0; // 1 esta en test - 2 Daniela tst - 0 PRESENTA AFIP

    /**
     * Creates new form FacturaFrame
     */
    public ConsultaPrecioFrame() {
        initComponents();
        getContentPane().setBackground(new java.awt.Color(127, 179, 213));
        this.setLocationRelativeTo(null);
        limpiarCampos();
//        bloquearCampos();
//        tabla = (DefaultTableModel) tablaFactura.getModel();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tablaFactura = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        codigoProductoTxt = new javax.swing.JTextField();
        codigoTxt = new javax.swing.JTextField();
        razonSocialTxt = new javax.swing.JTextField();
        agregarBtn = new javax.swing.JButton();
        cancelarBtn = new javax.swing.JButton();
        incorporarAFacturaBtn = new javax.swing.JButton();
        buscarProductoXNombreBtn = new javax.swing.JButton();
        comboProductos = new javax.swing.JComboBox();
        nombreProductoABuscarTxt = new javax.swing.JTextField();
        volverBtn = new javax.swing.JButton();
        nombreProductoConsultaTxt = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        listaTxt = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setTitle("CONSULTA PRECIOS PRODUCTOS");
        setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        tablaFactura.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Código", "Cant", "Detalle", "P.Unit"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.Object.class, java.lang.String.class, java.lang.Integer.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tablaFactura);
        if (tablaFactura.getColumnModel().getColumnCount() > 0) {
            tablaFactura.getColumnModel().getColumn(0).setPreferredWidth(30);
            tablaFactura.getColumnModel().getColumn(1).setPreferredWidth(10);
            tablaFactura.getColumnModel().getColumn(2).setPreferredWidth(330);
            tablaFactura.getColumnModel().getColumn(3).setPreferredWidth(20);
        }

        jLabel1.setText("Cliente:");

        jLabel5.setText("Código:");

        codigoProductoTxt.setText("CODIGO P");
        codigoProductoTxt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                codigoProductoTxtKeyPressed(evt);
            }
        });

        codigoTxt.setText("CODIGO");
        codigoTxt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                codigoTxtKeyPressed(evt);
            }
        });

        razonSocialTxt.setText("RAZON SOCIAL");

        agregarBtn.setText("Agregar otro Item");
        agregarBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                agregarBtnActionPerformed(evt);
            }
        });
        agregarBtn.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                agregarBtnKeyPressed(evt);
            }
        });

        cancelarBtn.setText("Cancelar Consulta");
        cancelarBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cancelarBtnActionPerformed(evt);
            }
        });

        incorporarAFacturaBtn.setText("Incorporar a Factura");
        incorporarAFacturaBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                incorporarAFacturaBtnActionPerformed(evt);
            }
        });

        buscarProductoXNombreBtn.setText("Buscar x nombre");
        buscarProductoXNombreBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                buscarProductoXNombreBtnActionPerformed(evt);
            }
        });

        comboProductos.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        comboProductos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                comboProductosActionPerformed(evt);
            }
        });
        comboProductos.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                comboProductosKeyPressed(evt);
            }
        });

        nombreProductoABuscarTxt.setText("NOMBRE PRODUCTO A BUSCAR");
        nombreProductoABuscarTxt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                nombreProductoABuscarTxtKeyPressed(evt);
            }
        });

        volverBtn.setText("Volver");
        volverBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                volverBtnActionPerformed(evt);
            }
        });

        nombreProductoConsultaTxt.setText("NOMBRE PRODUCTO CONSULTA");

        jLabel3.setText("Lista:");

        listaTxt.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        listaTxt.setText("LISTA");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(11, 11, 11)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(incorporarAFacturaBtn)
                                .addGap(18, 18, 18)
                                .addComponent(agregarBtn)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(cancelarBtn)
                                .addContainerGap())
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(nombreProductoABuscarTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(buscarProductoXNombreBtn)
                                        .addGap(18, 18, 18)
                                        .addComponent(comboProductos, javax.swing.GroupLayout.PREFERRED_SIZE, 311, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jLabel5)
                                        .addGap(18, 18, 18)
                                        .addComponent(codigoProductoTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(91, 91, 91)
                                        .addComponent(nombreProductoConsultaTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(0, 0, Short.MAX_VALUE))))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(codigoTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(85, 85, 85)
                                .addComponent(razonSocialTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 332, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 71, Short.MAX_VALUE)
                                .addComponent(jLabel3)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(listaTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(volverBtn)))
                        .addContainerGap())))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(codigoTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(razonSocialTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(volverBtn)
                    .addComponent(listaTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 382, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(nombreProductoABuscarTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(buscarProductoXNombreBtn)
                    .addComponent(comboProductos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(nombreProductoConsultaTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(codigoProductoTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cancelarBtn)
                    .addComponent(incorporarAFacturaBtn)
                    .addComponent(agregarBtn))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cancelarBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cancelarBtnActionPerformed
        int escape = JOptionPane.showConfirmDialog(null, "Esta seguro de abandonar la factura?", "Atencion", JOptionPane.YES_NO_OPTION);
        // 0 = si; 1 = no
        if (escape == 0) {
            //guardarRepositorio();
            limpiarCampos();
            bloquearCampos();
            borrarTablaProductos();
            volverBtn.setEnabled(true);
            codigoTxt.requestFocus();
        } else {
            incorporarAFacturaBtn.setEnabled(false);
            agregarBtn.setEnabled(true);
            agregarBtn.requestFocus();
            codigoProductoTxt.setEnabled(false);
            nombreProductoABuscarTxt.setEnabled(false);
            comboProductos.setEnabled(false);
            tablaFactura.setEnabled(true);
            //nombreProductoConsultaTxt.setEnabled(false);
        }
    }//GEN-LAST:event_cancelarBtnActionPerformed

    private void agregarBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_agregarBtnActionPerformed
        agregarProducto();
    }//GEN-LAST:event_agregarBtnActionPerformed

    private void incorporarAFacturaBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_incorporarAFacturaBtnActionPerformed
        if (!codigoProductoTxt.getText().isEmpty()) {
            buscarProducto();
        }
    }//GEN-LAST:event_incorporarAFacturaBtnActionPerformed

    private void buscarProductoXNombreBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buscarProductoXNombreBtnActionPerformed
        comboProductos.removeAllItems();
        comboProductos.addItem("");
        llenarComboProductos();
        comboProductos.addFocusListener(null);
        comboProductos.showPopup();
    }//GEN-LAST:event_buscarProductoXNombreBtnActionPerformed

    private void comboProductosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_comboProductosActionPerformed
        if (evt.getModifiers() == 16) {
            if (comboProductos.getSelectedIndex() > 0) {
                nombreProductoABuscarTxt.setText("");
                nombreProductoABuscarTxt.setEnabled(false);
                buscarProductoXNombreBtn.setEnabled(false);
                try {
                    Integer seleccion = comboProductos.getSelectedIndex();
                    productoSeleccionado = new ProductoService().getProductosByFiltro(filtro).get(seleccion - 1);
                    codigoProductoTxt.setText(String.valueOf(productoSeleccionado.getCodigo()));
                    consultarProducto();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Error - buscar producto");
                    Logger.getLogger(ConsultaPrecioFrame.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
    }//GEN-LAST:event_comboProductosActionPerformed

    private void volverBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_volverBtnActionPerformed
        Main2Frame ff = new Main2Frame();
        ff.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_volverBtnActionPerformed

    private void codigoTxtKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_codigoTxtKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            if (!codigoTxt.getText().isEmpty()) {
                buscar();
                cancelarBtn.setEnabled(true);
            }
        } else {
            if (evt.getKeyCode() == KeyEvent.VK_ESCAPE) {
                MainFrame ff = new MainFrame();
                ff.setVisible(true);
                this.dispose();
            } else {
                if (evt.getKeyCode() != 8) {
                    if (!isNumeric(evt)) {
                        JOptionPane.showMessageDialog(this, "Solo números");
                        codigoTxt.setText("");
                    }

                }
            }
        }
    }//GEN-LAST:event_codigoTxtKeyPressed

    private void codigoProductoTxtKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_codigoProductoTxtKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            if (!codigoProductoTxt.getText().isEmpty()) {
                consultarProducto();
                incorporarAFacturaBtn.setEnabled(true);
            } else {
                nombreProductoABuscarTxt.requestFocus();
            }
        } else {
            if (evt.getKeyCode() == KeyEvent.VK_ESCAPE) {
                int escape = JOptionPane.showConfirmDialog(null, "Esta seguro de abandonar la carga factura?", "Atencion", JOptionPane.YES_NO_OPTION);
                if (escape != 1) {
                    limpiarCampos();
                    bloquearCampos();
                    borrarTablaProductos();
                    volverBtn.setEnabled(true);
                    codigoTxt.requestFocus();
                } else {
                    codigoProductoTxt.setText("");
                    codigoProductoTxt.requestFocus();
                }
            }
        }
    }//GEN-LAST:event_codigoProductoTxtKeyPressed

    private void agregarBtnKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_agregarBtnKeyPressed

        agregarProducto();
    }//GEN-LAST:event_agregarBtnKeyPressed

    private void nombreProductoABuscarTxtKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_nombreProductoABuscarTxtKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            if (!nombreProductoABuscarTxt.getText().isEmpty()) {
                comboProductos.removeAllItems();
                comboProductos.addItem("");
                llenarComboProductos();
                comboProductos.requestFocus();
                comboProductos.addFocusListener(null);
                comboProductos.showPopup();
            } else {
                codigoProductoTxt.requestFocus();
            }
        }
    }//GEN-LAST:event_nombreProductoABuscarTxtKeyPressed

    private void comboProductosKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_comboProductosKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            if (comboProductos.getSelectedIndex() > 0) {
                nombreProductoABuscarTxt.setText("");
                nombreProductoABuscarTxt.setEnabled(false);
                buscarProductoXNombreBtn.setEnabled(false);
                try {
                    Integer seleccion = comboProductos.getSelectedIndex();
                    productoSeleccionado = new ProductoService().getProductosByFiltro(filtro).get(seleccion - 1);
                    codigoProductoTxt.setText(String.valueOf(productoSeleccionado.getCodigo()));
                    consultarProducto();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Error - buscar producto");
                    Logger.getLogger(ConsultaPrecioFrame.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
    }//GEN-LAST:event_comboProductosKeyPressed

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
            java.util.logging.Logger.getLogger(ConsultaPrecioFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ConsultaPrecioFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ConsultaPrecioFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ConsultaPrecioFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ConsultaPrecioFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton agregarBtn;
    private javax.swing.JButton buscarProductoXNombreBtn;
    private javax.swing.JButton cancelarBtn;
    private javax.swing.JTextField codigoProductoTxt;
    private javax.swing.JTextField codigoTxt;
    private javax.swing.JComboBox comboProductos;
    private javax.swing.JButton incorporarAFacturaBtn;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField listaTxt;
    private javax.swing.JTextField nombreProductoABuscarTxt;
    private javax.swing.JTextField nombreProductoConsultaTxt;
    private javax.swing.JTextField razonSocialTxt;
    private javax.swing.JTable tablaFactura;
    private javax.swing.JButton volverBtn;
    // End of variables declaration//GEN-END:variables

    private void limpiarCampos() {
        codigoProductoTxt.setText("");
        codigoTxt.setText("1");
        razonSocialTxt.setText("");
        comboProductos.removeAllItems();
        comboProductos.addItem("");
        nombreProductoABuscarTxt.setText("");
        cantidadAtadosMassalin = 0;
        cantidadAtadosNobleza = 0;
        nombreProductoConsultaTxt.setText("");
        buscar();
        agregarProducto();
    }

    private void bloquearCampos() {
        agregarBtn.setEnabled(false);
        cancelarBtn.setEnabled(false);
        incorporarAFacturaBtn.setEnabled(false);
        buscarProductoXNombreBtn.setEnabled(false);
        codigoTxt.setEnabled(true);
        codigoTxt.setEditable(true);
        codigoProductoTxt.setEnabled(false);
        razonSocialTxt.setEditable(false);
        nombreProductoABuscarTxt.setEnabled(false);
        nombreProductoConsultaTxt.setEnabled(false);
        comboProductos.setEnabled(false);
    }

    private void llenarComboClientes() {
        List<Cliente> clientes = new ArrayList<Cliente>();
        try {
            clientes = new ClienteService().getClientesByFiltro(filtro);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error - leyendo Clientes");
            Logger.getLogger(ConsultaPrecioFrame.class.getName()).log(Level.SEVERE, null, ex);
        }
        if (clientes != null && !clientes.isEmpty()) {
            for (Cliente cli : clientes) {

            }
        }
    }

    private void llenarComboProductos() {
        filtro = nombreProductoABuscarTxt.getText();
        List<Producto> productos = null;
        try {
            productos = new ProductoService().getProductosByFiltro(filtro);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error - leyendo Productos");
            Logger.getLogger(ConsultaPrecioFrame.class.getName()).log(Level.SEVERE, null, ex);
        }
        DefaultComboBoxModel model = (DefaultComboBoxModel) comboProductos.getModel();
        if (productos != null && !productos.isEmpty()) {
            for (Producto pro : productos) {
                model.addElement(pro.getDetalle());
            }
            comboProductos.setModel(model);
        }
    }

    private void buscar() {
        filtro = "";
        Long id = (long) 1;
        try {
            Configuracion conf = new ConfiguracionService().getFacturas(id);
            porcentualIva = conf.getIva();
        } catch (Exception ex) {
            Logger.getLogger(ConsultaPrecioFrame.class.getName()).log(Level.SEVERE, null, ex);
        }
        fecha = new Date();
        try {
            clienteFactura = new ClienteService().getClienteByCodigo(codigoTxt.getText());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error - cliente");
            Logger.getLogger(ConsultaPrecioFrame.class.getName()).log(Level.SEVERE, null, ex);
        }
        if (clienteFactura != null) {
            String nroDoc = clienteFactura.getCuit();
            Integer tipDoc = Integer.valueOf(clienteFactura.getTipo());
            Integer catIva = clienteFactura.getCategoriaDeIva();
            Integer resu = UtilFrame.controlDocumento(nroDoc, tipDoc, catIva);
            if (!resu.equals(0)) {
                JOptionPane.showMessageDialog(this, "ERROR EN CATEGORIA CLIENTE");
                return;
            }
            razonSocialTxt.setText(clienteFactura.getRazonSocial());
            categoriaIva = clienteFactura.getCategoriaDeIva();
            String nroLista = "GENERAL";

            Integer lista = clienteFactura.getLista();
            if (lista > 0) {
                switch (lista) {
                    case 1:
                        nroLista = "Lista 1";
                        break;
                    case 2:
                        nroLista = "Lista 2";
                        break;
                    case 3:
                        nroLista = "Lista 3";
                        break;
                    case 4:
                        nroLista = "Lista 4";
                        break;
                    case 5:
                        nroLista = "Lista 5";
                        break;
                    case 6:
                        nroLista = "Lista 6";
                        break;
                    case 7:
                        nroLista = "Lista 7";
                        break;
                }
            }
            listaTxt.setText(nroLista);
            categoriaIva = 4;
            if (clienteFactura.getSaldo() != null) {
                saldoCliente = clienteFactura.getSaldo();
            } else {
                saldoCliente = 0.0;
            }
            agregarBtn.setEnabled(true);
            volverBtn.setEnabled(false);
            cancelarBtn.setEnabled(true);
            nombreProductoConsultaTxt.setEditable(false);
            codigoTxt.setEditable(false);
            agregarProducto();
        } else {
            JOptionPane.showMessageDialog(this, "Error - cliente no existe");
            codigoTxt.requestFocus();
        }
    }

    private void agregarProducto() {
        agregarBtn.setEnabled(false);

        incorporarAFacturaBtn.setEnabled(true);
        if (nro > 0) {
            cancelarBtn.setEnabled(true);
        }
        buscarProductoXNombreBtn.setEnabled(true);
        codigoProductoTxt.setEnabled(true);

        nombreProductoABuscarTxt.setEnabled(true);
        nombreProductoConsultaTxt.setEnabled(true);
        comboProductos.setEnabled(true);
        //codigoBarrasTxt.requestFocus();
        nombreProductoABuscarTxt.requestFocus();
    }

    private void buscarProducto() {
        DefaultTableModel tbl = (DefaultTableModel) tablaFactura.getModel();
        cantidad = 1F;
        filtro = "";
        if (nro < maxNro - 1) {
            agregarBtn.setEnabled(true);
        } else {
            agregarBtn.setEnabled(false);
        }

        cancelarBtn.setEnabled(true);
        Producto pro = null;
        encontrado = false;
//        if (!codigoBarrasTxt.getText().isEmpty()) {
//            try {
//                pro = new ProductoService().getProductoByCodigoBarras(Long.valueOf(codigoBarrasTxt.getText()));
//                encontrado = true;
//            } catch (Exception ex) {
//                Logger.getLogger(ConsultaPrecioFrame.class.getName()).log(Level.SEVERE, null, ex);
//                codigoBarrasTxt.requestFocus();
//            }
//        } else {
        if (!codigoProductoTxt.getText().isEmpty()) {
            try {
                pro = new ProductoService().getProductoByCodigo(Integer.valueOf(codigoProductoTxt.getText()));
                encontrado = true;
            } catch (Exception ex) {
                Logger.getLogger(ConsultaPrecioFrame.class.getName()).log(Level.SEVERE, null, ex);
//                    codigoBarrasTxt.requestFocus();
            }
        }
//            else {
//                JOptionPane.showMessageDialog(this, "Ingrese Código de Producto o Código de Barras");
//                codigoBarrasTxt.requestFocus();
//            }
//        }
        if (pro != null) {
            if (pro.getInactivo() != null) {
                if (!pro.getInactivo()) {
//                    if (!(pro.getSubRubro().getCodigo().equals(5099))) {
//                        cantidad = Float.valueOf(cantidadTxt.getText());
                    Integer lista = clienteFactura.getLista();
                    Double prec;
                    Float impu;
                    if (lista > 0 && lista < 8) {
                        prec = UtilProducto.getPrecioByLista(pro, lista);
                        impu = UtilProducto.getImpuestoByLista(pro, lista);
                    } else {
                        prec = pro.getPrecio();
                        impu = pro.getImpuesto();
                    }
                    calcularLinea2(cantidad, prec, impu); // MONOTRIBUTO

                    RenglonComprobanteVenta rf = new RenglonComprobanteVenta();
                    rf.setCantidad(cantidad);
                    rf.setDescripcion(pro.getDetalle());
                    rf.setDescuento(0.0);
                    rf.setExento(0.0);
                    rf.setGravado(gravado);
                    rf.setImpuesto(impuesto);
                    rf.setIva(iva);
                    rf.setNoGravado(noGravado);
                    rf.setProducto(pro);
                    rf.setSugerido(pro.getSugerido());
                    rf.setTotal(totalLinea);
                    if (pro.getCostoP() != null) {
                        rf.setCostoG(pro.getCostoP() * cantidad);
                    } else {
                        rf.setCostoG(0.00);
                    }
                    if (pro.getCostoI() != null) {
                        rf.setCostoI(pro.getCostoI() * cantidad);
                    } else {
                        rf.setCostoI(0.00);
                    }
                    nro += 1;
                    renglonFactura.add(rf);
                    calcularTotales();
                    Object[] fila = new Object[4];
                    fila[0] = pro.getCodigo();
                    fila[1] = df1.format(cantidad);
                    fila[2] = pro.getDetalle();
                    fila[3] = df.format(precioFinal);
//                    fila[4] = df.format(gravado);
//                    fila[5] = df.format(impuesto);
//                    fila[6] = df.format(iva);
//                    fila[7] = df.format(0.0);
//                    fila[8] = df.format(totalLinea);
//                    fila[9] = df.format(pro.getSugerido());
                    tbl.addRow(fila); // Agrego la fila a la tabla
                    Rectangle rect = tablaFactura.getCellRect(nro - 1, 0, true);
                    tablaFactura.scrollRectToVisible(rect);
                    tablaFactura.clearSelection();
                    tablaFactura.setRowSelectionInterval(nro - 1, nro - 1);
                    tablaFactura.setModel(tbl); // poner visible la tabla
                    codigoProductoTxt.setEnabled(false);
//                        codigoBarrasTxt.setEnabled(false);
//                        cantidadTxt.setEnabled(false);
                    incorporarAFacturaBtn.setEnabled(false);
//                        cantidadTxt.setText("");
                    codigoProductoTxt.setText("");
                    buscarProductoXNombreBtn.setEnabled(false);
                    nombreProductoABuscarTxt.setEnabled(false);
                    comboProductos.setEnabled(false);
//                        texto1PieFacturaTxt.setEnabled(true);
//                        texto2PieFacturaTxt.setEnabled(true);
//                        leerPrecioBtn.setEnabled(true);
//                        leerCantidadBtn.setEnabled(true);
//                        nuevoPrecioTxt.setEnabled(true);
//                        nuevaCantidadTxt.setEnabled(true);
//                    } else {
//                        JOptionPane.showMessageDialog(this, "Error - producto no disponible");
//                        codigoProductoTxt.setText("");
//                        cantidadTxt.setText("");
//                        nombreProductoABuscarTxt.setText("");
//                        agregarBtn.setEnabled(false);
//                        //codigoBarrasTxt.requestFocus();
//                        nombreProductoABuscarTxt.requestFocus();
//                    }
                } else {
                    JOptionPane.showMessageDialog(this, "Error - producto inactivo");
                    codigoProductoTxt.setText("");
//                    cantidadTxt.setText("");
//                    buscarClienteBtn.setEnabled(false);
                    //codigoBarrasTxt.requestFocus();
                    nombreProductoABuscarTxt.requestFocus();
                    //codigoProductoTxt.requestFocus();
                }
            } else {
                JOptionPane.showMessageDialog(this, "Error - producto inactivo");
                codigoProductoTxt.setText("");
//                cantidadTxt.setText("");
//                buscarClienteBtn.setEnabled(false);
                //codigoBarrasTxt.requestFocus();
                nombreProductoABuscarTxt.requestFocus();
                //codigoProductoTxt.requestFocus();
            }
        } else {
            JOptionPane.showMessageDialog(this, "Error - producto no existe");
            //codigoProductoTxt.setText("");
//            codigoBarrasTxt.requestFocus();
            nombreProductoABuscarTxt.requestFocus();
            //codigoProductoTxt.requestFocus();
        }
        comboProductos.removeAllItems();
        comboProductos.addItem("");
        agregarBtn.requestFocus();
    }

    private void borrarTablaProductos() {
        int cantidadRow = tablaFactura.getRowCount();
        DefaultTableModel model1 = (DefaultTableModel) tablaFactura.getModel();
        if (cantidadRow > 0) {
            for (int i = 0; i < cantidadRow; i++) {
                model1.removeRow(0);
            }
            tablaFactura.setModel(model1);
            nro = 0;
        }
        renglonFactura = new ArrayList<>();
    }

    private void calcularLinea(Float cantid, Double precio, Float impuest) {
        precioFinal = rint(((precio
                * (1 + (porcentualIva / 100)))
                + impuest) * 100) / 100;

        // por cantidad
        totalLinea = rint((precioFinal * cantid) * 100) / 100;
        impuesto = rint(impuest * cantid * 100) / 100;
        Double calculo = (totalLinea - impuesto)
                / (1 + (porcentualIva / 100));
        gravado = rint((calculo) * 100) / 100;
        iva = rint((gravado * porcentualIva
                / 100) * 100) / 100;
    }

    private void calcularLinea2(Float cantid, Double precio, Float impuest) { // MONOTRIBUTO
        precioFinal = rint(((precio
                * (1 + (porcentualIva / 100)))
                + impuest) * 100) / 100;

        // por cantidad
        totalLinea = rint((precioFinal * cantid) * 100) / 100;
        impuesto = rint(impuest * cantid * 100) / 100;
//        Double calculo = (totalLinea - impuesto)
//                / (1 + (porcentualIva / 100));
        gravado = precioFinal - impuesto;
        iva = 0.0;
    }

    private void consultarProducto() {
        nombreProductoConsultaTxt.setEnabled(true);
//        precioProductoConsultaTxt.setEnabled(true);
        if (!codigoProductoTxt.getText().isEmpty()) {
            Integer codi = Integer.valueOf(codigoProductoTxt.getText());
            try {
                Producto prod = new ProductoService().getProductoByCodigo(codi);
                if (!(prod.getSubRubro().getCodigo().equals(5099))) {
                    nombreProductoConsultaTxt.setText(prod.getDetalle());
                    Double precioProductoConsulta = prod.getPrecio();
                    precioProductoConsulta += precioProductoConsulta * porcentualIva / 100;
                    if (prod.getImpuesto() != null) {
                        precioProductoConsulta += prod.getImpuesto();
                    }
                    buscarProducto();
//                    calcularLinea(1F,precioProductoConsulta,0F);
//99
//                    precioProductoConsultaTxt.setText(String.valueOf(df.format(precioProductoConsulta)));
//                    cantidadTxt.requestFocus();
                } else {
                    JOptionPane.showMessageDialog(this, "No existe Producto");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "No existe Producto");
                //Logger.getLogger(FacturaFrame.class.getName()).log(Level.SEVERE, null, ex);
                codigoProductoTxt.setText("");
                //codigoProductoTxt.requestFocus();
                nombreProductoABuscarTxt.requestFocus();
            }
        }
    }

    private void calcularTotales() {
        totalGravado = 0.0;
        totalIva = 0.0;
        totalImpuesto = 0.0;
        totalFactura = 0.0;
        nro = 0;
        cantidadAtadosMassalin = 0;
        cantidadAtadosNobleza = 0;
        Double importeTotalMassalin = 0.0;
        Double importeTotalNobleza = 0.0;
        for (RenglonComprobanteVenta renFa : renglonFactura) {
            totalFactura += renFa.getTotal();
//            cantidadAtadosMassalin += renFa.getCantidad().intValue();
//            importeTotalMassalin += renFa.getTotal();
            totalImpuesto += renFa.getImpuesto();
//            if (renFa.getProducto().getRubro().getCodigo().equals(2)) {
//                cantidadAtadosNobleza += renFa.getCantidad().intValue();
//                importeTotalNobleza += renFa.getTotal();
//                totalImpuesto += renFa.getImpuesto();
//            }
            nro += 1;
            renFa.setItemNro(nro);
        }
        totalGravado = rint(((totalFactura
                - totalImpuesto) / (1 + (porcentualIva / 100)))
                * 100) / 100;
        totalIva = rint(totalGravado
                * (porcentualIva / 100) * 100) / 100;
//        cantidadItemsTxt.setText(String.valueOf(nro));
//        totalTxt.setText(String.valueOf(df.format(totalFactura)));
    }

//    private void consultarProductoBarras() {
//
//        nombreProductoConsultaTxt.setEnabled(true);
//        precioProductoConsultaTxt.setEnabled(true);
//        if (!codigoBarrasTxt.getText().isEmpty()) {
//            Long codigoBarras = Long.valueOf(codigoBarrasTxt.getText());
//            try {
//                Producto prod = new ProductoService().getProductoByCodigoBarras(codigoBarras);
//                nombreProductoConsultaTxt.setText(prod.getDetalle());
//                Double precioProductoConsulta = prod.getPrecio();
//                precioProductoConsulta += precioProductoConsulta * porcentualIva / 100;
//                if (prod.getImpuesto() != null) {
//                    precioProductoConsulta += prod.getImpuesto();
//                }
//                precioProductoConsultaTxt.setText(String.valueOf(df.format(precioProductoConsulta)));
//                incorporarAFacturaBtn.setEnabled(true);
//                cantidadTxt.requestFocus();
//            } catch (Exception ex) {
//                JOptionPane.showMessageDialog(this, "No existe Producto");
//                //Logger.getLogger(FacturaFrame.class.getName()).log(Level.SEVERE, null, ex);
//                codigoProductoTxt.setText("");
//                //codigoProductoTxt.requestFocus();
//                nombreProductoABuscarTxt.requestFocus();
//            }
//        }
//    }
    private boolean isNumeric(KeyEvent evt) {
        String cod = String.valueOf(evt.getKeyChar());
        try {
            Integer.parseInt(cod);
        } catch (NumberFormatException ex) {
            return false;
        }
        return true;
    }

//    private void generarFacturaPdf(ComprobanteVenta iv, List<RenglonComprobanteVenta> rf) {
//        fecha_qr = sdf_qr.format(iv.getFecha());
//        String cui = clienteFactura.getCuit();
//        String pri = "";
//        String med = "";
//        String fin = "";
//        int lgo = cui.length();
//        if (lgo != 13) {
//            cui = "0000000000000" + cui;
//            int lgo1 = cui.length();
//            fin = cui.substring(lgo1 - 11, lgo1);
//        }
//        if (lgo > 11) {
//            pri = cui.substring(0, 2);
//            med = cui.substring(3, 11);
//            fin = cui.substring(12, 13);
//        }
////        99
//        if (clienteFactura.getCodigo().equals("1")) {
//            numeroDoc_qr = "0";
//        } else {
//            numeroDoc_qr = pri + med + fin;
//        }
//        puntoVenta_qr = iv.getNumeroSucursal().toString();
//        tipoComprobante_qr = iv.getTipoDoc().toString(); //CodigoTipoDoc().toString();
//        numeroComprobante_qr = iv.getNumeroFactura().toString();
//        String nc = df_matriz.format(iv.getNumeroFactura());
//        importe_qr = df.format(iv.getTotal());
//        tipoDoc_qr = clienteFactura.getTipo();
//        nroCae_qr = iv.getCae().toString();
//        String data = "{\"ver\":" + ver_qr
//                + ",\"fecha\":\"" + fecha_qr + "\""
//                + ",\"cuit\":" + cuit_qr
//                + ",\"ptoVta\":" + puntoVenta_qr
//                + ",\"tipoCmp\":" + tipoComprobante_qr
//                + ",\"nroCmp\":" + numeroComprobante_qr
//                + ",\"importe\":" + importe_qr.replace(",", ".")
//                + ",\"moneda\":\"" + moneda_qr + "\""
//                + ",\"ctz\":" + cotiz_qr
//                + ",\"tipoDocRec\":" + tipoDoc_qr
//                + ",\"nroDocRec\":" + numeroDoc_qr
//                + ",\"tipoCodAut\":\"" + tipoCodigoAutoriz_qr + "\""
//                + ",\"codAut\":" + nroCae_qr + "}";
//        System.out.println(data);
////        System.exit(0);
////        try {
////            generarQR(data, nc);
////        } catch (Exception ex) {
////            JOptionPane.showMessageDialog(this, "ERROR Nro. 2357 - QR");
////            return;
////        }
//
//        String code = clienteFactura.getCodigo();
//        //String numeroFactura = iv.getNumeroFactura().toString();
//        Cliente cli = null;
//        try {
//            cli = new ClienteService().getClienteByCodigo(code);
//        } catch (Exception ex) {
//            Logger.getLogger(ConsultaPrecioFrame.class.getName()).log(Level.SEVERE, null, ex);
//        }
////        int catIva = categoriaIva;
////        System.out.println(catIva);
////        System.exit(0);
//        if (tst == 0) {
//            try {
////                if (categoriaIva.equals(1) || categoriaIva.equals(2)) {
//////                File pdf = 
////                    new PDFBuilder2().armarFcA(cli, iv, rf);  //.armarF(cli, iv, rf);
//                new PDFBuilder2().armarFcX(cli, iv, rf);  //.armarF(cli, iv, rf);
//////                DesktopApi.open(pdf);
////                } else {
//////                File pdf = 
////                    new PDFBuilder2().armarFcB(cli, iv, rf);  //.armarF(cli, iv, rf);
//////                DesktopApi.open(pdf);
////                }
//                JOptionPane.showMessageDialog(this, "PDF GENERADO CORRECTAMENTE");
//            } catch (FileNotFoundException ex) {
//                Logger.getLogger(ConsultaPrecioFrame.class.getName()).log(Level.SEVERE, null, ex);
//                System.out.println("err1");
//                JOptionPane.showMessageDialog(this, "ERROR FILE 3554");
////            JOptionPane.showMessageDialog(null, System.getProperty("user.dir"));
////            JOptionPane.showMessageDialog(this, ex);
//            } catch (DocumentException ex) {
//                Logger.getLogger(ConsultaPrecioFrame.class.getName()).log(Level.SEVERE, null, ex);
//                System.out.println("err2");
//                JOptionPane.showMessageDialog(this, "ERROR DOCUMENT 3557");
//            } catch (Exception ex) {
//                Logger.getLogger(ConsultaPrecioFrame.class.getName()).log(Level.SEVERE, null, ex);
//                System.out.println("err3");
//                JOptionPane.showMessageDialog(this, "ERROR EXCEPTION 3558");
//            }
//        }
//    }
//
//    private void generarFacturaPdf2(ComprobanteVenta iv, List<RenglonComprobanteVenta> rf) {
//        fecha_qr = sdf_qr.format(iv.getFecha());
//        String cui = clienteFactura.getCuit();
//        String pri = "";
//        String med = "";
//        String fin = "";
//        int lgo = cui.length();
//        if (lgo != 13) {
//            cui = "0000000000000" + cui;
//            int lgo1 = cui.length();
//            fin = cui.substring(lgo1 - 11, lgo1);
//        }
//        if (lgo > 11) {
//            pri = cui.substring(0, 2);
//            med = cui.substring(3, 11);
//            fin = cui.substring(12, 13);
//        }
////        99
//        if (clienteFactura.getCodigo().equals("1")) {
//            numeroDoc_qr = "0";
//        } else {
//            numeroDoc_qr = pri + med + fin;
//        }
//        puntoVenta_qr = iv.getNumeroSucursal().toString();
//        tipoComprobante_qr = iv.getTipoDoc().toString(); //CodigoTipoDoc().toString();
//        numeroComprobante_qr = iv.getNumeroFactura().toString();
//        String nc = df_matriz.format(iv.getNumeroFactura());
//        importe_qr = df.format(iv.getTotal());
//        tipoDoc_qr = clienteFactura.getTipo();
//        nroCae_qr = iv.getCae().toString();
//        String data = "{\"ver\":" + ver_qr
//                + ",\"fecha\":\"" + fecha_qr + "\""
//                + ",\"cuit\":" + cuit_qr
//                + ",\"ptoVta\":" + puntoVenta_qr
//                + ",\"tipoCmp\":" + tipoComprobante_qr
//                + ",\"nroCmp\":" + numeroComprobante_qr
//                + ",\"importe\":" + importe_qr.replace(",", ".")
//                + ",\"moneda\":\"" + moneda_qr + "\""
//                + ",\"ctz\":" + cotiz_qr
//                + ",\"tipoDocRec\":" + tipoDoc_qr
//                + ",\"nroDocRec\":" + numeroDoc_qr
//                + ",\"tipoCodAut\":\"" + tipoCodigoAutoriz_qr + "\""
//                + ",\"codAut\":" + nroCae_qr + "}";
//        System.out.println(data);
////        System.exit(0);
////        try {
////            generarQR(data, nc);
////        } catch (Exception ex) {
////            JOptionPane.showMessageDialog(this, "ERROR Nro. 2357 - QR");
////            return;
////        }
//
//        String code = clienteFactura.getCodigo();
//        //String numeroFactura = iv.getNumeroFactura().toString();
//        Cliente cli = null;
//        try {
//            cli = new ClienteService().getClienteByCodigo(code);
//        } catch (Exception ex) {
//            Logger.getLogger(ConsultaPrecioFrame.class.getName()).log(Level.SEVERE, null, ex);
//        }
////        int catIva = categoriaIva;
////        System.out.println(catIva);
////        System.exit(0);
//        if (tst == 0) {
//            try {
////                if (categoriaIva.equals(1) || categoriaIva.equals(2)) {
//////                File pdf = 
////                    new PDFBuilder2().armarFcA(cli, iv, rf);  //.armarF(cli, iv, rf);
//                new PDFBuilder2().armarFcX(cli, iv, rf);  //.armarF(cli, iv, rf);
//////                DesktopApi.open(pdf);
////                } else {
//////                File pdf = 
////                    new PDFBuilder2().armarFcB(cli, iv, rf);  //.armarF(cli, iv, rf);
//////                DesktopApi.open(pdf);
////                }
//                JOptionPane.showMessageDialog(this, "PDF GENERADO CORRECTAMENTE");
//            } catch (FileNotFoundException ex) {
//                Logger.getLogger(ConsultaPrecioFrame.class.getName()).log(Level.SEVERE, null, ex);
//                System.out.println("err1");
//                JOptionPane.showMessageDialog(this, "ERROR FILE 3554");
////            JOptionPane.showMessageDialog(null, System.getProperty("user.dir"));
////            JOptionPane.showMessageDialog(this, ex);
//            } catch (DocumentException ex) {
//                Logger.getLogger(ConsultaPrecioFrame.class.getName()).log(Level.SEVERE, null, ex);
//                System.out.println("err2");
//                JOptionPane.showMessageDialog(this, "ERROR DOCUMENT 3557");
//            } catch (Exception ex) {
//                Logger.getLogger(ConsultaPrecioFrame.class.getName()).log(Level.SEVERE, null, ex);
//                System.out.println("err3");
//                JOptionPane.showMessageDialog(this, "ERROR EXCEPTION 3558");
//            }
//        }
//    }
//    private void generarQR(String data, String numeroFactura) throws Exception {
//        String cadenaCodificada = Base64.getEncoder().encodeToString(data.getBytes());
//        BitMatrix matriz;
//        Writer writer = new QRCodeWriter();
//        try {
//            matriz = writer.encode(url_qr + cadenaCodificada, BarcodeFormat.QR_CODE, qrTamAncho, qrTamAlto);
//        } catch (WriterException e) {
//            e.printStackTrace(System.err);
//            JOptionPane.showMessageDialog(this, "ERROR GENERANDO QR");
//            return;
//        }
//        BufferedImage imagen = new BufferedImage(qrTamAncho,
//                qrTamAlto, BufferedImage.TYPE_INT_RGB);
//        for (int y = 0; y < qrTamAlto; y++) {
//            for (int x = 0; x < qrTamAncho; x++) {
//                int valor = (matriz.get(x, y) ? 0 : 1) & 0xff;
//                imagen.setRGB(x, y, (valor == 0 ? 0 : 0xFFFFFF));
//            }
//        }
//        //99
//        FileOutputStream qrCode;
//        //String nf_qr = numeroFactura;
//        qrCode = new FileOutputStream(ruta + numeroFactura + extension);
//        ImageIO.write(imagen, formato, qrCode);
//        qrCode.close();
//
//    }
}
