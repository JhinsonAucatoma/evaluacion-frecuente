import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import com.modeliosoft.modelio.javadesigner.annotations.objid;

@objid ("06a31c21-51ec-46a6-bf6f-c7d4be71ba2f")
public class Venta {
    @objid ("249dec5e-2919-432c-83bf-f36fcedd2386")
    public int idVenta;

    @objid ("b1f37036-d993-4126-b07a-575f4a5961c1")
    public Date fecha;

    @objid ("ac6e59bd-6419-4d40-969b-daf9db826a08")
    public double total;

    @objid ("4a3a80b7-ceaf-48e5-a536-e3a168d9a092")
    public String estado;

    @objid ("e42bfcde-1e55-496e-8bae-afa7d1958bea")
    public List<DetalleVenta> detalleVenta = new ArrayList<DetalleVenta> ();

    @objid ("afef1836-9a2e-4707-a745-b6153f9c354a")
    public List<Pago> pago = new ArrayList<Pago> ();

    @objid ("a89401d4-e16c-4f60-8d78-3917f9503870")
    public void registrar() {
    }

    @objid ("8f39e3cc-30cb-4b78-97ed-c27975421c7f")
    public void calcularTotal() {
    }

    @objid ("3ab8d44b-8764-4783-99d4-7efabf24ddcb")
    public void anular() {
    }

}
