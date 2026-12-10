package cl.ac_racer_honda.controller;

import cl.ac_racer_honda.dao.ArticuloDAO;
import cl.ac_racer_honda.dao.ArticuloDAOJdbc;
import cl.ac_racer_honda.dao.PersistenciaException;
import cl.ac_racer_honda.dao.ProveedorDAO;
import cl.ac_racer_honda.dao.ProveedorDAOJdbc;
import cl.ac_racer_honda.model.AccesorioIluminacion;
import cl.ac_racer_honda.model.AplicaGarantia;
import cl.ac_racer_honda.model.ArticuloHonda;
import cl.ac_racer_honda.model.Proveedor;
import cl.ac_racer_honda.model.RepuestoMotorTransmision;
import cl.ac_racer_honda.model.SuspensionChasis;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.util.StringConverter;

public class MainController {

    @FXML private TextField txtRut;
    @FXML private TextField txtNombreProveedor;
    @FXML private TextField txtTelefono;
    @FXML private ComboBox<String> cbSucursal;
    @FXML private Button btnRegistrarProveedor;

    @FXML private TableView<Proveedor> tablaProveedores;
    @FXML private TableColumn<Proveedor, Integer> colIdProv;
    @FXML private TableColumn<Proveedor, String> colRut;
    @FXML private TableColumn<Proveedor, String> colNombreProv;
    @FXML private TableColumn<Proveedor, String> colTelefono;
    @FXML private TableColumn<Proveedor, String> colSucursal;

    @FXML private ComboBox<String> cbTipo;
    @FXML private TextField txtCodigo;
    @FXML private ComboBox<Proveedor> cbProveedor;
    @FXML private TextField txtNombre;
    @FXML private TextField txtModelo;
    @FXML private TextField txtAnioFabricacion;
    @FXML private ComboBox<String> cbCondicion;
    @FXML private TextField txtPrecioBase;

    @FXML private GridPane panelMotor;
    @FXML private TextField txtCilindrada;
    @FXML private ComboBox<String> cbTransmision;

    @FXML private GridPane panelSuspension;
    @FXML private ComboBox<String> cbPosicionEje;
    @FXML private TextField txtPesoKg;

    @FXML private GridPane panelAccesorio;
    @FXML private ComboBox<String> cbVoltaje;
    @FXML private CheckBox chkOriginal;

    @FXML private Button btnRegistrar;

    @FXML private TableView<ArticuloHonda> tabla;
    @FXML private TableColumn<ArticuloHonda, Integer> colId;
    @FXML private TableColumn<ArticuloHonda, String> colCodigo;
    @FXML private TableColumn<ArticuloHonda, String> colTipo;
    @FXML private TableColumn<ArticuloHonda, String> colNombre;
    @FXML private TableColumn<ArticuloHonda, String> colModelo;
    @FXML private TableColumn<ArticuloHonda, Integer> colAnio;
    @FXML private TableColumn<ArticuloHonda, String> colCondicion;
    @FXML private TableColumn<ArticuloHonda, String> colEstado;
    @FXML private TableColumn<ArticuloHonda, Integer> colPrecioFinal;
    @FXML private TableColumn<ArticuloHonda, String> colGarantia;

    @FXML private Label lblMensaje;

    private final ProveedorDAO proveedorDAO = new ProveedorDAOJdbc();
    private final ArticuloDAO articuloDAO = new ArticuloDAOJdbc();

    private final ObservableList<Proveedor> listaProveedores = FXCollections.observableArrayList();
    private final ObservableList<ArticuloHonda> listaArticulos = FXCollections.observableArrayList();

    private ArticuloHonda articuloEnEdicion = null;
    private Proveedor proveedorEnEdicion = null;

    @FXML
    public void initialize() {
        cargarOpcionesCombos();
        configurarTablaProveedores();
        configurarTablaArticulos();

        cbTipo.setOnAction(e -> actualizarPanelesPorTipo());
        actualizarPanelesPorTipo();

        cargarDatosDesdeBD();
    }

