import java.util.ArrayList;
import java.util.List;
import com.modeliosoft.modelio.javadesigner.annotations.objid;

@objid ("cedb7f26-f076-4e37-8201-5a06be45fff3")
public class Proveedor {
    @objid ("55ed6b74-a44d-40aa-b9c4-77a39994f44d")
    public int idProveedor;

    @objid ("4e1f72b0-4a30-4e06-8e44-7ca7e16e8995")
    public String identificacion;

    @objid ("fec59000-cb77-486a-814c-d463316bc2b2")
    public String razonSocial;

    @objid ("242c4bb1-b64e-49f5-92a9-6fbb6a2db9dc")
    public String telefono;

    @objid ("a8aadc9a-6c49-45c2-b7df-f2fbc274a4d3")
    public List<Compra> compra = new ArrayList<Compra> ();

    @objid ("dbc1793e-5dc9-433e-9b13-0e06fba94cf4")
    public void registrar() {
    }

    @objid ("8718e533-a02d-4eb6-ab4a-2644934b5158")
    public void actualizar() {
    }

}
