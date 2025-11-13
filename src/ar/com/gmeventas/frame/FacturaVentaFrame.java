package ar.com.gmeventas.frame;

import ar.com.gmeventas.entities.Cliente;
import ar.com.gmeventas.entities.ComprobanteVenta;
import ar.com.gmeventas.entities.Configuracion;
import ar.com.gmeventas.entities.CuentaCorrienteCliente;
import ar.com.gmeventas.entities.EstadoAfip;
import ar.com.gmeventas.entities.Producto;
import ar.com.gmeventas.entities.RenglonComprobanteVenta;
import ar.com.gmeventas.entities.TitularCuit;
import ar.com.gmeventas.main.Main2Frame;
import ar.com.gmeventas.services.ClienteService;
import ar.com.gmeventas.services.ComprobanteVentaService;
import ar.com.gmeventas.services.ConfiguracionService;
import ar.com.gmeventas.services.ProductoService;
import ar.com.gmeventas.services.TitularCuitService;
import ar.com.gmeventas.services.VentaService;
import ar.com.gmeventas.util.MyPrintable;
import ar.com.gmeventas.util.PDFBuilder2;
import ar.com.gmeventas.util.UtilCuentas;
import ar.com.gmeventas.util.UtilFacturas;
import ar.com.gmeventas.util.UtilFrame;
import ar.com.gmeventas.util.UtilImprime;
import ar.com.gmeventas.util.UtilProducto;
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
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.io.File;
import java.io.FileNotFoundException;

public class FacturaVentaFrame extends javax.swing.JFrame {

    public List<RenglonComprobanteVenta> renglonFactura = new ArrayList<RenglonComprobanteVenta>();
    private static final int qrTamAncho = 150;
    private Double saldo_final = 0.0;
    private Double saldo_cliente = 0.0;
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
    private List<Producto> productos;
//    private DefaultTableModel tabla = null;
    private Double totalFactura = 0.00;
    private Double totalImpuesto = 0.00;
    private Double totalIva = 0.00;
    private Double totalGravado = 0.00;
    private Double gravado = 0.00;
    private final Double noGravado = 0.00;
    private Double iva = 0.00;
    private Float porcentualIva = 21F;
    private Double impuesto = null;
    private Double totalLinea = 0.00;
//    private final Boolean tieneDto = false;
    private Cliente clienteSeleccionado;
    private Producto productoSeleccionado;
    private Float cantidad;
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
    private Double totalFinalFactura;
    private int tst = 0; // 1 esta en test - 2 Daniela tst - 0 PRESENTA AFIP

    public FacturaVentaFrame() {
        initComponents();

        limpiarCampos();
        bloquearCampos();
//        tabla = (DefaultTableModel) tablaFactura.getModel();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tablaFactura = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        codigoProductoTxt = new javax.swing.JTextField();
        codigoBarrasTxt = new javax.swing.JTextField();
        cantidadTxt = new javax.swing.JTextField();
        codigoTxt = new javax.swing.JTextField();
        razonSocialTxt = new javax.swing.JTextField();
        fechaTxt = new javax.swing.JTextField();
        ivaTxt = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        agregarBtn = new javax.swing.JButton();
        totalTxt = new javax.swing.JTextField();
        terminarBtn = new javax.swing.JButton();
        cancelarBtn = new javax.swing.JButton();
        buscarClienteBtn = new javax.swing.JButton();
        incorporarAFacturaBtn = new javax.swing.JButton();
        eliminarItemBtn = new javax.swing.JButton();
        buscarClienteXNombre = new javax.swing.JButton();
        buscarProductoXNombreBtn = new javax.swing.JButton();
        comboClientes = new javax.swing.JComboBox();
        comboProductos = new javax.swing.JComboBox();
        nombreClienteABuscarTxt = new javax.swing.JTextField();
        nombreProductoABuscarTxt = new javax.swing.JTextField();
        texto1PieFacturaTxt = new javax.swing.JTextField();
        texto2PieFacturaTxt = new javax.swing.JTextField();
        volverBtn = new javax.swing.JButton();
        nombreProductoConsultaTxt = new javax.swing.JTextField();
        precioProductoConsultaTxt = new javax.swing.JTextField();
        jLabel18 = new javax.swing.JLabel();
        cantidadItemsTxt = new javax.swing.JTextField();
        nuevaCantidadTxt = new javax.swing.JTextField();
        leerCantidadBtn = new javax.swing.JButton();
        grabarCantidadBtn = new javax.swing.JButton();
        leerPrecioBtn = new javax.swing.JButton();
        grabarPrecioBtn = new javax.swing.JButton();
        nuevoPrecioTxt = new javax.swing.JTextField();
        pdfChk = new javax.swing.JCheckBox();
        impreChk = new javax.swing.JCheckBox();
        jLabel3 = new javax.swing.JLabel();
        listaTxt = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        saldoTxt = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        total2Txt = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        importeDescuentoTxt = new javax.swing.JTextField();
        porcentajeTxt = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        finalFacturaTxt = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setTitle("COMPROBANTE VENTA");
        setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        tablaFactura.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Código", "Cant", "Detalle", "P.Unit", "Gravado", "Impuesto", "IVA", "dto.", "SubTotal", "Sug."
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.Object.class, java.lang.String.class, java.lang.Integer.class, java.lang.Integer.class, java.lang.Integer.class, java.lang.Integer.class, java.lang.Integer.class, java.lang.Integer.class, java.lang.Integer.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false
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
            tablaFactura.getColumnModel().getColumn(4).setPreferredWidth(25);
            tablaFactura.getColumnModel().getColumn(5).setPreferredWidth(25);
            tablaFactura.getColumnModel().getColumn(6).setPreferredWidth(25);
            tablaFactura.getColumnModel().getColumn(7).setPreferredWidth(20);
            tablaFactura.getColumnModel().getColumn(8).setPreferredWidth(30);
            tablaFactura.getColumnModel().getColumn(9).setPreferredWidth(20);
        }

        jLabel1.setText("Cliente:");

        jLabel2.setText("Iva:");

        jLabel4.setText("Fecha:");

        jLabel5.setText("Código:");

        jLabel6.setText("C.Barras:");

        jLabel7.setText("Cantidad:");

