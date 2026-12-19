import java.util.ArrayList;
import java.util.List;
import com.modeliosoft.modelio.javadesigner.annotations.objid;

@objid ("5ba6476e-db19-4aff-8792-16061e6797f6")
public class Cliente {
    @objid ("df001642-01ed-45f3-93ed-fd630872ec76")
    public int idCliente;

    @objid ("813214a4-4e9e-4354-9a14-446f1cdbc88a")
    public String identificacion;

    @objid ("e13c8f0c-c50c-40b7-a0a8-593c14576214")
    public String nombres;

    @objid ("21c7abf4-3954-4827-967e-4dbb48247ed5")
    public String correo;

    @objid ("e7ca44b6-cd87-42dc-8bff-bb3cafb91929")
    public String telefono;

    @objid ("a4294aec-d41b-4c0a-8a2e-651364ea2312")
    public List<Venta> venta = new ArrayList<Venta> ();

    @objid ("1b8911af-131f-4f09-87d3-f54dfb55a911")
    public void registar() {
    }

    @objid ("889ebeb2-dad2-4f47-89f2-029b840649da")
    public void actualizar() {
    }

    @objid ("b66f7751-fb9d-4f50-ae0f-adb7bcb581d7")
    public void consultarCompras() {
    }

}
