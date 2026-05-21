import java.util.ArrayList;
import java.util.List;
import com.modeliosoft.modelio.javadesigner.annotations.objid;

@objid ("78240974-b9ae-4df2-aeff-915db4f7c8b1")
public class Profesor {
    @objid ("a39bb736-b699-4bca-bea7-62e9339bc459")
    private String nombre;

    @objid ("a5a9338b-19c1-46ee-8baa-46926a630ff3")
    private String especialidad;

    @objid ("9a66e69b-631a-47fb-a7ec-d1e2a7885e3b")
    public List<Modulo>  = new ArrayList<Modulo> ();

    @objid ("ec97900f-dfc2-4a9a-85f1-a9835302ca9c")
    public List<Departamento>  = new ArrayList<Departamento> ();

    @objid ("8fa54009-ac50-429e-a5b1-4bfe30aa18a8")
    public Departamento ;

    @objid ("81f688ab-db6f-4ae0-b3b1-bac6a6d73374")
    public Profesor(final String nombre, final String especialidad) {
    }

}