        codigoProductoTxt.setText("CODIGO P");
        codigoProductoTxt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                codigoProductoTxtKeyPressed(evt);
            }
        });

        codigoBarrasTxt.setText("COD BARRAS");
        codigoBarrasTxt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                codigoBarrasTxtKeyPressed(evt);
            }
        });

        cantidadTxt.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        cantidadTxt.setText("CANT");
        cantidadTxt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                cantidadTxtKeyPressed(evt);
            }
        });

        codigoTxt.setText("CODIGO");
        codigoTxt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                codigoTxtKeyPressed(evt);
            }
        });

        razonSocialTxt.setText("RAZON SOCIAL");

        fechaTxt.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        fechaTxt.setText("FECHA");
        fechaTxt.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                fechaTxtFocusLost(evt);
            }
        });
        fechaTxt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                fechaTxtKeyPressed(evt);
            }
        });

        ivaTxt.setText("IVA");

        jLabel8.setText("TOTAL FACTURA:");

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

        totalTxt.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        totalTxt.setForeground(new java.awt.Color(204, 0, 0));
        totalTxt.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        totalTxt.setText("TOTAL");

        terminarBtn.setText("Terminar Factura");
        terminarBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                terminarBtnActionPerformed(evt);
            }
        });

        cancelarBtn.setText("Cancelar Factura");
        cancelarBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cancelarBtnActionPerformed(evt);
            }
        });

        buscarClienteBtn.setText("Buscar");
        buscarClienteBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                buscarClienteBtnActionPerformed(evt);
            }
        });

        incorporarAFacturaBtn.setText("Incorporar a Factura");
        incorporarAFacturaBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                incorporarAFacturaBtnActionPerformed(evt);
            }
        });

        eliminarItemBtn.setText("Eliminar Item seleccionado");
        eliminarItemBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                eliminarItemBtnActionPerformed(evt);
            }
        });

        buscarClienteXNombre.setText("Buscar x nombre");
        buscarClienteXNombre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                buscarClienteXNombreActionPerformed(evt);
            }
        });

        buscarProductoXNombreBtn.setText("Buscar x nombre");
        buscarProductoXNombreBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                buscarProductoXNombreBtnActionPerformed(evt);
            }
        });

        comboClientes.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        comboClientes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                comboClientesActionPerformed(evt);
            }
        });
        comboClientes.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                comboClientesKeyPressed(evt);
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

        nombreClienteABuscarTxt.setText("NOMBRE CLIENTE A BUSCAR");
        nombreClienteABuscarTxt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                nombreClienteABuscarTxtKeyPressed(evt);
            }
        });

        nombreProductoABuscarTxt.setText("NOMBRE PRODUCTO A BUSCAR");
        nombreProductoABuscarTxt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                nombreProductoABuscarTxtKeyPressed(evt);
            }
        });

        texto1PieFacturaTxt.setText("TEXTO 1 PIE FACTURA");

        texto2PieFacturaTxt.setText("TEXTO 2 PIE FACTURA");

        volverBtn.setText("Volver");
        volverBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                volverBtnActionPerformed(evt);
            }
        });

        nombreProductoConsultaTxt.setText("NOMBRE PRODUCTO CONSULTA");

        precioProductoConsultaTxt.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        precioProductoConsultaTxt.setText("PRECIO PROD CONSU");

        jLabel18.setText("Cant. Items:");

        cantidadItemsTxt.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        cantidadItemsTxt.setText("Cantidad Items");

        nuevaCantidadTxt.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        nuevaCantidadTxt.setText("NUE CANT");

        leerCantidadBtn.setText("Leer Cantidad");
        leerCantidadBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                leerCantidadBtnActionPerformed(evt);
            }
        });

        grabarCantidadBtn.setText("Grabar Cantidad");
        grabarCantidadBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                grabarCantidadBtnActionPerformed(evt);
            }
        });

        leerPrecioBtn.setText("Leer Precio");
        leerPrecioBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                leerPrecioBtnActionPerformed(evt);
            }
        });

        grabarPrecioBtn.setText("Grabar Precio");
        grabarPrecioBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                grabarPrecioBtnActionPerformed(evt);
            }
        });

        nuevoPrecioTxt.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        nuevoPrecioTxt.setText("NUE PREC");
        nuevoPrecioTxt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                nuevoPrecioTxtKeyPressed(evt);
            }
        });

        pdfChk.setText("PDF");

        impreChk.setText("Impresora");

        jLabel3.setText("Lista:");

        listaTxt.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        listaTxt.setText("LISTA");

        jLabel9.setText("Saldo:");

        saldoTxt.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        saldoTxt.setText("SALDO");

        jLabel10.setText("Saldo Actual:");

        total2Txt.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        total2Txt.setForeground(new java.awt.Color(0, 153, 255));
        total2Txt.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        total2Txt.setText("TOTAL2");

        jLabel11.setText("Descuento:");

        importeDescuentoTxt.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        importeDescuentoTxt.setText("IMP. DESC.");

        porcentajeTxt.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        porcentajeTxt.setText("POR");
        porcentajeTxt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                porcentajeTxtKeyPressed(evt);
            }
        });

        jLabel12.setText("FINAL FACTURA:");

        finalFacturaTxt.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        finalFacturaTxt.setText("FINAL FC");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                .addComponent(jLabel1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(codigoTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(buscarClienteBtn)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(razonSocialTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 291, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jLabel4)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(fechaTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jLabel9))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel2)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(ivaTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 134, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jLabel3)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(listaTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(59, 59, 59)
                                .addComponent(nombreClienteABuscarTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 176, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(buscarClienteXNombre)
                                .addGap(17, 17, 17)))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(comboClientes, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGap(94, 94, 94))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(saldoTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(68, 68, 68)
                                .addComponent(volverBtn)
                                .addGap(0, 0, Short.MAX_VALUE))))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                .addGap(11, 11, 11)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(13, 13, 13)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(layout.createSequentialGroup()
                                                .addComponent(texto2PieFacturaTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 676, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(18, 18, 18)
                                                .addComponent(jLabel10)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(total2Txt, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addGroup(layout.createSequentialGroup()
                                                .addComponent(texto1PieFacturaTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 676, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(terminarBtn))))
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(layout.createSequentialGroup()
                                                .addGap(1, 1, 1)
                                                .addComponent(jLabel6)
                                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addGroup(layout.createSequentialGroup()
                                                        .addGap(8, 8, 8)
                                                        .addComponent(codigoProductoTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addGap(38, 38, 38)
                                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                            .addComponent(comboProductos, javax.swing.GroupLayout.PREFERRED_SIZE, 311, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                            .addComponent(nombreProductoConsultaTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                                                .addComponent(precioProductoConsultaTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 148, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                                    .addComponent(leerPrecioBtn)
                                                                    .addComponent(leerCantidadBtn))))
                                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                            .addGroup(layout.createSequentialGroup()
                                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                                .addComponent(jLabel11)
                                                                .addGap(29, 29, 29))
                                                            .addGroup(layout.createSequentialGroup()
                                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                                    .addGroup(layout.createSequentialGroup()
                                                                        .addComponent(nuevoPrecioTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                        .addGap(18, 18, 18)
                                                                        .addComponent(grabarPrecioBtn))
                                                                    .addGroup(layout.createSequentialGroup()
                                                                        .addComponent(nuevaCantidadTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                                        .addComponent(grabarCantidadBtn))))))
                                                    .addGroup(layout.createSequentialGroup()
                                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                            .addGroup(layout.createSequentialGroup()
                                                                .addGap(191, 191, 191)
                                                                .addComponent(nombreProductoABuscarTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                                .addComponent(buscarProductoXNombreBtn))
                                                            .addGroup(layout.createSequentialGroup()
                                                                .addGap(4, 4, 4)
                                                                .addComponent(codigoBarrasTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                        .addComponent(pdfChk)
                                                        .addGap(18, 18, 18)
                                                        .addComponent(impreChk))))
                                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                .addGroup(layout.createSequentialGroup()
                                                    .addComponent(incorporarAFacturaBtn)
                                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                    .addComponent(agregarBtn)
                                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                    .addComponent(eliminarItemBtn))
                                                .addComponent(jLabel5)
                                                .addGroup(layout.createSequentialGroup()
                                                    .addComponent(jLabel7)
                                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                    .addComponent(cantidadTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(cancelarBtn, javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addGroup(layout.createSequentialGroup()
                                                .addGap(16, 16, 16)
                                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addComponent(jLabel18)
                                                    .addComponent(jLabel8)
                                                    .addComponent(porcentajeTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addComponent(jLabel12))
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                        .addComponent(importeDescuentoTxt, javax.swing.GroupLayout.Alignment.TRAILING)
                                                        .addComponent(totalTxt, javax.swing.GroupLayout.DEFAULT_SIZE, 115, Short.MAX_VALUE)
                                                        .addComponent(cantidadItemsTxt, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                    .addComponent(finalFacturaTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))))))))
                        .addGap(19, 19, 19))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel4)
                    .addComponent(codigoTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(razonSocialTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(fechaTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(buscarClienteBtn)
                    .addComponent(volverBtn)
                    .addComponent(jLabel9)
                    .addComponent(saldoTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(ivaTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(buscarClienteXNombre)
                    .addComponent(comboClientes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(nombreClienteABuscarTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3)
                    .addComponent(listaTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 246, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(nombreProductoABuscarTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(buscarProductoXNombreBtn)
                    .addComponent(jLabel6)
                    .addComponent(codigoBarrasTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pdfChk)
                    .addComponent(impreChk)
                    .addComponent(jLabel8)
                    .addComponent(totalTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(comboProductos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(codigoProductoTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5)
                    .addComponent(jLabel18)
                    .addComponent(cantidadItemsTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(cantidadTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(nombreProductoConsultaTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel11)
                    .addComponent(importeDescuentoTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(porcentajeTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(precioProductoConsultaTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(leerCantidadBtn)
                    .addComponent(nuevaCantidadTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(grabarCantidadBtn)
                    .addComponent(jLabel12)
                    .addComponent(finalFacturaTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(agregarBtn)
                    .addComponent(eliminarItemBtn)
                    .addComponent(incorporarAFacturaBtn)
                    .addComponent(grabarPrecioBtn)
                    .addComponent(nuevoPrecioTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(leerPrecioBtn)
                    .addComponent(cancelarBtn))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(texto1PieFacturaTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(terminarBtn))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(texto2PieFacturaTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel10)
                    .addComponent(total2Txt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(31, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void buscarClienteBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buscarClienteBtnActionPerformed
        buscar();
        cancelarBtn.setEnabled(true);
    }//GEN-LAST:event_buscarClienteBtnActionPerformed

    private void cancelarBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cancelarBtnActionPerformed
        int escape = JOptionPane.showConfirmDialog(null, "Esta seguro de abandonar la factura?", "Atencion", JOptionPane.YES_NO_OPTION);
        // 0 = si; 1 = no
        if (escape == 0) {
            //guardarRepositorio();
            limpiarCampos();
            bloquearCampos();
            borrarTablaProductos();
            volverBtn.setEnabled(true);
            buscarClienteBtn.setEnabled(true);
            codigoTxt.requestFocus();
            leerCantidadBtn.setEnabled(false);
            nuevaCantidadTxt.setEnabled(false);
            nuevoPrecioTxt.setEnabled(false);
            nombreClienteABuscarTxt.setEnabled(true);
            buscarClienteXNombre.setEnabled(true);
            comboClientes.setEnabled(true);
        } else {
            incorporarAFacturaBtn.setEnabled(false);
            eliminarItemBtn.setEnabled(true);
            agregarBtn.setEnabled(true);
            agregarBtn.requestFocus();
            codigoBarrasTxt.setEnabled(false);
            codigoProductoTxt.setEnabled(false);
            cantidadTxt.setEnabled(true);
            nombreProductoABuscarTxt.setEnabled(false);
            comboProductos.setEnabled(false);
            grabarPrecioBtn.setEnabled(false);
            grabarCantidadBtn.setEnabled(false);
            nuevoPrecioTxt.setText("");
            nuevaCantidadTxt.setText("");
            nuevaCantidadTxt.setEnabled(true);
            nuevoPrecioTxt.setEnabled(true);
            leerPrecioBtn.setEnabled(true);
            leerCantidadBtn.setEnabled(true);
            terminarBtn.setEnabled(true);
            tablaFactura.setEnabled(true);
            //nombreProductoConsultaTxt.setEnabled(false);
        }
    }//GEN-LAST:event_cancelarBtnActionPerformed

    private void agregarBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_agregarBtnActionPerformed
        eliminarItemBtn.setEnabled(false);
        texto1PieFacturaTxt.setEnabled(false);
        texto2PieFacturaTxt.setEnabled(false);
        codigoBarrasTxt.setText("");
        cantidadTxt.setEditable(true);
        agregarProducto();
    }//GEN-LAST:event_agregarBtnActionPerformed

    private void incorporarAFacturaBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_incorporarAFacturaBtnActionPerformed
        if (!cantidadTxt.getText().isEmpty()) {
            if (!codigoBarrasTxt.getText().isEmpty()) {
                buscarProducto();
            } else {
                if (!codigoProductoTxt.getText().isEmpty()) {
                    buscarProducto();
                } else {
                    JOptionPane.showMessageDialog(this, "Ingrese Código Barras o Código producto");
                    codigoBarrasTxt.requestFocus();
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "Ingrese una cantidad");
            cantidadTxt.requestFocus();
        }
    }//GEN-LAST:event_incorporarAFacturaBtnActionPerformed

    private void buscarClienteXNombreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buscarClienteXNombreActionPerformed
        comboClientes.removeAllItems();
        comboClientes.addItem("");
        llenarComboClientes();
        comboClientes.addFocusListener(null);
        comboClientes.showPopup();
    }//GEN-LAST:event_buscarClienteXNombreActionPerformed

    private void comboClientesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_comboClientesActionPerformed
        if (evt.getModifiers() == 16) {
            if (comboClientes.getSelectedIndex() > 0) {
                nombreClienteABuscarTxt.setText("");
                try {
                    Integer seleccion = comboClientes.getSelectedIndex();
                    clienteSeleccionado = new ClienteService().getClientesByFiltro2(filtro).get(seleccion - 1);
                    codigoTxt.setText(clienteSeleccionado.getCodigo());
                    buscar();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Error - buscar cliente");
                    Logger.getLogger(FacturaVentaFrame.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
    }//GEN-LAST:event_comboClientesActionPerformed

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
                    productoSeleccionado = new ProductoService().getProductosActivosByFiltro(filtro).get(seleccion - 1);
                    codigoProductoTxt.setText(String.valueOf(productoSeleccionado.getCodigo()));
                    consultarProducto();
                    cantidadTxt.requestFocus();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Error - buscar producto");
                    Logger.getLogger(FacturaVentaFrame.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
    }//GEN-LAST:event_comboProductosActionPerformed

    private void terminarBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_terminarBtnActionPerformed
        int escape = 1; //JOptionPane.showConfirmDialog(null, "Quiere ingresar un texto antes de Imprimir?",
        //"Texto en el pie de Pedido",
        //JOptionPane.YES_NO_OPTION);
        if (escape == 0) {
            texto1PieFacturaTxt.setEnabled(true);
            texto2PieFacturaTxt.setEnabled(true);
            texto1PieFacturaTxt.requestFocus();
        } else {
            terminarBtn.setEnabled(false);
            terminarFactura();
        }
    }//GEN-LAST:event_terminarBtnActionPerformed

    private void volverBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_volverBtnActionPerformed
        volver();
    }//GEN-LAST:event_volverBtnActionPerformed

    private void codigoTxtKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_codigoTxtKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            if (!codigoTxt.getText().isEmpty()) {
                buscar();
                cancelarBtn.setEnabled(true);
            } else {
                nombreClienteABuscarTxt.requestFocus();
            }
        } else {
            if (evt.getKeyCode() == KeyEvent.VK_ESCAPE) {
                volver();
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
                codigoBarrasTxt.requestFocus();
            }
        } else {
            if (evt.getKeyCode() == KeyEvent.VK_ESCAPE) {
                int escape = JOptionPane.showConfirmDialog(null, "Esta seguro de abandonar la carga factura?", "Atencion", JOptionPane.YES_NO_OPTION);
                if (escape != 1) {
                    limpiarCampos();
                    bloquearCampos();
                    borrarTablaProductos();
                    volverBtn.setEnabled(true);
                    buscarClienteXNombre.setEnabled(true);
                    nombreClienteABuscarTxt.setEnabled(true);
                    comboClientes.setEnabled(true);
                    codigoTxt.requestFocus();
                } else {
                    codigoProductoTxt.setText("");
                    codigoProductoTxt.requestFocus();
                }
            }
        }
    }//GEN-LAST:event_codigoProductoTxtKeyPressed

    private void cantidadTxtKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_cantidadTxtKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            if (!cantidadTxt.getText().isEmpty()) {
                Long cax = Long.valueOf(cantidadTxt.getText());
                if (cax > 4000) {
                    cantidadTxt.setText("");
                    cantidadTxt.requestFocus();
                    return;
                }
                if (!codigoBarrasTxt.getText().isEmpty()) {
                    buscarProducto();
                } else {
                    if (!codigoProductoTxt.getText().isEmpty()) {
                        buscarProducto();
                    } else {
                        JOptionPane.showMessageDialog(this, "Ingrese Código Barras o Código producto");
                        codigoBarrasTxt.requestFocus();
                    }
                }
            } else {
                JOptionPane.showMessageDialog(this, "Ingrese una cantidad");
                cantidadTxt.requestFocus();
            }
        } else {
            if (evt.getKeyCode() == KeyEvent.VK_ESCAPE) {
                codigoBarrasTxt.setText("");
                codigoBarrasTxt.requestFocus();
            }
        }
    }//GEN-LAST:event_cantidadTxtKeyPressed

    private void eliminarItemBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_eliminarItemBtnActionPerformed
        int selectRow = tablaFactura.getSelectedRow();
        if (selectRow != -1) {
            int escape = JOptionPane.showConfirmDialog(null, "Esta seguro de Eliminar Item?", "Atencion", JOptionPane.YES_NO_OPTION);
            // 0 = si; 1 = no
            DefaultTableModel tabla = (DefaultTableModel) tablaFactura.getModel();
            if (escape == 0) {
                tabla.removeRow(selectRow);
                renglonFactura.remove(selectRow);
                calcularTotales();
                agregarBtn.requestFocus();
                if (nro > 0) {
                    terminarBtn.setEnabled(true);
                } else {
                    terminarBtn.setEnabled(false);
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un producto para eliminar");
        }
    }//GEN-LAST:event_eliminarItemBtnActionPerformed

    private void agregarBtnKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_agregarBtnKeyPressed
        eliminarItemBtn.setEnabled(false);
        texto1PieFacturaTxt.setEnabled(false);
        texto2PieFacturaTxt.setEnabled(false);
        codigoBarrasTxt.setText("");
        agregarProducto();
    }//GEN-LAST:event_agregarBtnKeyPressed

    private void nombreClienteABuscarTxtKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_nombreClienteABuscarTxtKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            if (!nombreClienteABuscarTxt.getText().isEmpty()) {
                comboClientes.removeAllItems();
                comboClientes.addItem("");
                llenarComboClientes();
                comboClientes.requestFocus();
                comboClientes.addFocusListener(null);
                comboClientes.showPopup();
            } else {
                codigoTxt.requestFocus();
            }
        }
    }//GEN-LAST:event_nombreClienteABuscarTxtKeyPressed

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

    private void codigoBarrasTxtKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_codigoBarrasTxtKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            if (!codigoBarrasTxt.getText().isEmpty()) {
                consultarProductoBarras();

            } else {
                nombreProductoABuscarTxt.requestFocus();
            }
        } else {
            if (evt.getKeyCode() == KeyEvent.VK_ESCAPE) {
                int escape = JOptionPane.showConfirmDialog(null, "Esta seguro de abandonar la factura?", "Atencion", JOptionPane.YES_NO_OPTION);
                if (escape == 0) {
                    limpiarCampos();
                    bloquearCampos();
                    borrarTablaProductos();
                    volverBtn.setEnabled(true);
                    codigoTxt.requestFocus();
                } else {
                    codigoProductoTxt.setText("");
                    codigoBarrasTxt.setText("");
                    codigoBarrasTxt.requestFocus();
                }
            }
        }
    }//GEN-LAST:event_codigoBarrasTxtKeyPressed

    private void leerCantidadBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_leerCantidadBtnActionPerformed
        int lin = tablaFactura.getSelectedRow();
        if (lin < 0) {
            JOptionPane.showMessageDialog(this, "ERROR Nro. 1004 - SELECCIONE UN PRODUCTO");
        } else {
            RenglonComprobanteVenta rf = renglonFactura.get(lin);
            nuevaCantidadTxt.setText(String.valueOf(rf.getCantidad().intValue()));
            leerCantidadBtn.setEnabled(false);
            grabarCantidadBtn.setEnabled(true);
            tablaFactura.setEnabled(false);
            agregarBtn.setEnabled(false);
            eliminarItemBtn.setEnabled(false);
            leerPrecioBtn.setEnabled(false);
            nuevaCantidadTxt.setEditable(true);
            nuevaCantidadTxt.setEnabled(true);
            terminarBtn.setEnabled(false);
            nuevaCantidadTxt.requestFocus();
        }
    }//GEN-LAST:event_leerCantidadBtnActionPerformed

    private void grabarCantidadBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_grabarCantidadBtnActionPerformed
        int lin = tablaFactura.getSelectedRow();
        if (lin < 0) {
            JOptionPane.showMessageDialog(this, "DEBE SELECCIONAR UNA LINEA PARA MODIFICARcANTIDAD");
            return;
        }
        if (!nuevaCantidadTxt.getText().isEmpty()) {
            cantidad = Float.valueOf(nuevaCantidadTxt.getText().replace(",", "."));
            RenglonComprobanteVenta rf = renglonFactura.get(lin);
            RenglonComprobanteVenta rcv = UtilFacturas.calcularLineaNuevCantidadCF(rf, cantidad);
            rf.setCantidad(cantidad);
            rf.setGravado(rcv.getGravado());
            rf.setImpuesto(rcv.getImpuesto());
            rf.setIva(rcv.getIva());
            rf.setTotal(rcv.getTotal());
            tablaFactura.setValueAt(df1.format(rcv.getCantidad()), lin, 1);
//            tablaFactura.setValueAt(df.format(rcv.getGravado()), lin, 4);
//                tablaFactura.setValueAt(df.format(impuesto), lin, 5);
//                tablaFactura.setValueAt(df.format(iva), lin, 6);
            tablaFactura.setValueAt(df.format(rcv.getTotal()), lin, 8);
            leerPrecioBtn.setEnabled(true);
            nuevoPrecioTxt.setEnabled(false);
            nuevaCantidadTxt.setEnabled(false);
            leerCantidadBtn.setEnabled(true);
            terminarBtn.setEnabled(true);
            eliminarItemBtn.setEnabled(true);
            agregarBtn.setEnabled(true);
            tablaFactura.setEnabled(true);
            agregarBtn.requestFocus();
            grabarCantidadBtn.setEnabled(false);
            nuevaCantidadTxt.setText("");
            calcularTotales();
        }

//        if (lin > -1) {
//            if (!nuevaCantidadTxt.getText().isEmpty()) {
//                leerCantidadBtn.setEnabled(true);
//                grabarCantidadBtn.setEnabled(false);
//                
//                Float cantidadAnterior = rf.getCantidad();
//                Float cant = Float.valueOf(nuevaCantidadTxt.getText());
//                rf.setCantidad(cant);
//                Double precioUnitario = rf.getGravado();
//                precioUnitario = precioUnitario / (1 + (porcentualIva / 100));
//                precioUnitario = UtilCuentas.getRedondearDouble(precioUnitario);
////                System.out.println(rf.getGravado());
////                System.out.println(precioUnitario);
////                System.exit(0);
//                Double impuestoUnitario = 0.0;
//                renglonFactura.set(lin, rf);
//                tablaFactura.setValueAt(cant.intValue(), lin, 1);
//
//                calcularLinea(cant, precioUnitario, impuestoUnitario.floatValue());
//
//                tablaFactura.setValueAt(df.format(precioFinal), lin, 3);
//                nuevaCantidadTxt.setText("");
//
//                rf.setGravado(gravado);
//                rf.setImpuesto(impuesto);
//                rf.setIva(iva);
//                rf.setTotal(totalLinea);
//                tablaFactura.setValueAt(df.format(gravado), lin, 4);
//                tablaFactura.setValueAt(df.format(impuesto), lin, 5);
//                tablaFactura.setValueAt(df.format(iva), lin, 6);
//                tablaFactura.setValueAt(df.format(totalLinea), lin, 8);
//                leerPrecioBtn.setEnabled(true);
//                nuevoPrecioTxt.setEnabled(true);
//                nuevaCantidadTxt.setEnabled(true);
//                leerCantidadBtn.setEnabled(true);
//                terminarBtn.setEnabled(true);
//                eliminarItemBtn.setEnabled(true);
//                agregarBtn.setEnabled(true);
//                tablaFactura.setEnabled(true);
//                agregarBtn.requestFocus();
//                calcularTotales();
//            } else {
//                JOptionPane.showMessageDialog(this, "Debe ingresar una cantidad");
//                nuevaCantidadTxt.requestFocus();
//            }
//        }
    }//GEN-LAST:event_grabarCantidadBtnActionPerformed

    private void leerPrecioBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_leerPrecioBtnActionPerformed
        int lin = tablaFactura.getSelectedRow();
        if (lin > -1) {
            RenglonComprobanteVenta rf = renglonFactura.get(lin);
            Float cant = rf.getCantidad();
            Double iva1 = rf.getIva() / cant;
            Double prec = rf.getGravado() / cant;
            Double impu = rf.getImpuesto() / cant;
            Double unitario = (iva1 + prec + impu);
            nuevoPrecioTxt.setEditable(true);
            nuevoPrecioTxt.setEnabled(true);
            nuevoPrecioTxt.setText(String.valueOf(df.format(unitario)));
            leerPrecioBtn.setEnabled(false);
            grabarPrecioBtn.setEnabled(true);
            nuevoPrecioTxt.requestFocus();
            tablaFactura.setEnabled(false);
            agregarBtn.setEnabled(false);
            eliminarItemBtn.setEnabled(false);
            leerCantidadBtn.setEnabled(false);
            nuevaCantidadTxt.setEnabled(false);
            terminarBtn.setEnabled(false);
            nuevoPrecioTxt.selectAll();
        }
    }//GEN-LAST:event_leerPrecioBtnActionPerformed

    private void comboClientesKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_comboClientesKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            if (comboClientes.getSelectedIndex() > 0) {
                nombreClienteABuscarTxt.setText("");
                try {
                    Integer seleccion = comboClientes.getSelectedIndex();
                    clienteSeleccionado = new ClienteService().getClientesByFiltro2(filtro).get(seleccion - 1);
                    codigoTxt.setText(clienteSeleccionado.getCodigo());
                    buscar();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Error - buscar cliente");
                    Logger.getLogger(FacturaVentaFrame.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
            comboClientes.removeAllItems();
        }
    }//GEN-LAST:event_comboClientesKeyPressed

    private void comboProductosKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_comboProductosKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            if (comboProductos.getSelectedIndex() > 0) {
                nombreProductoABuscarTxt.setText("");
                nombreProductoABuscarTxt.setEnabled(false);
                buscarProductoXNombreBtn.setEnabled(false);
                try {
                    Integer seleccion = comboProductos.getSelectedIndex();
                    productoSeleccionado = new ProductoService().getProductosActivosByFiltro(filtro).get(seleccion - 1);
                    codigoProductoTxt.setText(String.valueOf(productoSeleccionado.getCodigo()));
                    consultarProducto();
                    cantidadTxt.requestFocus();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Error - buscar producto");
                    Logger.getLogger(FacturaVentaFrame.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
    }//GEN-LAST:event_comboProductosKeyPressed

    private void grabarPrecioBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_grabarPrecioBtnActionPerformed
        int lin = tablaFactura.getSelectedRow();
        if (lin > -1) {
            RenglonComprobanteVenta rf = renglonFactura.get(lin);
            Float cant = rf.getCantidad();
            Double impuesto2 = rf.getImpuesto();
            Double impu = impuesto2 / cant;
            Double nuevoPrecio = Double.valueOf(nuevoPrecioTxt.getText().replace(",", "."));
            Double nuevoBruto = nuevoPrecio - impu;
            Double nuevoGrv = nuevoBruto / (1 + porcentualIva / 100);
            Double nuevoIva = nuevoBruto - nuevoGrv;
            System.out.println(impu);
            System.out.println(nuevoPrecio);
            System.out.println(nuevoBruto);
            System.out.println(nuevoGrv);
            System.out.println(nuevoIva);
//            System.exit(0);
            Double nuevoGrvPorCant = nuevoGrv * cant;
            Double nuevoIvaPorCant = nuevoIva * cant;
            rf.setGravado(nuevoGrvPorCant);
            rf.setIva(nuevoIvaPorCant);
            Double precioFinalUnitario = nuevoGrv + nuevoIva + impu;
            Double precioFinal2 = precioFinalUnitario * cant;
            rf.setDescuento(0.0);
            rf.setTotal(precioFinal2);

            tablaFactura.setValueAt(precioFinalUnitario, lin, 3);
            tablaFactura.setValueAt(0.0, lin, 4);
            tablaFactura.setValueAt(0.0, lin, 7);
            tablaFactura.setValueAt(rf.getTotal(), lin, 8);
            leerPrecioBtn.setEnabled(true);
            nuevoPrecioTxt.setEnabled(false);
            nuevoPrecioTxt.setText("");
            nuevaCantidadTxt.setEnabled(false);
            grabarPrecioBtn.setEnabled(false);
            leerCantidadBtn.setEnabled(true);
            terminarBtn.setEnabled(true);
            eliminarItemBtn.setEnabled(true);
            agregarBtn.setEnabled(true);
            tablaFactura.setEnabled(true);
            agregarBtn.requestFocus();
            calcularTotales();
        } else {
            JOptionPane.showMessageDialog(this, "SELECCIONE UN PRODUCTO PARA MODIFICAR PRECIO");
        }
    }//GEN-LAST:event_grabarPrecioBtnActionPerformed

    private void nuevoPrecioTxtKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_nuevoPrecioTxtKeyPressed
        if (evt.getKeyCode() != 8 && evt.getKeyCode() != 44) {
            if (!isNumeric(evt)) {
                JOptionPane.showMessageDialog(this, "Solo números");
                nuevoPrecioTxt.setText("");
                nuevoPrecioTxt.requestFocus();
            }
        }
    }//GEN-LAST:event_nuevoPrecioTxtKeyPressed

    private void fechaTxtKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_fechaTxtKeyPressed
        if (evt.getKeyCode() == 10) {
            if (!fechaTxt.getText().isEmpty()) {
//                try {
//                    fecha = sdf.parse(fechaTxt.getText());
//                } catch (ParseException ex) {
//                    Logger.getLogger(FacturaWebFrame.class.getName()).log(Level.SEVERE, null, ex);
//                }
                codigoTxt.requestFocus();
            }
        }
    }//GEN-LAST:event_fechaTxtKeyPressed

    private void porcentajeTxtKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_porcentajeTxtKeyPressed
        if (evt.getKeyCode() == 10) {
            calcularPorcentaje();
        }
    }//GEN-LAST:event_porcentajeTxtKeyPressed

    private void fechaTxtFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_fechaTxtFocusLost
        int largo = fechaTxt.getText().length();
        if (largo != 10) {
            JOptionPane.showMessageDialog(this, "ERROR EN FECHA");
            fechaTxt.setText(sdf.format(new Date()));
            fechaTxt.requestFocus();
        }
    }//GEN-LAST:event_fechaTxtFocusLost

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
            java.util.logging.Logger.getLogger(FacturaVentaFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FacturaVentaFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FacturaVentaFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FacturaVentaFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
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

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FacturaVentaFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton agregarBtn;
    private javax.swing.JButton buscarClienteBtn;
    private javax.swing.JButton buscarClienteXNombre;
    private javax.swing.JButton buscarProductoXNombreBtn;
    private javax.swing.JButton cancelarBtn;
    private javax.swing.JTextField cantidadItemsTxt;
    private javax.swing.JTextField cantidadTxt;
    private javax.swing.JTextField codigoBarrasTxt;
    private javax.swing.JTextField codigoProductoTxt;
    private javax.swing.JTextField codigoTxt;
    private javax.swing.JComboBox comboClientes;
    private javax.swing.JComboBox comboProductos;
    private javax.swing.JButton eliminarItemBtn;
    private javax.swing.JTextField fechaTxt;
    private javax.swing.JTextField finalFacturaTxt;
    private javax.swing.JButton grabarCantidadBtn;
    private javax.swing.JButton grabarPrecioBtn;
    private javax.swing.JTextField importeDescuentoTxt;
    private javax.swing.JCheckBox impreChk;
    private javax.swing.JButton incorporarAFacturaBtn;
    private javax.swing.JTextField ivaTxt;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton leerCantidadBtn;
    private javax.swing.JButton leerPrecioBtn;
    private javax.swing.JTextField listaTxt;
    private javax.swing.JTextField nombreClienteABuscarTxt;
    private javax.swing.JTextField nombreProductoABuscarTxt;
    private javax.swing.JTextField nombreProductoConsultaTxt;
    private javax.swing.JTextField nuevaCantidadTxt;
    private javax.swing.JTextField nuevoPrecioTxt;
    private javax.swing.JCheckBox pdfChk;
    private javax.swing.JTextField porcentajeTxt;
    private javax.swing.JTextField precioProductoConsultaTxt;
    private javax.swing.JTextField razonSocialTxt;
    private javax.swing.JTextField saldoTxt;
    private javax.swing.JTable tablaFactura;
    private javax.swing.JButton terminarBtn;
    private javax.swing.JTextField texto1PieFacturaTxt;
    private javax.swing.JTextField texto2PieFacturaTxt;
    private javax.swing.JTextField total2Txt;
    private javax.swing.JTextField totalTxt;
    private javax.swing.JButton volverBtn;
    // End of variables declaration//GEN-END:variables

    private void limpiarCampos() {
        getContentPane().setBackground(new java.awt.Color(0, 100, 0));
        this.setLocationRelativeTo(null);
        porcentajeTxt.setText("");
        finalFacturaTxt.setText("");
        importeDescuentoTxt.setText("");
        listaTxt.setText("");
        pdfChk.setSelected(true);
        pdfChk.setVisible(false);
        impreChk.setSelected(true);
        texto1PieFacturaTxt.setText("");
        texto2PieFacturaTxt.setText("");
        ivaTxt.setText("");
        codigoBarrasTxt.setText("");
        codigoProductoTxt.setText("");
        codigoTxt.setText("");
        fechaTxt.setText("");
        razonSocialTxt.setText("");
        cantidadTxt.setText("");
        totalTxt.setText("");
        totalTxt.setText("0.00");
        comboClientes.removeAllItems();
        comboClientes.addItem("");
        comboProductos.removeAllItems();
        comboProductos.addItem("");
        nombreClienteABuscarTxt.setText("");
        nombreProductoABuscarTxt.setText("");
        cantidadAtadosMassalin = 0;
        cantidadAtadosNobleza = 0;
        nombreProductoConsultaTxt.setText("");
        precioProductoConsultaTxt.setText("");
        cantidadItemsTxt.setText("");
        nuevaCantidadTxt.setText("");
        nuevoPrecioTxt.setText("");
        nuevoPrecioTxt.setEnabled(false);
        saldoTxt.setText("");
        total2Txt.setText("");
        fechaTxt.requestFocus();
    }

    private void bloquearCampos() {
        agregarBtn.setEnabled(false);
        cancelarBtn.setEnabled(false);
        terminarBtn.setEnabled(false);
        incorporarAFacturaBtn.setEnabled(false);
        buscarProductoXNombreBtn.setEnabled(false);
        eliminarItemBtn.setEnabled(false);
        ivaTxt.setEditable(false);
        codigoBarrasTxt.setEnabled(false);
        codigoTxt.setEnabled(true);
        codigoTxt.setEditable(true);
        codigoProductoTxt.setEnabled(false);
        fechaTxt.setText(sdf.format(new Date()));
        fechaTxt.setEditable(true);
        razonSocialTxt.setEditable(false);
        cantidadTxt.setEnabled(false);
        totalTxt.setEnabled(false);
        nombreProductoABuscarTxt.setEnabled(false);
        nombreProductoConsultaTxt.setEnabled(false);
        comboProductos.setEnabled(false);
        precioProductoConsultaTxt.setEnabled(false);
        cantidadItemsTxt.setEnabled(false);
        texto1PieFacturaTxt.setEnabled(false);
        texto2PieFacturaTxt.setEnabled(false);
        nuevaCantidadTxt.setEditable(true);
//        nuevaCantidadTxt.setEnabled(false);
        leerCantidadBtn.setEnabled(false);
        grabarCantidadBtn.setEnabled(false);
        leerPrecioBtn.setEnabled(false);
        grabarPrecioBtn.setEnabled(false);
    }

    private void llenarComboClientes() {
        filtro = nombreClienteABuscarTxt.getText();
        List<Cliente> clientes = null;
        try {
            clientes = new ClienteService().getClientesByFiltro2(filtro);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error - leyendo Clientes");
            Logger.getLogger(FacturaVentaFrame.class.getName()).log(Level.SEVERE, null, ex);
        }
        DefaultComboBoxModel model = (DefaultComboBoxModel) comboClientes.getModel();
        if (clientes != null && !clientes.isEmpty()) {
            for (Cliente cli : clientes) {
                model.addElement(cli.getRazonSocial());
            }
            comboClientes.setModel(model);
        }
    }

    private void llenarComboProductos() {
        filtro = nombreProductoABuscarTxt.getText();
        productos = new ArrayList<>();
        try {
            productos = new ProductoService().getProductosActivosByFiltro(filtro);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error - leyendo Productos");
            Logger.getLogger(FacturaVentaFrame.class.getName()).log(Level.SEVERE, null, ex);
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
            Logger.getLogger(FacturaVentaFrame.class.getName()).log(Level.SEVERE, null, ex);
        }
        fecha = new Date();
        try {
            fecha = sdf.parse(fechaTxt.getText());
        } catch (ParseException ex) {
            JOptionPane.showMessageDialog(this, "ERROR Nro. 1385 - FECHA");
            return;
        }
        Integer codigo = Integer.valueOf(codigoTxt.getText());
        if (codigo > 1 && codigo < 200) {
            codigoTxt.setText("");
            nombreClienteABuscarTxt.requestFocus();
            return;
        }
        try {
            clienteFactura = new ClienteService().getClienteByCodigo(codigoTxt.getText());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error - cliente");
            Logger.getLogger(FacturaVentaFrame.class.getName()).log(Level.SEVERE, null, ex);
        }
        if (clienteFactura != null) {
            String nroDoc = clienteFactura.getCuit();
            Integer tipDoc = Integer.valueOf(clienteFactura.getTipo());
            Integer catIva = clienteFactura.getCategoriaDeIva();
            if (clienteFactura.getSaldo() != null) {
                saldo_cliente = clienteFactura.getSaldo();
            } else {
                saldo_cliente = 0.0;
            }
            Integer resu = UtilFrame.controlDocumento(nroDoc, tipDoc, catIva);
            if (!resu.equals(0)) {
                JOptionPane.showMessageDialog(this, "ERROR EN CATEGORIA CLIENTE");
                return;
            }
            fechaTxt.setText(sdf.format(fecha));
//            if (clienteFactura.getCuit().length() != 13) {
//                String tip = clienteFactura.getTipo();
//                Integer tipx = Integer.valueOf(tip);
//                System.out.println(clienteFactura.getCuit());
//                System.out.println(tipx);
//                System.out.println(categoriaIva);
//                System.exit(0);
//                int resu = UtilFrame.controlDocumento(clienteFactura.getCuit(), tipx, categoriaIva);
//                if(resu != 0){
//                    return;
//                }
//            }

            razonSocialTxt.setText(clienteFactura.getRazonSocial());
            saldoTxt.setText(df.format(saldo_cliente));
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
            if (clienteFactura.getCategoriaDeIva() != null) {
                switch (categoriaIva) {
                    case 1:
                        ivaTxt.setText("Resp. Inscripto");
                        break;
                    case 2:
                        ivaTxt.setText("Monotributo");
                        break;
                    case 3:
                        ivaTxt.setText("Exento");
                        break;
                    case 4:
                        ivaTxt.setText("Consumidor Final");
                        break;
//                    case 5:
//                        ivaTxt.setText("Cons.Final DNI");
//                        break;
                    default:
                        ivaTxt.setText("Consumidor Final");
                }
            } else {
                ivaTxt.setText("Consumidor Final");
                categoriaIva = 4;
            }
            if (clienteFactura.getSaldo() != null) {
                saldoCliente = clienteFactura.getSaldo();
            } else {
                saldoCliente = 0.0;
            }
            agregarBtn.setEnabled(true);
            buscarClienteBtn.setEnabled(false);
            volverBtn.setEnabled(false);
            cancelarBtn.setEnabled(true);
            buscarClienteXNombre.setEnabled(false);
            nombreClienteABuscarTxt.setEnabled(false);
            comboClientes.setEnabled(false);
            nombreProductoConsultaTxt.setEditable(false);
            precioProductoConsultaTxt.setEditable(false);
            codigoTxt.setEditable(false);
            totalTxt.setEnabled(true);
            totalTxt.setEditable(false);
            leerCantidadBtn.setEnabled(false);
            leerPrecioBtn.setEnabled(false);
            nuevaCantidadTxt.setEditable(true);
            nuevoPrecioTxt.setEditable(false);
            agregarProducto();
        } else {
            JOptionPane.showMessageDialog(this, "Error - cliente no existe");
            buscarClienteBtn.setEnabled(true);
            codigoTxt.requestFocus();
        }
    }

    private void terminarFactura() {
        // presentacion web
        sucursalFacturaPapel = "5";
        if (categoriaIva.equals(1) || categoriaIva.equals(2)) {
            letraFacturaPapel = "C"; //A
        } else {
            letraFacturaPapel = "C"; //B
        }
        Double totalFacturaEnFrame = Double.valueOf(finalFacturaTxt.getText().replace(",", "."));
        ComprobanteVenta ivaVentas = new ComprobanteVenta();
        Long caeLong = 0L;
        Date caeVencim = new Date();
//        JOptionPane.showMessageDialog(this, "ANTES DE TEST");
//        Integer numf = 234;
        if (tst == 0) {
            // asignar cae AFIP
            EstadoAfip ea; //                    String cuitCliente = cliente.getCuit();
            TitularCuit titular;
            titular = new TitularCuitService().getTitular();
//            IvaVentas ivaVentas = new IvaVentas();
            ComprobanteVenta uiv;
            try {
                uiv = new ComprobanteVentaService().getUltimaFactura();
            } catch (Exception ex) {
//                JOptionPane.showMessageDialog(this, "ERROR Nro. 1496 - ULTIMA FACTURA");
                uiv = null;
//                return;
            }
            if (uiv != null) {
                numeroFactura = uiv.getNumeroFactura() + 1;
            } else {
                numeroFactura = 1;
            }
            Calendar now = Calendar.getInstance();
            int hora = now.get(Calendar.HOUR_OF_DAY);
            int minuto = now.get(Calendar.MINUTE);
            ivaVentas.setExento(0.0);
            ivaVentas.setFecha(fecha);
            ivaVentas.setHora(hora);
            ivaVentas.setMinuto(minuto);
            ivaVentas.setIva(0.0);
            ivaVentas.setLetra("X");
            ivaVentas.setLetraReferencia("X");
            ivaVentas.setNoGravado(0.0);
            ivaVentas.setNumeroFacturaReferencia(0);
            ivaVentas.setNumeroSucursalReferencia(0);
            ivaVentas.setTipoDoc(11);
            ivaVentas.setTotal(totalFinalFactura);
            ivaVentas.setGravado(totalFacturaEnFrame);
            ivaVentas.setImpuesto(0.0);
            ivaVentas.setNumeroFactura(numeroFactura);
            ivaVentas.setNumeroSucursal(5);
//                    99
// XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX
// XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX
            for (RenglonComprobanteVenta r : renglonFactura) {
                r.setComprobanteVenta(ivaVentas);
            }
//            System.out.println(clienteFactura);
//            System.out.println(titular);
//            System.out.println(ivaVentas);
//            try {
            ea = new EstadoAfip();
            ea.setFechaVtoCae(new Date());
//                        //UtilAfip.enviarFacturaMonotributo2(clienteFactura, titular, ivaVentas);
//            } catch (Exception ex) {
////                        Logger.getLogger(FacturarFrame.class.getName()).log(Level.SEVERE, null, ex);
//                JOptionPane.showMessageDialog(this, "ERROR 973");
//                return;
//            }
            ea.setCae(4712L);
            ea.setEstado("A");
            ea.setNumeroFactura(numeroFactura);
            String respuesta = "A";
//                    if (respuesta.equals("A")) {
            caeLong = 4712L;
            caeVencim = ea.getFechaVtoCae();
//            numf = numeroFactura;

        }

        // fin presentacion web
//        IvaVentas ivaVentas = new IvaVentas();
        String codigo = clienteFactura.getCodigo();
        try {
            clienteFactura = new ClienteService().getClienteByCodigo(codigo);
        } catch (Exception ex) {
            Logger.getLogger(FacturaVentaFrame.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(this, "ERROR 1728 - CLIENTE");
            return;
        }
        saldoCliente = clienteFactura.getSaldo();
        saldoCliente += totalFinalFactura;
        clienteFactura.setSaldo(saldoCliente);
//        JOptionPane.showMessageDialog(this, "AQUI CLIENTE");

        Long id = 1L;
        try {
            config = new ConfiguracionService().getFacturas(id);
        } catch (Exception ex) {
            Logger.getLogger(FacturaVentaFrame.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(this, "ERROR 1741 - CONFIGURACION");
            return;
        }
        if (categoriaIva.equals(1) || categoriaIva.equals(2)) {
            ivaVentas.setTipoDoc(11);
            letraFacturaPapel = "X";
//          es inscripto
            sucursalFactura = config.getSucursalC();
//            numeroFactura = config.getNumeroFacturaC();
//            numeroFactura += 1;
            config.setNumeroComprobanteVenta(numeroFactura);

        } else {
            ivaVentas.setTipoDoc(11);
            letraFacturaPapel = "X";
//          el resto de las categorias

//            numeroFactura = config.getNumeroFacturaC();
//            numeroFactura += 1;
            config.setNumeroComprobanteVenta(numeroFactura);
            numeroFacturaPapel = dfn.format(numeroFactura);

        }
        if (porcentajeTxt.getText().isEmpty()) {
            ivaVentas.setDescuentoGlobal(0.0);
        } else {
            if (porcentajeTxt.getText().equals("0")) {
                ivaVentas.setDescuentoGlobal(0.0);
            } else {
                ivaVentas.setDescuentoGlobal(totalFactura - totalFinalFactura);
            }
        }
        sucursalFactura = config.getSucursalC();
        ivaVentas.setCliente(clienteFactura);

        sucursalFacturaPapel = dfs.format(sucursalFactura);
        ivaVentas.setExento(0.0);
//        99;
//        String respuesta = ea.getEstado();
//                    if (respuesta.equals("A")) {
//        caeLong = ea.getCae();
//        caeVencim = ea.getFechaVtoCae();
//        numf = ea.getNumeroFactura();
        ivaVentas.setFecha(fecha);

//        try {
        ivaVentas.setFechaCae(caeVencim);
//        } catch (ParseException ex) {
//            ivaVentas.setFechaCae(fecha);
//        }
        ivaVentas.setCae(caeLong);
//        ivaVentas.setNumeroFactura(numf);
//        ivaVentas.setGravado(totalGravado);
//        ivaVentas.setImpuesto(totalImpuesto);
//        ivaVentas.setIva(totalIva);
        ivaVentas.setNoGravado(0.0);
//        ivaVentas.setTotal(totalFactura);
        ivaVentas.setLetra(letraFacturaPapel);
        ivaVentas.setNumeroSucursal(Integer.valueOf(sucursalFacturaPapel));
        ivaVentas.setNumeroFactura(Integer.valueOf(numeroFacturaPapel));
//        try {
//            new IvaVentasBO().saveIvaVentas(ivaVentas);
//        } catch (Exception ex) {
//            Logger.getLogger(FacturaFrame.class.getName()).log(Level.SEVERE, null, ex);
//        }
        for (RenglonComprobanteVenta reFa : renglonFactura) {
            reFa.setComprobanteVenta(ivaVentas);
            Integer cod = reFa.getProducto().getCodigo();
            try {
                producto = new ProductoService().getProductoByCodigo(cod);
            } catch (Exception ex) {
                Logger.getLogger(FacturaVentaFrame.class.getName()).log(Level.SEVERE, null, ex);
            }
            if (producto.getImpuesto() > 0F) {
                Float stock = 0F;
                if (producto.getStock() != null) {
                    stock = producto.getStock();
                } else {
                    stock = 0F;
                }
                reFa.setProducto(producto);
                stock -= reFa.getCantidad();
                producto.setStock(stock);
//            try {
//                new RenglonFacturaService().saveRenglon(rf);
//            } catch (Exception ex) {
//                Logger.getLogger(FacturaFrame.class.getName()).log(Level.SEVERE, null, ex);
//            }

            }
        }
//        JOptionPane.showMessageDialog(this, "PASO PREVIO 1664");

//        JOptionPane.showMessageDialog(this, "EPA LLEGUÉ");
        CuentaCorrienteCliente ccc = new CuentaCorrienteCliente();
        ccc.setCliente(clienteFactura);
        ccc.setComprobante(ivaVentas);
        ccc.setFecha(fecha);
        ccc.setDebe(totalFinalFactura);
        ccc.setHaber(0.0);
        ccc.setTipoComprobante("FC");
        ccc.setSaldo(saldoCliente);
        try {
            Integer estado = new VentaService().grabarComprobanteCompleto(clienteFactura, config,
                    ivaVentas, renglonFactura, ccc);
        } catch (Exception ex) {
            Logger.getLogger(FacturaVentaFrame.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(this, "ERROR 1713 - GRABAR CUENTA CORRIENTE");
            return;
        }
//        System.exit(0);
//        if (pdfChk.isSelected()) {
//            generarFacturaPdf(ivaVentas, renglonFactura);
//        }
//        String letra = ivaVentas.getLetra();
        UtilFacturas.generaTicketX(ivaVentas);
        if (impreChk.isSelected()) {
//            if (letra.equals("C")) {
//                UtilFacturas.generaTicketA(ivaVentas);
//            } else {

//            }
            UtilImprime.imprimeTxt();
//            PrinterJob pj = PrinterJob.getPrinterJob();
//            PageFormat pf = pj.defaultPage();
//            Paper paper = new Paper();
//            double margin = 8;
//            paper.setImageableArea(margin, margin, paper.getWidth() - margin * 2, paper.getHeight() - margin * 2);
//            pf.setPaper(paper);
//            MyPrintable mp = new MyPrintable();
//            pj.setPrintable(mp, pf);
//            try {
//                pj.print();
//            } catch (PrinterException e) {
//                System.out.println(e);
//            }
        }

//        generarFactura();
        IngresarCobranzaFrame icf = new IngresarCobranzaFrame(clienteFactura, 2);
        icf.setVisible(true);
        this.dispose();
//        volver();
    }

    private void generarFactura() {
        renglones = new String[maxNro];
        textoFacturaPapel = "FACTURA";
        fechaFacturaPapel = sdf.format(fecha);
        clienteFacturaPapel = razonSocialTxt.getText();
        codigoClienteFacturaPapel = clienteFactura.getDomicilio().getNumero();
        direccionFacturaPapel = clienteFactura.getDomicilio().getCalle() + " " + clienteFactura.getDomicilio().getNumero() + " - " + clienteFactura.getDomicilio().getLocalidad();
        cuitFacturaPapel = clienteFactura.getCuit();
        String condVta = "";
        Date fechaVto = fecha;
        Calendar cal = new GregorianCalendar();
        cal.setTime(fecha);
        if (clienteFactura.getFormaDePago().equals(1)) {
            condVta = "CONTADO               ";
        }
        if (clienteFactura.getFormaDePago().equals(2)) {
            condVta = "7 DIAS F.F            ";
            cal.add(Calendar.DATE, 7);
            fechaVto = cal.getTime();
        }
        if (clienteFactura.getFormaDePago().equals(3)) {
            condVta = "14 DIAS F.F.          ";
            cal.add(Calendar.DATE, 14);
            fechaVto = cal.getTime();
        }
        if (clienteFactura.getFormaDePago().equals(4)) {
            condVta = "OTRO                  ";
            fechaVto = null;
        }
        condicionVentaFacturaPapel = condVta;
        String catego = "";
        if (categoriaIva.equals(1)) {
            catego = "Responsable Inscripto       ";
        }
        if (categoriaIva.equals(2)) {
            catego = "Monotributo                 ";
        }
        if (categoriaIva.equals(3)) {
            catego = "Exento                      ";
        }
        if (categoriaIva.equals(4)) {
            catego = "Consumidor Final            ";
        }
        if (categoriaIva.equals(5)) {
            catego = "Consumidor Final            ";
        }
        inscripcionClienteFacturaPapel = catego;
        if (categoriaIva.equals(1) || categoriaIva.equals(2)) {
            nombresColumnaFacturaPapel = "  IT CANT                   DETALLE                    P.UNIT.   GRAVADO      IVA       IMP.     TOTAL     SUG";
            //mbresColumnaFacturaPapel = "  IT CANT                   DETALLE                     P.UNIT.     DESC.    GRAVADO      IVA       IMP.    TOTAL      SUG";
        } else {
            //                                    1         2         3         4         5         6         7         8         9        10
            //                           1234567890123456789012345678901234567890123456789012345678901234567890123456789012345678901234567890
            nombresColumnaFacturaPapel = "  IT CANT                   DETALLE                     P.UNIT.          TOTAL           SUG";
        }
        DecimalFormat df = new DecimalFormat("#0.00");
        int maxTabla = tablaFactura.getRowCount();
        for (int r = 0; r < maxNro; r++) {
            if (r < maxTabla) {
                String str0 = String.valueOf(r + 1);
                int largo = str0.length();
                if (largo < 2) {
                    renglones[r] = " " + str0 + " ";
                } else {
                    renglones[r] = str0 + " ";
                }

                str0 = tablaFactura.getValueAt(r, 1).toString();
                largo = str0.length();
                if (largo == 1) {
                    renglones[r] = renglones[r] + "   " + str0;
                }
                if (largo == 2) {
                    renglones[r] = renglones[r] + "  " + str0;
                }
                if (largo == 3) {
                    renglones[r] = renglones[r] + " " + str0;
                }
                if (largo == 4) {
                    renglones[r] = renglones[r] + str0;
                }
                str0 = tablaFactura.getValueAt(r, 2).toString();
                String espacio = " ";
                largo = str0.length();
                if (largo > 42) {
                    str0 = str0.substring(0, 42);
                    tablaFactura.setValueAt(str0, r, 2);
                } else {
                    for (int l = largo; l < 42; l++) {
                        espacio += " ";
                    }
                }
                renglones[r] = renglones[r] + "  " + tablaFactura.getValueAt(r, 2) + espacio;
                if (!categoriaIva.equals(1) && !categoriaIva.equals(2)) {
//                  aqui detalle de importes no inscripto en IVA           *****
// Precio Unitario
                    str0 = tablaFactura.getValueAt(r, 3).toString();
                    str0 = str0.replace(",", ".");
                    Double doble = Double.valueOf(str0);
                    largo = doble.intValue();
                    espacio = "      ";
                    largo = String.valueOf(largo).length();
                    espacio = espacio.substring(largo);
                    renglones[r] = renglones[r] + espacio + df.format(doble) + "      ";
// Descuento
//                    str0 = tablaFactura.getValueAt(r, 7).toString();
//                    str0 = str0.replace(",", ".");
//                    doble = Double.valueOf(str0);
//                    largo = doble.intValue();
//                    espacio = "     ";
//                    largo = String.valueOf(largo).length();
//                    espacio = espacio.substring(largo);
//                    renglones[r] = renglones[r] + espacio + df.format(doble) + " ";
// Importet
//                    str0 = tablaFactura.getValueAt(r, 8).toString();
//                    str0 = str0.replace(",", ".");
//                    Double calculo = Double.valueOf(str0);
//                    str0 = tablaFactura.getValueAt(r, 8).toString();
//                    str0 = str0.replace(",", ".");
//                    Double calculo = Double.valueOf(str0);
//                    str0 = String.valueOf(calculo);
//                    doble = Double.valueOf(str0);
//                    largo = doble.intValue();
//                    espacio = "      ";
//                    largo = String.valueOf(largo).length();
//                    espacio = espacio.substring(largo);
//                    renglones[r] = renglones[r] + espacio + df.format(doble) + " ";
// Impuesto
//                    str0 = tablaFactura.getValueAt(r, 5).toString();
//                    str0 = str0.replace(",", ".");
//                    doble = Double.valueOf(str0);
//                    largo = doble.intValue();
//                    espacio = "       ";
//                    largo = String.valueOf(largo).length();
//                    espacio = espacio.substring(largo);
//                    renglones[r] = renglones[r] + espacio + df.format(doble) + " ";
//  Total linea
                    str0 = tablaFactura.getValueAt(r, 8).toString();
                    str0 = str0.replace(",", ".");
                    doble = Double.valueOf(str0);
                    largo = doble.intValue();
                    espacio = "      ";
                    largo = String.valueOf(largo).length();
                    espacio = espacio.substring(largo);
                    renglones[r] = renglones[r] + espacio + df.format(doble) + "  ";
// Sugerido
                    str0 = tablaFactura.getValueAt(r, 9).toString();
                    str0 = str0.replace(",", ".");
                    doble = Double.valueOf(str0);
                    largo = doble.intValue();
                    espacio = "      ";
                    largo = String.valueOf(largo).length();
                    espacio = espacio.substring(largo);
                    renglones[r] = renglones[r] + espacio + df.format(doble) + " ";
                } else {
                    // aqui detalle importes inscripto
// Precio Unitario
                    str0 = tablaFactura.getValueAt(r, 3).toString();
                    str0 = str0.replace(",", ".");
                    Double doble = Double.valueOf(str0);
                    largo = doble.intValue();
                    espacio = "      ";
                    largo = String.valueOf(largo).length();
                    espacio = espacio.substring(largo);
                    renglones[r] = renglones[r] + espacio + df.format(doble) + " ";
// Descuento
//                    str0 = tablaFactura.getValueAt(r, 7).toString();
//                    str0 = str0.replace(",", ".");
//                    doble = Double.valueOf(str0);
//                    largo = doble.intValue();
//                    espacio = "     ";
//                    largo = String.valueOf(largo).length();
//                    espacio = espacio.substring(largo);
//                    renglones[r] = renglones[r] + espacio + df.format(doble) + " ";
// Gravado
                    str0 = tablaFactura.getValueAt(r, 4).toString();
                    str0 = str0.replace(",", ".");
                    doble = Double.valueOf(str0);
                    largo = doble.intValue();
                    espacio = "      ";
                    largo = String.valueOf(largo).length();
                    espacio = espacio.substring(largo);
                    renglones[r] = renglones[r] + espacio + df.format(doble) + " ";
// Iva
                    str0 = tablaFactura.getValueAt(r, 6).toString();
                    str0 = str0.replace(",", ".");
                    doble = Double.valueOf(str0);
                    largo = doble.intValue();
                    espacio = "     ";
                    largo = String.valueOf(largo).length();
                    espacio = espacio.substring(largo);
                    renglones[r] = renglones[r] + espacio + df.format(doble) + " ";
// Impuesto
                    str0 = tablaFactura.getValueAt(r, 5).toString();
                    str0 = str0.replace(",", ".");
                    doble = Double.valueOf(str0);
                    largo = doble.intValue();
                    espacio = "       ";
                    largo = String.valueOf(largo).length();
                    espacio = espacio.substring(largo);
                    renglones[r] = renglones[r] + espacio + df.format(doble) + " ";
//  Total linea
                    str0 = tablaFactura.getValueAt(r, 8).toString();
                    str0 = str0.replace(",", ".");
                    doble = Double.valueOf(str0);
                    largo = doble.intValue();
                    espacio = "      ";
                    largo = String.valueOf(largo).length();
                    espacio = espacio.substring(largo);
                    renglones[r] = renglones[r] + espacio + df.format(doble) + " ";
// Sugerido
                    str0 = tablaFactura.getValueAt(r, 9).toString();
                    str0 = str0.replace(",", ".");
                    doble = Double.valueOf(str0);
                    largo = doble.intValue();
                    espacio = "      ";
                    largo = String.valueOf(largo).length();
                    espacio = espacio.substring(largo);
                    renglones[r] = renglones[r] + espacio + df.format(doble) + " ";
                }
            } else {
                // agregar renglon en blanco
                renglones[r] = " ";
            }
        }
// Saldo Cliente
        String str0 = String.valueOf(saldoCliente - totalFactura);
        str0 = str0.replace(",", ".");
        Double doble = Double.valueOf(str0);
        int largo = doble.intValue();
        String espacio = "          ";
        largo = String.valueOf(largo).length();
        espacio = espacio.substring(largo);
// Total Factura
        str0 = String.valueOf(totalFactura);
        str0 = str0.replace(",", ".");
        doble = Double.valueOf(str0);
        largo = doble.intValue();
        espacio = "        ";
        largo = String.valueOf(largo).length();
        espacio = espacio.substring(largo);
        importeTotalFacturaPapel = espacio + df.format(doble);
// Linea Totales
        if (!categoriaIva.equals(1) && !categoriaIva.equals(2)) {
            str0 = String.valueOf(totalImpuesto);
            str0 = str0.replace(",", ".");
            doble = Double.valueOf(str0);
            largo = doble.intValue();
            espacio = "                         ";
            largo = String.valueOf(largo).length();
            espacio = espacio.substring(largo);
            lineaTotalesFacturaPapel = espacio + df.format(doble);
//            lineaTotalesFacturaPapel = espacio;
        } else {
            str0 = String.valueOf(totalGravado);
            str0 = str0.replace(",", ".");
            doble = Double.valueOf(str0);
            largo = doble.intValue();
            espacio = "           ";
            largo = String.valueOf(largo).length();
            espacio = espacio.substring(largo);
            lineaTotalesFacturaPapel = espacio + df.format(doble);
            str0 = String.valueOf(totalImpuesto);
            str0 = str0.replace(",", ".");
            doble = Double.valueOf(str0);
            largo = doble.intValue();
            espacio = "           ";
            largo = String.valueOf(largo).length();
            espacio = espacio.substring(largo);
            lineaTotalesFacturaPapel += espacio + df.format(doble);
            str0 = String.valueOf(totalIva);
            str0 = str0.replace(",", ".");
            doble = Double.valueOf(str0);
            largo = doble.intValue();
            espacio = "                                 ";
            largo = String.valueOf(largo).length();
            espacio = espacio.substring(largo);
            lineaTotalesFacturaPapel += espacio + df.format(doble);
        }
// Total a Pagar
        Double totalPagar = saldoCliente;
        str0 = String.valueOf(totalPagar);
        str0 = str0.replace(",", ".");
        doble = Double.valueOf(str0);
        largo = doble.intValue();
        espacio = "          ";
        largo = String.valueOf(largo).length();
        espacio = espacio.substring(largo);
// Cantidades atados
        //                                                                '
        texto1FacturaPapel = texto1PieFacturaTxt.getText();
        texto2FacturaPapel = texto2PieFacturaTxt.getText();
        texto3FacturaPapel = "-";
        texto1Cae = String.valueOf(numCae);

        PrinterJob pj = PrinterJob.getPrinterJob();
        PageFormat pf = pj.defaultPage();
        Paper paper = new Paper();
        double margin = 8;
        paper.setImageableArea(margin, margin, paper.getWidth() - margin * 2, paper.getHeight() - margin * 2);
        pf.setPaper(paper);
        pj.setPrintable(new MyPrintable(), pf);
//        if (pj.printDialog()) {
        try {
            pj.print();
        } catch (PrinterException e) {
            System.out.println(e);
        }
//        }
    }

    private void agregarProducto() {
        agregarBtn.setEnabled(false);
        if (nro > 0) {
            terminarBtn.setEnabled(true);
        } else {
            terminarBtn.setEnabled(false);
        }
        incorporarAFacturaBtn.setEnabled(true);
        if (nro > 0) {
            cancelarBtn.setEnabled(true);
        }
        buscarProductoXNombreBtn.setEnabled(true);
        codigoProductoTxt.setEnabled(true);
        codigoBarrasTxt.setEnabled(true);
        cantidadTxt.setEnabled(true);
        cantidadTxt.setEditable(true);
        nombreProductoABuscarTxt.setEnabled(true);
        nombreProductoConsultaTxt.setEnabled(true);
        comboProductos.setEnabled(true);
        //codigoBarrasTxt.requestFocus();
        nombreProductoABuscarTxt.requestFocus();
    }

    private void buscarProducto() {
        DefaultTableModel tbl = (DefaultTableModel) tablaFactura.getModel();
        filtro = "";
        if (nro < maxNro - 1) {
            agregarBtn.setEnabled(true);
        } else {
            agregarBtn.setEnabled(false);
        }
        terminarBtn.setEnabled(true);
        eliminarItemBtn.setEnabled(true);
        cancelarBtn.setEnabled(true);
        Producto pro = null;
        encontrado = false;
        if (!codigoBarrasTxt.getText().isEmpty()) {
            try {
                pro = new ProductoService().getProductoByCodigoBarras(Long.valueOf(codigoBarrasTxt.getText()));
                encontrado = true;
            } catch (Exception ex) {
                Logger.getLogger(FacturaVentaFrame.class.getName()).log(Level.SEVERE, null, ex);
                codigoBarrasTxt.requestFocus();
            }
        } else {
            if (!codigoProductoTxt.getText().isEmpty()) {
                try {
                    pro = new ProductoService().getProductoByCodigo(Integer.valueOf(codigoProductoTxt.getText()));
                    encontrado = true;
                } catch (Exception ex) {
                    Logger.getLogger(FacturaVentaFrame.class.getName()).log(Level.SEVERE, null, ex);
                    codigoBarrasTxt.requestFocus();
                }
            } else {
                JOptionPane.showMessageDialog(this, "Ingrese Código de Producto o Código de Barras");
                codigoBarrasTxt.requestFocus();
            }
        }
        if (encontrado) {
            Integer cod01 = pro.getCodigo();
            for (RenglonComprobanteVenta ren : renglonFactura) {
                Integer cod02 = ren.getProducto().getCodigo();
                if (cod01.equals(cod02)) {
                    JOptionPane.showMessageDialog(this, "PRODUCTO DUPLICADO");
                    codigoProductoTxt.setText("");
                    codigoProductoTxt.setEditable(false);
                    cantidadTxt.setText("");
                    cantidadTxt.setEditable(true);
                    nombreProductoABuscarTxt.setText("");
                    agregarBtn.setEnabled(false);
                    nombreProductoABuscarTxt.requestFocus();
                    return;
                }
            }
        }
        if (pro != null) {
            if (pro.getInactivo() != null) {
                if (!pro.getInactivo()) {
                    if (!(pro.getSubRubro().getCodigo().equals(5099))) {
                        cantidad = Float.valueOf(cantidadTxt.getText());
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
                        Object[] fila = new Object[10];
                        fila[0] = pro.getCodigo();
                        fila[1] = df1.format(cantidad);
                        fila[2] = pro.getDetalle();
                        fila[3] = df.format(precioFinal);
                        fila[4] = df.format(0);
                        fila[5] = df.format(0);
                        fila[6] = df.format(0);
                        fila[7] = df.format(0.0);
                        fila[8] = df.format(totalLinea);
                        fila[9] = df.format(pro.getSugerido());
                        tbl.addRow(fila); // Agrego la fila a la tabla
                        Rectangle rect = tablaFactura.getCellRect(nro - 1, 0, true);
                        tablaFactura.scrollRectToVisible(rect);
                        tablaFactura.clearSelection();
                        tablaFactura.setRowSelectionInterval(nro - 1, nro - 1);
                        tablaFactura.setModel(tbl); // poner visible la tabla
                        codigoProductoTxt.setEnabled(false);
                        codigoBarrasTxt.setEnabled(false);
                        cantidadTxt.setEnabled(false);
                        incorporarAFacturaBtn.setEnabled(false);
                        cantidadTxt.setText("");
                        codigoProductoTxt.setText("");
                        buscarProductoXNombreBtn.setEnabled(false);
                        nombreProductoABuscarTxt.setEnabled(false);
                        comboProductos.setEnabled(false);
                        texto1PieFacturaTxt.setEnabled(true);
                        texto2PieFacturaTxt.setEnabled(true);
                        leerPrecioBtn.setEnabled(true);
                        leerCantidadBtn.setEnabled(true);
                        nuevoPrecioTxt.setEnabled(true);
                        nuevaCantidadTxt.setEnabled(true);
                    } else {
                        JOptionPane.showMessageDialog(this, "Error - producto no disponible");
                        codigoProductoTxt.setText("");
                        cantidadTxt.setText("");
                        nombreProductoABuscarTxt.setText("");
                        agregarBtn.setEnabled(false);
                        //codigoBarrasTxt.requestFocus();
                        nombreProductoABuscarTxt.requestFocus();
                    }
                } else {
                    JOptionPane.showMessageDialog(this, "Error - producto inactivo");
                    codigoProductoTxt.setText("");
                    cantidadTxt.setText("");
                    buscarClienteBtn.setEnabled(false);
                    //codigoBarrasTxt.requestFocus();
                    nombreProductoABuscarTxt.requestFocus();
                    //codigoProductoTxt.requestFocus();
                }
            } else {
                JOptionPane.showMessageDialog(this, "Error - producto inactivo");
                codigoProductoTxt.setText("");
                cantidadTxt.setText("");
                buscarClienteBtn.setEnabled(false);
                //codigoBarrasTxt.requestFocus();
                nombreProductoABuscarTxt.requestFocus();
                //codigoProductoTxt.requestFocus();
            }
        } else {
            JOptionPane.showMessageDialog(this, "Error - producto no existe");
            //codigoProductoTxt.setText("");
            codigoBarrasTxt.requestFocus();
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
        // precio unitario
        precioFinal = rint(((precio
                * (1 + (porcentualIva / 100)))
                + impuest) * 100) / 100;

        // por cantidad
        totalLinea = rint((precioFinal * cantid) * 100) / 100;
        impuesto = rint(impuest * cantid * 100) / 100;
//        Double calculo = (totalLinea - impuesto)
//                / (1 + (porcentualIva / 100));
        gravado = totalLinea - impuesto;
        gravado = gravado / 1.21;
        iva = gravado * .21;
    }

    private void consultarProducto() {
        nombreProductoConsultaTxt.setEnabled(true);
        precioProductoConsultaTxt.setEnabled(true);
        if (!codigoProductoTxt.getText().isEmpty()) {
            Integer codi = Integer.valueOf(codigoProductoTxt.getText());
            try {
                producto = new ProductoService().getProductoByCodigo(codi);
                if (!(producto.getSubRubro().getCodigo().equals(5099))) {
                    nombreProductoConsultaTxt.setText(producto.getDetalle());
                    Double precioProductoConsulta = producto.getPrecio();
                    precioProductoConsulta += precioProductoConsulta * porcentualIva / 100;
                    if (producto.getImpuesto() != null) {
                        precioProductoConsulta += producto.getImpuesto();
                    }
                    precioProductoConsultaTxt.setText(String.valueOf(df.format(precioProductoConsulta)));
                    cantidadTxt.requestFocus();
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
//        Double importeTotalMassalin = 0.0;
//        Double importeTotalNobleza = 0.0;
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
        totalFinalFactura = 0.0;
        calcularPorcentaje();
        saldo_final = saldo_cliente + totalFinalFactura;
        totalIva = rint(totalGravado
                * (porcentualIva / 100) * 100) / 100;
        cantidadItemsTxt.setText(String.valueOf(nro));
        totalTxt.setText(String.valueOf(df.format(totalFactura)));

        total2Txt.setText(df.format(saldo_final));

    }

    private void consultarProductoBarras() {

        nombreProductoConsultaTxt.setEnabled(true);
        precioProductoConsultaTxt.setEnabled(true);
        if (!codigoBarrasTxt.getText().isEmpty()) {
            Long codigoBarras = Long.valueOf(codigoBarrasTxt.getText());
            try {
                producto = new ProductoService().getProductoByCodigoBarras(codigoBarras);
                nombreProductoConsultaTxt.setText(producto.getDetalle());
                Double precioProductoConsulta = producto.getPrecio();
                precioProductoConsulta += precioProductoConsulta * porcentualIva / 100;
                if (producto.getImpuesto() != null) {
                    precioProductoConsulta += producto.getImpuesto();
                }
                precioProductoConsultaTxt.setText(String.valueOf(df.format(precioProductoConsulta)));
                incorporarAFacturaBtn.setEnabled(true);
                cantidadTxt.requestFocus();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "No existe Producto");
                //Logger.getLogger(FacturaFrame.class.getName()).log(Level.SEVERE, null, ex);
                codigoProductoTxt.setText("");
                //codigoProductoTxt.requestFocus();
                nombreProductoABuscarTxt.requestFocus();
            }
        }
    }

    private boolean isNumeric(KeyEvent evt) {
//        String cod = String.valueOf(evt.getKeyChar());
//        try {
//            Integer.parseInt(cod);
//        } catch (NumberFormatException ex) {
//            return false;
//        }
        return true;
    }

    private void generarFacturaPdf(ComprobanteVenta iv, List<RenglonComprobanteVenta> rf) {
        fecha_qr = sdf_qr.format(iv.getFecha());
        String cui = clienteFactura.getCuit();
        String pri = "";
        String med = "";
        String fin = "";
        int lgo = cui.length();
        if (lgo != 13) {
            cui = "0000000000000" + cui;
            int lgo1 = cui.length();
            fin = cui.substring(lgo1 - 11, lgo1);
        }
        if (lgo > 11) {
            pri = cui.substring(0, 2);
            med = cui.substring(3, 11);
            fin = cui.substring(12, 13);
        }
//        99
        if (clienteFactura.getCodigo().equals("1")) {
            numeroDoc_qr = "0";
        } else {
            numeroDoc_qr = pri + med + fin;
        }
        puntoVenta_qr = iv.getNumeroSucursal().toString();
        tipoComprobante_qr = iv.getTipoDoc().toString(); //CodigoTipoDoc().toString();
        numeroComprobante_qr = iv.getNumeroFactura().toString();
        String nc = df_matriz.format(iv.getNumeroFactura());
        importe_qr = df.format(iv.getTotal());
        tipoDoc_qr = clienteFactura.getTipo();
        nroCae_qr = iv.getCae().toString();
        String data = "{\"ver\":" + ver_qr
                + ",\"fecha\":\"" + fecha_qr + "\""
                + ",\"cuit\":" + cuit_qr
                + ",\"ptoVta\":" + puntoVenta_qr
                + ",\"tipoCmp\":" + tipoComprobante_qr
                + ",\"nroCmp\":" + numeroComprobante_qr
                + ",\"importe\":" + importe_qr.replace(",", ".")
                + ",\"moneda\":\"" + moneda_qr + "\""
                + ",\"ctz\":" + cotiz_qr
                + ",\"tipoDocRec\":" + tipoDoc_qr
                + ",\"nroDocRec\":" + numeroDoc_qr
                + ",\"tipoCodAut\":\"" + tipoCodigoAutoriz_qr + "\""
                + ",\"codAut\":" + nroCae_qr + "}";
        System.out.println(data);
//        System.exit(0);
//        try {
//            generarQR(data, nc);
//        } catch (Exception ex) {
//            JOptionPane.showMessageDialog(this, "ERROR Nro. 2357 - QR");
//            return;
//        }

        String code = clienteFactura.getCodigo();
        //String numeroFactura = iv.getNumeroFactura().toString();
        Cliente cli = null;
        try {
            cli = new ClienteService().getClienteByCodigo(code);
        } catch (Exception ex) {
            Logger.getLogger(FacturaVentaFrame.class.getName()).log(Level.SEVERE, null, ex);
        }
//        int catIva = categoriaIva;
//        System.out.println(catIva);
//        System.exit(0);
        if (tst == 0) {
            try {
//                if (categoriaIva.equals(1) || categoriaIva.equals(2)) {
////                File pdf = 
//                    new PDFBuilder2().armarFcA(cli, iv, rf);  //.armarF(cli, iv, rf);
                File fil = new PDFBuilder2().armarFcX(cli, iv, rf);  //.armarF(cli, iv, rf);
//                DesktopApi.open(fil);
//                System.out.println(fil.getAbsolutePath());
//                System.exit(0);
////                DesktopApi.open(pdf);
//                } else {
////                File pdf = 
//                    new PDFBuilder2().armarFcB(cli, iv, rf);  //.armarF(cli, iv, rf);
////                DesktopApi.open(pdf);
//                }
                JOptionPane.showMessageDialog(this, "PDF GENERADO CORRECTAMENTE");
            } catch (FileNotFoundException ex) {
                Logger.getLogger(FacturaVentaFrame.class.getName()).log(Level.SEVERE, null, ex);
                System.out.println("err1");
                JOptionPane.showMessageDialog(this, "ERROR FILE 3554");
//            JOptionPane.showMessageDialog(null, System.getProperty("user.dir"));
//            JOptionPane.showMessageDialog(this, ex);
            } catch (DocumentException ex) {
                Logger.getLogger(FacturaVentaFrame.class.getName()).log(Level.SEVERE, null, ex);
                System.out.println("err2");
                JOptionPane.showMessageDialog(this, "ERROR DOCUMENT 3557");
            } catch (Exception ex) {
                Logger.getLogger(FacturaVentaFrame.class.getName()).log(Level.SEVERE, null, ex);
                System.out.println("err3");
                JOptionPane.showMessageDialog(this, "ERROR EXCEPTION 3558");
            }
        }
    }

    private void generarFacturaPdf2(ComprobanteVenta iv, List<RenglonComprobanteVenta> rf) {
        fecha_qr = sdf_qr.format(iv.getFecha());
        String cui = clienteFactura.getCuit();
        String pri = "";
        String med = "";
        String fin = "";
        int lgo = cui.length();
        if (lgo != 13) {
            cui = "0000000000000" + cui;
            int lgo1 = cui.length();
            fin = cui.substring(lgo1 - 11, lgo1);
        }
        if (lgo > 11) {
            pri = cui.substring(0, 2);
            med = cui.substring(3, 11);
            fin = cui.substring(12, 13);
        }
//        99
        if (clienteFactura.getCodigo().equals("1")) {
            numeroDoc_qr = "0";
        } else {
            numeroDoc_qr = pri + med + fin;
        }
        puntoVenta_qr = iv.getNumeroSucursal().toString();
        tipoComprobante_qr = iv.getTipoDoc().toString(); //CodigoTipoDoc().toString();
        numeroComprobante_qr = iv.getNumeroFactura().toString();
        String nc = df_matriz.format(iv.getNumeroFactura());
        importe_qr = df.format(iv.getTotal());
        tipoDoc_qr = clienteFactura.getTipo();
        nroCae_qr = iv.getCae().toString();
        String data = "{\"ver\":" + ver_qr
                + ",\"fecha\":\"" + fecha_qr + "\""
                + ",\"cuit\":" + cuit_qr
                + ",\"ptoVta\":" + puntoVenta_qr
                + ",\"tipoCmp\":" + tipoComprobante_qr
                + ",\"nroCmp\":" + numeroComprobante_qr
                + ",\"importe\":" + importe_qr.replace(",", ".")
                + ",\"moneda\":\"" + moneda_qr + "\""
                + ",\"ctz\":" + cotiz_qr
                + ",\"tipoDocRec\":" + tipoDoc_qr
                + ",\"nroDocRec\":" + numeroDoc_qr
                + ",\"tipoCodAut\":\"" + tipoCodigoAutoriz_qr + "\""
                + ",\"codAut\":" + nroCae_qr + "}";
        System.out.println(data);
//        System.exit(0);
//        try {
//            generarQR(data, nc);
//        } catch (Exception ex) {
//            JOptionPane.showMessageDialog(this, "ERROR Nro. 2357 - QR");
//            return;
//        }

        String code = clienteFactura.getCodigo();
        //String numeroFactura = iv.getNumeroFactura().toString();
        Cliente cli = null;
        try {
            cli = new ClienteService().getClienteByCodigo(code);
        } catch (Exception ex) {
            Logger.getLogger(FacturaVentaFrame.class.getName()).log(Level.SEVERE, null, ex);
        }
//        int catIva = categoriaIva;
//        System.out.println(catIva);
//        System.exit(0);
        if (tst == 0) {
            try {
//                if (categoriaIva.equals(1) || categoriaIva.equals(2)) {
////                File pdf = 
//                    new PDFBuilder2().armarFcA(cli, iv, rf);  //.armarF(cli, iv, rf);
                new PDFBuilder2().armarFcX(cli, iv, rf);  //.armarF(cli, iv, rf);
////                DesktopApi.open(pdf);
//                } else {
////                File pdf = 
//                    new PDFBuilder2().armarFcB(cli, iv, rf);  //.armarF(cli, iv, rf);
////                DesktopApi.open(pdf);
//                }
                JOptionPane.showMessageDialog(this, "PDF GENERADO CORRECTAMENTE");
            } catch (FileNotFoundException ex) {
                Logger.getLogger(FacturaVentaFrame.class.getName()).log(Level.SEVERE, null, ex);
                System.out.println("err1");
                JOptionPane.showMessageDialog(this, "ERROR FILE 3554");
//            JOptionPane.showMessageDialog(null, System.getProperty("user.dir"));
//            JOptionPane.showMessageDialog(this, ex);
            } catch (DocumentException ex) {
                Logger.getLogger(FacturaVentaFrame.class.getName()).log(Level.SEVERE, null, ex);
                System.out.println("err2");
                JOptionPane.showMessageDialog(this, "ERROR DOCUMENT 3557");
            } catch (Exception ex) {
                Logger.getLogger(FacturaVentaFrame.class.getName()).log(Level.SEVERE, null, ex);
                System.out.println("err3");
                JOptionPane.showMessageDialog(this, "ERROR EXCEPTION 3558");
            }
        }
    }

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
    private void volver() {
        Main2Frame ff = new Main2Frame();
        ff.setVisible(true);
        this.dispose();
    }

    private void calcularPorcentaje() {
        if (!porcentajeTxt.getText().isEmpty()) {
            String porce = porcentajeTxt.getText();
            if (!porce.equals("0")) {
                Float porcentaje = Float.valueOf(porcentajeTxt.getText().replace(",", "."));
                Double importeDescuento = totalFactura * porcentaje / 100;
                importeDescuentoTxt.setText(df.format(importeDescuento));
                totalFinalFactura = totalFactura - importeDescuento;
                totalFinalFactura = UtilCuentas.getRedondearDouble(totalFinalFactura);
            } else {
                importeDescuentoTxt.setText("0");
                totalFinalFactura = totalFactura;
            }
            finalFacturaTxt.setText(df.format(totalFinalFactura));
        } else {
            importeDescuentoTxt.setText("0");
            totalFinalFactura = totalFactura;
            finalFacturaTxt.setText(df.format(totalFinalFactura));

        }
        saldo_final = saldo_cliente + totalFinalFactura;
        total2Txt.setText(df.format(saldo_final));
    }
}