    private void cargarOpcionesCombos() {
        cbSucursal.setItems(FXCollections.observableArrayList("Santiago", "Rancagua"));
        cbTipo.setItems(FXCollections.observableArrayList(
                "Repuesto Motor/Transmisión",
                "Suspensión/Chasis",
                "Accesorio/Iluminación"
        ));
        cbCondicion.setItems(FXCollections.observableArrayList("Nuevo", "Importado"));
        cbTransmision.setItems(FXCollections.observableArrayList("Mecánica", "Automática", "Ambas"));
        cbPosicionEje.setItems(FXCollections.observableArrayList("Delantero", "Trasero", "Ambos"));
        cbVoltaje.setItems(FXCollections.observableArrayList("12V", "24V", "No aplica"));

        cbProveedor.setConverter(new StringConverter<>() {
            @Override
            public String toString(Proveedor p) {
                if (p == null) {
                    return "";
                }
                return p.getRut() + " - " + p.getNombre();
            }

            @Override
            public Proveedor fromString(String string) {
                return null;
            }
        });
    }

    private void configurarTablaProveedores() {
        colIdProv.setCellValueFactory(new PropertyValueFactory<>("id"));
        colRut.setCellValueFactory(new PropertyValueFactory<>("rut"));
        colNombreProv.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colTelefono.setCellValueFactory(new PropertyValueFactory<>("telefono"));
        colSucursal.setCellValueFactory(new PropertyValueFactory<>("sucursal"));

        tablaProveedores.setItems(listaProveedores);
    }

    private void configurarTablaArticulos() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colModelo.setCellValueFactory(new PropertyValueFactory<>("modelo"));
        colAnio.setCellValueFactory(new PropertyValueFactory<>("anioFabricacion"));
        colCondicion.setCellValueFactory(new PropertyValueFactory<>("condicion"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));

        colPrecioFinal.setCellValueFactory(dato ->
                new SimpleIntegerProperty(dato.getValue().calcularPrecioFinal()).asObject()
        );

        colGarantia.setCellValueFactory(dato -> {
            ArticuloHonda art = dato.getValue();
            if (art instanceof AplicaGarantia garantia) {
                return new SimpleStringProperty(garantia.calcularMesesGarantia() + " meses");
            }
            return new SimpleStringProperty("Sin garantía");
        });

