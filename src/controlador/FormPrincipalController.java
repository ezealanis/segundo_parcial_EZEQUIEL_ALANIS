package controlador;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.collections.FXCollections;
import static javafx.collections.FXCollections.observableList;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import modelo.CarritoVacioException;
import modelo.GestorSerializacion;
import modelo.GestorTienda;
import modelo.ItemCarrito;
import modelo.Producto;
import modelo.StockInsuficienteException;

public class FormPrincipalController implements Initializable {

    @FXML
    private Label lblTotal;

    @FXML
    private TextField txtCantidad;

    @FXML
    private TableView<Producto> tvProductos;
    @FXML
    private TableColumn<Producto, String> colNombre;
    @FXML
    private TableColumn<Producto, Double> colPrecio;
    @FXML
    private TableColumn<Producto, Integer> colStock;

    @FXML
    private ListView<ItemCarrito> viewCarrito;

    private ObservableList<ItemCarrito> itemsCarrito;

    private ObservableList<Producto> listaProductos;

    private GestorTienda gestor;

    @Override
    public void initialize(URL url, ResourceBundle rb) {

        this.itemsCarrito = FXCollections.observableArrayList();
        this.viewCarrito.setItems(itemsCarrito);

        this.gestor = new GestorTienda();
        this.colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        this.colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        this.colStock.setCellValueFactory(new PropertyValueFactory<>("stock"));

        try {
            this.listaProductos = FXCollections.observableArrayList(GestorSerializacion.deserializar());
            this.tvProductos.setItems(listaProductos);
            
        } catch (IOException | ClassNotFoundException e) {
            Alert alerta = new Alert(Alert.AlertType.ERROR, "Archivo no encontrado", ButtonType.OK);
            alerta.showAndWait();
        }

    }

    @FXML
    public void agregarCarrito() {

        try {

            Producto prod = tvProductos.getSelectionModel().getSelectedItem();
            int cantidad = Integer.parseInt(this.txtCantidad.getText());

            if (gestor.validarItem(prod, cantidad)) {

                ItemCarrito item = new ItemCarrito(prod, cantidad);
                this.viewCarrito.getItems().add(item);
                gestor.actualizarStock(prod, cantidad);
                this.tvProductos.refresh();
            }

        } catch (NumberFormatException e) {
            Alert alerta = new Alert(Alert.AlertType.ERROR, "Solo se pueden ingresar numeros en la cantidad.", ButtonType.OK);
            alerta.showAndWait();
        } catch (StockInsuficienteException e) {
            Alert alerta = new Alert(Alert.AlertType.ERROR, e.getMessage(), ButtonType.OK);
            alerta.showAndWait();
        } catch (NullPointerException e) {
            Alert alerta = new Alert(Alert.AlertType.ERROR, "No se selecciono ningun producto.", ButtonType.OK);
            alerta.showAndWait();
        } catch (IllegalArgumentException e) {
            Alert alerta = new Alert(Alert.AlertType.ERROR, "La cantidad debe ser mayor a cero.", ButtonType.OK);
            alerta.showAndWait();
        } catch (Exception e) {
            Alert alerta = new Alert(Alert.AlertType.ERROR, e.getMessage(), ButtonType.OK);
            alerta.showAndWait();
        }

    }

    public void confirmarCompra() {

        try {

            List<Producto> nuevaLista = new ArrayList<>(this.tvProductos.getItems());

            if (gestor.confirmarCompra(this.viewCarrito.getItems())) {
                Alert alerta = new Alert(Alert.AlertType.CONFIRMATION, "Se realizo la compra!", ButtonType.OK);
                alerta.showAndWait();
                
                
                GestorSerializacion.serializarLista(nuevaLista);
                this.viewCarrito.getItems().clear();
            }

        } catch (CarritoVacioException e) {
            Alert alerta = new Alert(Alert.AlertType.ERROR, e.getMessage(), ButtonType.OK);
            alerta.showAndWait();
        } catch (IOException ex) {
            Alert alerta = new Alert(Alert.AlertType.ERROR, "Error al guardar la nueva lista.", ButtonType.OK);
            alerta.showAndWait();
        }
    }
}
