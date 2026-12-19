import java.util.Date;
import com.modeliosoft.modelio.javadesigner.annotations.objid;

@objid ("064a5ce6-6e59-4b3c-9dfb-4b16106e6081")
public class Pago {
    @objid ("83618541-b1ff-4515-ab91-069e85add568")
    public int idPago;

    @objid ("3962ec7a-c7d7-4b68-88a0-199f995d74c3")
    public Date fecha;

    @objid ("20112479-2f75-4af7-b943-81aca5459fea")
    public double monto;

    @objid ("bd122641-67a7-4f6d-85d0-8244e5183b3d")
    public String metodoPago;

    @objid ("c5ddaabb-2b1b-4959-a09b-9aacaf2729b5")
    public void registrar() {
    }

    @objid ("495b63cc-657e-4ec4-b879-49fae7a998a2")
    public void validarPago() {
    }

    @objid ("f89f90da-2b79-41b1-9833-f12578b91d88")
    public void anular() {
    }

}
