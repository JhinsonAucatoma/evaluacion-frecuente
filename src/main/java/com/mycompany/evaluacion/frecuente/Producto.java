import java.util.ArrayList;
import java.util.List;
import com.modeliosoft.modelio.javadesigner.annotations.objid;

@objid ("939cd871-fc81-4ef3-9f93-d57585561bd9")
public class Producto {
    @objid ("fd772f5a-6255-4ba3-b509-8186b4f5c820")
    public int idProducto;

    @objid ("168c76b8-dda4-4699-91b9-9baa1d805132")
    public String nombre;

    @objid ("c620f44a-4ccf-4d55-a00b-a8e82b3abad5")
    public double precio;

    @objid ("198676a2-e109-4bbc-a74b-c7192f51fafc")
    public int stock;

    @objid ("01eda149-e07c-41f2-81a1-875f55256f36")
    public List<DetalleVenta> detalleVenta = new ArrayList<DetalleVenta> ();

    @objid ("f704f10c-cc78-4d51-a53f-729f10115e42")
    public List<DetalleCompra> detalleCompra = new ArrayList<DetalleCompra> ();

    @objid ("e80b9b24-7007-46bd-b479-16505274519a")
    public void registrar() {
    }

    @objid ("f9e88e45-b34a-4d50-ab4f-a29b90abbeec")
    public void actualizarPrecio() {
    }

    @objid ("09f4ca3b-1330-434b-9799-fe183f3c1688")
    public void actualizarStock() {
    }

}
