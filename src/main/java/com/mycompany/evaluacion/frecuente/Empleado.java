import java.util.ArrayList;
import java.util.List;
import com.modeliosoft.modelio.javadesigner.annotations.objid;

@objid ("36ccb089-2894-4fa2-86e8-43b2f88eacf1")
public class Empleado {
    @objid ("7ae9e994-6acd-48ce-b6ed-6b50fd7ff3c2")
    public int idEmpleado;

    @objid ("0e32b291-e38c-401b-8e9d-8f0a280ddb2b")
    public String nombres;

    @objid ("5bdd9ed7-f6b3-458c-ae70-3c5014720308")
    public String cargo;

    @objid ("853e4445-cb61-4255-823f-01146ce2fc23")
    public String correo;

    @objid ("1a78c387-cfe3-4c61-b6c8-938822c1c0ef")
    public List<Venta> venta = new ArrayList<Venta> ();

    @objid ("ef17e41f-f8bb-42de-8871-8537513b0d09")
    public List<Compra> compra = new ArrayList<Compra> ();

    @objid ("e282ae6e-b08a-4c70-91b8-2f32a33a78ff")
    public void registrar() {
    }

    @objid ("316e16d3-660f-4e38-818a-610b9fa48b9a")
    public void actualizar() {
    }

}
