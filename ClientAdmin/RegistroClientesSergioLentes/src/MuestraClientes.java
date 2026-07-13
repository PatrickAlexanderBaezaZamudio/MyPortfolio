/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
import java.sql.*;
import java.sql.DriverManager;
import java.sql.SQLException;
import com.mysql.jdbc.Driver;
import java.awt.event.ActionListener;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;

/**
 *
 * @author USUARIO
 */
public class MuestraClientes extends javax.swing.JFrame {

    Connection conn;
    // URL de conexión a la base de datos
    String driver = "com.mysql.jdbc.Driver";
    String url = "jdbc:mysql://localhost:3306/clients";
    String usuario = "root";
    String contraseña = "root";

    //METODO DE CONEXION
    public void conector() {
        conn = null;
        try {
            // Establecer la conexión
            Class.forName(driver);
            conn = (Connection) DriverManager.getConnection(url, usuario, contraseña);

            if (conn != null) {
                System.out.println("conexion establecida");
                //JOptionPane.showMessageDialog(null, "Conexion Establecida", "Mensaje", JOptionPane.INFORMATION_MESSAGE);
            }
            // Aquí puedes realizar operaciones con la base de datos

            // Cerrar la conexión cuando hayas terminado
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Error de conexion" + e);
        }
    }

    public void mostrarLista(JTable jTable1) throws SQLException {
        // Crear la consulta SQL para obtener todos los datos de la tabla clientes
        String query = "SELECT * FROM clientesLentes ORDER BY nombre ASC";

        // Preparar la declaración SQL
        PreparedStatement statement = conn.prepareStatement(query);

        // Ejecutar la consulta y obtener los resultados
        ResultSet resultSet = statement.executeQuery();

        // Crear un modelo de tabla para almacenar los datos
        DefaultTableModel modeloTabla = new DefaultTableModel();
        modeloTabla.addColumn("Codigo");
        modeloTabla.addColumn("Nombre");
        modeloTabla.addColumn("Domicilio");
        modeloTabla.addColumn("Ciudad");
        modeloTabla.addColumn("Estado");
        modeloTabla.addColumn("Telefono");
        modeloTabla.addColumn("Edad");
        modeloTabla.addColumn("Plastico");
        modeloTabla.addColumn("Modelo");
        modeloTabla.addColumn("Fecha");
        modeloTabla.addColumn("Estatus");

        // Iterar sobre los resultados y agregarlos al modelo de la tabla
        while (resultSet.next()) {
            Object[] fila = new Object[11];
            fila[0] = resultSet.getString("codigo");
            fila[1] = resultSet.getString("nombre");
            fila[2] = resultSet.getString("domicilio");
            fila[3] = resultSet.getString("ciudad");
            fila[4] = resultSet.getString("estado");
            fila[5] = resultSet.getString("telefono");
            fila[6] = resultSet.getString("edad");
            fila[7] = resultSet.getString("plastico");
            fila[8] = resultSet.getString("modelo");
            fila[9] = resultSet.getString("fecha");
            fila[10] = resultSet.getString("estatus");
            modeloTabla.addRow(fila);
        }

        // Establecer el modelo de tabla en el jTable
        jTable1.setModel(modeloTabla);

        // Cerrar el resultado y la declaración
        resultSet.close();
        statement.close();
    }

