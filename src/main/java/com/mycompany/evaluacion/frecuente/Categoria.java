import java.util.ArrayList;
import java.util.List;
import com.modeliosoft.modelio.javadesigner.annotations.objid;

@objid ("1a6ddc2c-2afb-4264-82d2-438ef7c04a4f")
public class Categoria {
    @objid ("9ebae400-4475-4ba5-a4e1-ffe298d91f0b")
    public int idCategoria;

    @objid ("51bc7859-3ccf-41e3-a480-e36f56c2404b")
    public String nombre;

    @objid ("7d3fd6af-e555-4478-8040-f6dada6a86bb")
    public String descripcion;

    @objid ("0c24c66c-a4fc-43c6-9784-a046f4654c4f")
    public List<Producto> producto = new ArrayList<Producto> ();

    @objid ("793e8bdf-0902-44c9-b380-539a6215f988")
    public void registrar() {
    }

    @objid ("557e3834-c4b9-489f-9f1f-3040bb651eac")
    public void actualizar() {
    }

}