        tabla.setItems(listaArticulos);
    }

    private void actualizarPanelesPorTipo() {
        String tipo = cbTipo.getValue();
        boolean esMotor = "Repuesto Motor/Transmisión".equals(tipo);
        boolean esSuspension = "Suspensión/Chasis".equals(tipo);
        boolean esAccesorio = "Accesorio/Iluminación".equals(tipo);

        panelMotor.setDisable(!esMotor);
        panelSuspension.setDisable(!esSuspension);
        panelAccesorio.setDisable(!esAccesorio);
        chkOriginal.setDisable(!esAccesorio);
    }

    private void cargarDatosDesdeBD() {
        try {
            listaProveedores.setAll(proveedorDAO.listarTodos());
            cbProveedor.setItems(listaProveedores);
            listaArticulos.setAll(articuloDAO.listarTodos());
            mostrarMensaje("Datos cargados correctamente desde la base de datos.", false);
        } catch (PersistenciaException e) {
            mostrarMensaje("No se pudo conectar con la base de datos: " + e.getMessage(), true);
        }
    }

    @FXML
    private void onRegistrarProveedor() {
        String rut = txtRut.getText().trim();
        String nombre = txtNombreProveedor.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String sucursal = cbSucursal.getValue();

        if (rut.isEmpty() || nombre.isEmpty() || telefono.isEmpty() || sucursal == null) {
            mostrarMensaje("Complete todos los campos del proveedor antes de registrar.", true);
            return;
        }

        if (telefono.length() != 9 || !telefono.matches("\\d{9}")) {
            mostrarMensaje("El teléfono debe tener exactamente 9 dígitos numéricos.", true);
            return;
        }

        try {
            if (proveedorEnEdicion == null) {
                if (proveedorDAO.existeRut(rut)) {
                    mostrarMensaje("Ya existe un proveedor registrado con el RUT " + rut + ".", true);
                    return;
                }

                Proveedor nuevo = new Proveedor(rut, nombre, telefono, sucursal);
                proveedorDAO.insertar(nuevo);
                listaProveedores.add(nuevo);
                mostrarMensaje("Proveedor registrado correctamente.", false);
            } else {
                Proveedor proveedor = new Proveedor(rut, nombre, telefono, sucursal);
                proveedor.setId(proveedorEnEdicion.getId());
                proveedorDAO.actualizar(proveedor);

                listaProveedores.setAll(proveedorDAO.listarTodos());
                mostrarMensaje("Proveedor actualizado correctamente.", false);
            }

            limpiarFormularioProveedor();
        } catch (IllegalArgumentException e) {
            mostrarMensaje("Dato inválido: " + e.getMessage(), true);
        } catch (PersistenciaException e) {
            mostrarMensaje(e.getMessage(), true);
        }
    }

    private void limpiarFormularioProveedor() {
        proveedorEnEdicion = null;
        btnRegistrarProveedor.setText("Registrar proveedor");
        txtRut.setDisable(false);

        txtRut.clear();
        txtNombreProveedor.clear();
        txtTelefono.clear();
        cbSucursal.setValue(null);
    }

    @FXML
    private void onRegistrar() {
        String tipo = cbTipo.getValue();
        String codigo = txtCodigo.getText().trim();
        Proveedor proveedor = cbProveedor.getValue();
        String nombre = txtNombre.getText().trim();
        String modelo = txtModelo.getText().trim();
        String anioTexto = txtAnioFabricacion.getText().trim();
        String condicion = cbCondicion.getValue();
        String precioTexto = txtPrecioBase.getText().trim();

        if (tipo == null || codigo.isEmpty() || proveedor == null || nombre.isEmpty()
                || modelo.isEmpty() || anioTexto.isEmpty() || condicion == null || precioTexto.isEmpty()) {
            mostrarMensaje("Complete todos los datos generales del artículo.", true);
            return;
        }

        int anio;
        int precioBase;
        try {
            anio = Integer.parseInt(anioTexto);
            precioBase = Integer.parseInt(precioTexto);
        } catch (NumberFormatException e) {
            mostrarMensaje("El año de fabricación y el precio base deben ser números enteros.", true);
            return;
        }

        try {
            ArticuloHonda articulo = construirArticuloPorTipo(
                    tipo, codigo, proveedor.getId(), nombre, modelo, anio, condicion, precioBase
            );
            if (articulo == null) {
                return;
            }

            if (articuloEnEdicion == null) {
                if (articuloDAO.existeCodigo(codigo)) {
                    mostrarMensaje("Ya existe un artículo con el código " + codigo + ".", true);
                    return;
                }
                articulo.setEstado("Ingresado");
                articuloDAO.insertar(articulo);
                listaArticulos.add(articulo);
                mostrarMensaje(describir(articulo) + " registrado correctamente.", false);
            } else {
                articulo.setId(articuloEnEdicion.getId());
                articulo.setEstado(articuloEnEdicion.getEstado());
                articuloDAO.actualizar(articulo);

                listaArticulos.setAll(articuloDAO.listarTodos());
                mostrarMensaje(describir(articulo) + " actualizado correctamente.", false);
            }

            limpiarFormularioArticulo();
        } catch (IllegalArgumentException e) {
            mostrarMensaje("Dato inválido: " + e.getMessage(), true);
        } catch (PersistenciaException e) {
            mostrarMensaje(e.getMessage(), true);
        }
    }

    @FXML
    private void onEditarProveedor() {
        Proveedor seleccionado = tablaProveedores.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarMensaje("Seleccione un proveedor de la tabla para editar.", true);
            return;
        }

        proveedorEnEdicion = seleccionado;
        btnRegistrarProveedor.setText("Guardar cambios");
        txtRut.setDisable(true);

        txtRut.setText(seleccionado.getRut());
        txtNombreProveedor.setText(seleccionado.getNombre());
        txtTelefono.setText(seleccionado.getTelefono());
        cbSucursal.setValue(seleccionado.getSucursal());

        mostrarMensaje("Editando proveedor " + seleccionado.getRut() + ". Modifique los datos y presione Guardar cambios.", false);
    }

    @FXML
    private void onCancelarProveedor() {
        limpiarFormularioProveedor();
        mostrarMensaje("Edición cancelada.", false);
    }

    @FXML
    private void onEliminarProveedor() {
        Proveedor seleccionado = tablaProveedores.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarMensaje("Seleccione un proveedor de la tabla para eliminar.", true);
            return;
        }

        for (ArticuloHonda a : listaArticulos) {
            if (a.getIdProveedor() == seleccionado.getId()) {
                mostrarMensaje("No se puede eliminar: el proveedor tiene artículos asociados.", true);
                return;
            }
        }

        try {
            proveedorDAO.eliminar(seleccionado.getId());
            listaProveedores.remove(seleccionado);
            if (seleccionado == proveedorEnEdicion) {
                limpiarFormularioProveedor();
            }
            mostrarMensaje("Proveedor eliminado correctamente.", false);
        } catch (PersistenciaException e) {
            mostrarMensaje(e.getMessage(), true);
        }
    }
    private ArticuloHonda construirArticuloPorTipo(String tipo, String codigo, int idProveedor,
                                                   String nombre, String modelo, int anio,
                                                   String condicion, int precioBase) {
        if ("Repuesto Motor/Transmisión".equals(tipo)) {
            String cilTexto = txtCilindrada.getText().trim();
            String transmision = cbTransmision.getValue();
            if (cilTexto.isEmpty() || transmision == null) {
                mostrarMensaje("Ingrese la cilindrada y el tipo de transmisión.", true);
                return null;
            }
            try {
                int cilindrada = Integer.parseInt(cilTexto);
                return new RepuestoMotorTransmision(
                        codigo, idProveedor, nombre, modelo, anio, condicion, precioBase,
                        cilindrada, transmision
                );
            } catch (NumberFormatException e) {
                mostrarMensaje("La cilindrada debe ser un número entero (ej: 1600).", true);
                return null;
            }
        } else if ("Suspensión/Chasis".equals(tipo)) {
            String eje = cbPosicionEje.getValue();
            String pesoTexto = txtPesoKg.getText().trim().replace(",", ".");
            if (eje == null || pesoTexto.isEmpty()) {
                mostrarMensaje("Seleccione la posición del eje e ingrese el peso en kg.", true);
                return null;
            }
            try {
                double peso = Double.parseDouble(pesoTexto);
                return new SuspensionChasis(
                        codigo, idProveedor, nombre, modelo, anio, condicion, precioBase,
                        eje, peso
                );
            } catch (NumberFormatException e) {
                mostrarMensaje("El peso en kg debe ser un número válido (ej: 4.5).", true);
                return null;
            }
        } else {
            String voltaje = cbVoltaje.getValue();
            if (voltaje == null) {
                mostrarMensaje("Seleccione el voltaje del accesorio.", true);
                return null;
            }
            boolean esOriginal = chkOriginal.isSelected();
            return new AccesorioIluminacion(
                    codigo, idProveedor, nombre, modelo, anio, condicion, precioBase,
                    voltaje, esOriginal
            );
        }
    }

    @FXML
    private void onEditar() {
        ArticuloHonda seleccionado = tabla.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarMensaje("Seleccione un artículo de la tabla para editar.", true);
            return;
        }

        articuloEnEdicion = seleccionado;
        btnRegistrar.setText("Guardar cambios");
        txtCodigo.setDisable(true);

        txtCodigo.setText(seleccionado.getCodigo());
        txtNombre.setText(seleccionado.getNombre());
        txtModelo.setText(seleccionado.getModelo());
        txtAnioFabricacion.setText(String.valueOf(seleccionado.getAnioFabricacion()));
        cbCondicion.setValue(seleccionado.getCondicion());
        txtPrecioBase.setText(String.valueOf(seleccionado.getPrecioBase()));

        for (Proveedor p : listaProveedores) {
            if (p.getId() == seleccionado.getIdProveedor()) {
                cbProveedor.setValue(p);
                break;
            }
        }

        if (seleccionado instanceof RepuestoMotorTransmision motor) {
            cbTipo.setValue("Repuesto Motor/Transmisión");
            txtCilindrada.setText(String.valueOf(motor.getCilindradaMotor()));
            cbTransmision.setValue(motor.getTipoTransmision());
        } else if (seleccionado instanceof SuspensionChasis susp) {
            cbTipo.setValue("Suspensión/Chasis");
            cbPosicionEje.setValue(susp.getPosicionEje());
            txtPesoKg.setText(String.valueOf(susp.getPesoKg()));
        } else if (seleccionado instanceof AccesorioIluminacion acc) {
            cbTipo.setValue("Accesorio/Iluminación");
            cbVoltaje.setValue(acc.getVoltaje());
            chkOriginal.setSelected(acc.isOriginal());
        }

        actualizarPanelesPorTipo();
        mostrarMensaje("Editando artículo " + seleccionado.getCodigo() + ". Modifique los datos y presione Guardar cambios.", false);
    }

    @FXML
    private void onCancelar() {
        limpiarFormularioArticulo();
        mostrarMensaje("Edición cancelada.", false);
    }

    @FXML
    private void onEliminar() {
        ArticuloHonda seleccionado = tabla.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarMensaje("Seleccione un artículo de la tabla para eliminar.", true);
            return;
        }

        try {
            articuloDAO.eliminar(seleccionado.getId());
            listaArticulos.remove(seleccionado);
            if (seleccionado == articuloEnEdicion) {
                limpiarFormularioArticulo();
            }
            mostrarMensaje(describir(seleccionado) + " eliminado correctamente.", false);
        } catch (PersistenciaException e) {
            mostrarMensaje(e.getMessage(), true);
        }
    }

    @FXML
    private void onAvanzarEstado() {
        ArticuloHonda seleccionado = tabla.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarMensaje("Seleccione un artículo de la tabla para avanzar su estado.", true);
            return;
        }

        if (seleccionado.estaAgotado()) {
            mostrarMensaje("El artículo ya se encuentra en el estado final (Agotado).", true);
            return;
        }

        String estadoActual = seleccionado.getEstado();

        try {
            seleccionado.avanzarEstado();
            articuloDAO.actualizar(seleccionado);
            tabla.refresh();
            mostrarMensaje("Estado actualizado a: " + seleccionado.getEstado() + ".", false);
        } catch (PersistenciaException e) {
            seleccionado.setEstado(estadoActual);
            mostrarMensaje("No se pudo actualizar el estado: " + e.getMessage(), true);
        }
    }

    private void limpiarFormularioArticulo() {
        articuloEnEdicion = null;
        btnRegistrar.setText("Registrar");
        txtCodigo.setDisable(false);

        cbTipo.setValue(null);
        txtCodigo.clear();
        cbProveedor.setValue(null);
        txtNombre.clear();
        txtModelo.clear();
        txtAnioFabricacion.clear();
        cbCondicion.setValue(null);
        txtPrecioBase.clear();

        txtCilindrada.clear();
        cbTransmision.setValue(null);
        cbPosicionEje.setValue(null);
        txtPesoKg.clear();
        cbVoltaje.setValue(null);
        chkOriginal.setSelected(false);

        actualizarPanelesPorTipo();
    }

    private String describir(ArticuloHonda articulo) {
        return articulo.getCodigo() + " (" + articulo.getTipo() + ")";
    }

    private void mostrarMensaje(String texto, boolean esError) {
        lblMensaje.setText(texto);
        if (esError) {
            lblMensaje.setStyle("-fx-text-fill: #b91c1c; -fx-font-weight: bold;");
        } else {
            lblMensaje.setStyle("-fx-text-fill: #15803d; -fx-font-weight: bold;");
        }
    }
}