    //BUSCAR X NOMBRE
    private void buscarPorNombre(JTextField jTextField1) {
        try {
            String query = "SELECT * FROM clientesLentes WHERE nombre LIKE ? ORDER BY nombre ASC";
            PreparedStatement statement = conn.prepareStatement(query);
            statement.setString(1, jTextField1.getText() + "%");
            ResultSet resultSet = statement.executeQuery();

            // Crear un modelo de tabla para almacenar los datos
            DefaultTableModel modeloTabla = new DefaultTableModel();
            modeloTabla.addColumn("Codigo");
            modeloTabla.addColumn("Nombre");
            modeloTabla.addColumn("Domicilio");
            modeloTabla.addColumn("Ciudad");
            modeloTabla.addColumn("Estado");
            modeloTabla.addColumn("Telefono");
            modeloTabla.addColumn("Edad");
            modeloTabla.addColumn("Plastico");
            modeloTabla.addColumn("Modelo");
            modeloTabla.addColumn("Fecha");
            modeloTabla.addColumn("Estatus");

            // Iterar sobre los resultados y agregarlos al modelo de la tabla
            while (resultSet.next()) {
                Object[] fila = new Object[11];
                fila[0] = resultSet.getString("codigo");
                fila[1] = resultSet.getString("nombre");
                fila[2] = resultSet.getString("domicilio");
                fila[3] = resultSet.getString("ciudad");
                fila[4] = resultSet.getString("estado");
                fila[5] = resultSet.getString("telefono");
                fila[6] = resultSet.getString("edad");
                fila[7] = resultSet.getString("plastico");
                fila[8] = resultSet.getString("modelo");
                fila[9] = resultSet.getString("fecha");
                fila[10] = resultSet.getString("estatus");
                modeloTabla.addRow(fila);
            }

            // Establecer el modelo de tabla en el jTable
            jTable1.setModel(modeloTabla);
            limpiarCampos();

            // Cerrar el resultado y la declaración
            resultSet.close();
            statement.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void limpiarCampos() {
        jTextField1.setText("");
    }

    private void buscarPorLugar(JTextField jTextField1) {
        try {
            String query = "SELECT * FROM clientesLentes WHERE ciudad LIKE ? ORDER BY nombre ASC";
            PreparedStatement statement = conn.prepareStatement(query);
            statement.setString(1, jTextField1.getText() + "%");
            ResultSet resultSet = statement.executeQuery();

            // Crear un modelo de tabla para almacenar los datos
            DefaultTableModel modeloTabla = new DefaultTableModel();
            modeloTabla.addColumn("Codigo");
            modeloTabla.addColumn("Nombre");
            modeloTabla.addColumn("Domicilio");
            modeloTabla.addColumn("Ciudad");
            modeloTabla.addColumn("Estado");
            modeloTabla.addColumn("Telefono");
            modeloTabla.addColumn("Edad");
            modeloTabla.addColumn("Plastico");
            modeloTabla.addColumn("Modelo");
            modeloTabla.addColumn("Fecha");
            modeloTabla.addColumn("Estatus");

            // Iterar sobre los resultados y agregarlos al modelo de la tabla
            while (resultSet.next()) {
                Object[] fila = new Object[11];
                fila[0] = resultSet.getString("codigo");
                fila[1] = resultSet.getString("nombre");
                fila[2] = resultSet.getString("domicilio");
                fila[3] = resultSet.getString("ciudad");
                fila[4] = resultSet.getString("estado");
                fila[5] = resultSet.getString("telefono");
                fila[6] = resultSet.getString("edad");
                fila[7] = resultSet.getString("plastico");
                fila[8] = resultSet.getString("modelo");
                fila[9] = resultSet.getString("fecha");
                fila[10] = resultSet.getString("estatus");
                modeloTabla.addRow(fila);
            }

            // Establecer el modelo de tabla en el jTable
            jTable1.setModel(modeloTabla);
            limpiarCampos();

            // Cerrar el resultado y la declaración
            resultSet.close();
            statement.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void buscarPorEstado(JTextField jTextField1) {
        try {
            String query = "SELECT * FROM clientesLentes WHERE estado LIKE ? ORDER BY nombre ASC";
            PreparedStatement statement = conn.prepareStatement(query);
            statement.setString(1, jTextField1.getText() + "%");
            ResultSet resultSet = statement.executeQuery();

            // Crear un modelo de tabla para almacenar los datos
            DefaultTableModel modeloTabla = new DefaultTableModel();
            modeloTabla.addColumn("Codigo");
            modeloTabla.addColumn("Nombre");
            modeloTabla.addColumn("Domicilio");
            modeloTabla.addColumn("Ciudad");
            modeloTabla.addColumn("Estado");
            modeloTabla.addColumn("Telefono");
            modeloTabla.addColumn("Edad");
            modeloTabla.addColumn("Plastico");
            modeloTabla.addColumn("Modelo");
            modeloTabla.addColumn("Fecha");
            modeloTabla.addColumn("Estatus");

            // Iterar sobre los resultados y agregarlos al modelo de la tabla
            while (resultSet.next()) {
                Object[] fila = new Object[11];
                fila[0] = resultSet.getString("codigo");
                fila[1] = resultSet.getString("nombre");
                fila[2] = resultSet.getString("domicilio");
                fila[3] = resultSet.getString("ciudad");
                fila[4] = resultSet.getString("estado");
                fila[5] = resultSet.getString("telefono");
                fila[6] = resultSet.getString("edad");
                fila[7] = resultSet.getString("plastico");
                fila[8] = resultSet.getString("modelo");
                fila[9] = resultSet.getString("fecha");
                fila[10] = resultSet.getString("estatus");
                modeloTabla.addRow(fila);
            }

            // Establecer el modelo de tabla en el jTable
            jTable1.setModel(modeloTabla);
            limpiarCampos();

            // Cerrar el resultado y la declaración
            resultSet.close();
            statement.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void buscarPorCodigo(JTextField jTextField1) {
        try {
            String query = "SELECT * FROM clientesLentes WHERE codigo LIKE ? ORDER BY nombre ASC";
            PreparedStatement statement = conn.prepareStatement(query);
            statement.setString(1, jTextField1.getText() + "%");
            ResultSet resultSet = statement.executeQuery();

            // Crear un modelo de tabla para almacenar los datos
            DefaultTableModel modeloTabla = new DefaultTableModel();
            modeloTabla.addColumn("Codigo");
            modeloTabla.addColumn("Nombre");
            modeloTabla.addColumn("Domicilio");
            modeloTabla.addColumn("Ciudad");
            modeloTabla.addColumn("Estado");
            modeloTabla.addColumn("Telefono");
            modeloTabla.addColumn("Edad");
            modeloTabla.addColumn("Plastico");
            modeloTabla.addColumn("Modelo");
            modeloTabla.addColumn("Fecha");
            modeloTabla.addColumn("Estatus");

            // Iterar sobre los resultados y agregarlos al modelo de la tabla
            while (resultSet.next()) {
                Object[] fila = new Object[11];
                fila[0] = resultSet.getString("codigo");
                fila[1] = resultSet.getString("nombre");
                fila[2] = resultSet.getString("domicilio");
                fila[3] = resultSet.getString("ciudad");
                fila[4] = resultSet.getString("estado");
                fila[5] = resultSet.getString("telefono");
                fila[6] = resultSet.getString("edad");
                fila[7] = resultSet.getString("plastico");
                fila[8] = resultSet.getString("modelo");
                fila[9] = resultSet.getString("fecha");
                fila[10] = resultSet.getString("estatus");
                modeloTabla.addRow(fila);
            }

            // Establecer el modelo de tabla en el jTable
            jTable1.setModel(modeloTabla);
            limpiarCampos();

            // Cerrar el resultado y la declaración
            resultSet.close();
            statement.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public MuestraClientes() throws SQLException {
        initComponents();
        conector();
        mostrarLista(jTable1);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setTitle("Registro de clientes");
        ImageIcon icono = new ImageIcon("icono.png");
        setIconImage(getIconImage());

    }
    
    @Override
    public Image getIconImage(){
    Image retValue = Toolkit.getDefaultToolkit().getImage(ClassLoader.getSystemResource("icono.png"));
    return retValue;
    }
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        selector = new javax.swing.JComboBox<>();
        jTextField1 = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(17, 60, 90));

        selector.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Nombre", "Ciudad", "Estado", "Codigo" }));
        selector.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                selectorActionPerformed(evt);
            }
        });

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "CODIGO", "NOMBRE", "DOMICILIO", "CIUDAD", "ESTADO", "TELEFONO", "EDAD", "PLASTICO", "MODELO", "FECHA", "ESTATUS"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(jTable1);

        jButton1.setText("BUSCAR");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setText("RESTABLECER");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton3.setText("MODIFICADOR");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/logo_sergio reducido.png"))); // NOI18N

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(selector, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 244, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jButton1)
                        .addGap(31, 31, 31)
                        .addComponent(jButton2)
                        .addGap(129, 129, 129)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(143, 143, 143)
                        .addComponent(jButton3)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jScrollPane1)
                        .addContainerGap())))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(selector, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton1)
                            .addComponent(jButton2)
                            .addComponent(jButton3)))
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 514, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void selectorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_selectorActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_selectorActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        if (selector.getSelectedItem().toString().equals("Nombre")) {
            buscarPorNombre(jTextField1);
        } else {
            if (selector.getSelectedItem().toString().equals("Ciudad")) {
                buscarPorLugar(jTextField1);
            } else {
                if (selector.getSelectedItem().toString().equals("Codigo")) {
                    buscarPorCodigo(jTextField1);
                } else {
                    if (selector.getSelectedItem().toString().equals("Estado")) {
                        buscarPorEstado(jTextField1);
                    }
                }
            }
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        try {
            mostrarLista(jTable1);
        } catch (SQLException ex) {
            Logger.getLogger(MuestraClientes.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        EditarEliminar mostrar = null;

        mostrar = new EditarEliminar();

        mostrar.setVisible(true);
    }//GEN-LAST:event_jButton3ActionPerformed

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
            java.util.logging.Logger.getLogger(MuestraClientes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(MuestraClientes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(MuestraClientes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(MuestraClientes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    new MuestraClientes().setVisible(true);
                } catch (SQLException ex) {
                    Logger.getLogger(MuestraClientes.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JComboBox<String> selector;
    // End of variables declaration//GEN-END:variables
}
