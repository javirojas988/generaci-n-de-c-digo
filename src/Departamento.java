import java.util.ArrayList;
import java.util.List;
import com.modeliosoft.modelio.javadesigner.annotations.objid;

@objid ("1ecc5f3c-67e9-43fb-ada5-24263b0979be")
public class Departamento {
    @objid ("f5a7a3df-360d-4e01-b895-fc04afd4faf7")
    private String nombre;

    @objid ("62d4fdf9-a774-42f8-a970-2bd3fa9479cc")
    private List<Modulo> listaModulos = new ArrayList<Modulo> ();

    @objid ("a11f737a-a961-4b5a-81b0-d72921b47dde")
    private List<Profesor> listaProfesor = new ArrayList<Profesor> ();

    @objid ("5df36ca9-d992-453a-90bc-a0aa385275bc")
    private CPIFP cPIFP;

    @objid ("82789068-138e-4c69-a1db-44cbb360522e")
    private Profesor profesorJefe;

    @objid ("1a58e460-577a-4230-8668-567a7008b702")
    public void añadirProfesor(final Profesor profesor) {
    }

    @objid ("ed425c3f-cece-4db5-a63d-f4503836ce2c")
    public void quitarProfesor(final Profesor profesor) {
    }

    @objid ("f53ee491-bac8-4512-9f20-51d9afa0da33")
    public Profesor getProfesor(final String nombre) {
        // TODO Auto-generated return
        return null;
    }

    @objid ("31e899f5-f434-4be9-b3fb-1cef7c840ea0")
    public List<Profesor> getListaProfesor() {
        // TODO Auto-generated return
        return null;
    }

    @objid ("8a1255f5-0572-4be5-8945-00eec5ff0925")
    public Departamento(final String nombre) {
    }

}
