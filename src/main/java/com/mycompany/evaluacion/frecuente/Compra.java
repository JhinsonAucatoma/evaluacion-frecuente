import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import com.modeliosoft.modelio.javadesigner.annotations.objid;

@objid ("e29633e8-9929-4fb8-a693-a3469064d067")
public class Compra {
    @objid ("369e4d4a-272d-4c98-895a-5431fb92a245")
    public int idCompra;

    @objid ("617c0432-766b-42bd-88e3-1d3da5ea1673")
    public Date fecha;

    @objid ("7fa8104d-2fdc-4517-939f-f9d1b5fc6992")
    public double total;

    @objid ("d7611079-8404-4678-a7fb-26279c3b5b6a")
    public String estado;

    @objid ("826fee22-8d9f-4299-8c5e-24e7a5c06a18")
    public List<DetalleCompra> detalleCompra = new ArrayList<DetalleCompra> ();

    @objid ("4fd2fa16-894b-4a97-a0d4-9a2a7cfffc6c")
    public void registrar() {
    }

    @objid ("1818b49a-0c2c-4f5f-9fa6-c35643deb6aa")
    public void calcularTotal() {
    }

    @objid ("a554391f-af0b-4e46-9d34-60deba071c2c")
    public void anular() {
    }

}
