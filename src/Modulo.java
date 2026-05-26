import java.util.ArrayList;
import java.util.List;
import com.modeliosoft.modelio.javadesigner.annotations.objid;

@objid ("7460333a-e33c-4bb1-927c-3579180bc8cd")
public class Modulo {
    @objid ("5356c9b2-fa89-4465-bbd5-ded5e136fb5a")
    private String nombre;

    @objid ("c8555f8b-7078-4d59-98b4-f6e6b2b0ac88")
    private Departamento departamento;

    @objid ("24c6e950-9f68-4744-a425-e10fdf939834")
    private List<Estudiante> listaEstudiantes = new ArrayList<Estudiante> ();

    @objid ("91b09f78-ae62-4233-9445-161ecdbbceaa")
    private List<Profesor> listaProfesores = new ArrayList<Profesor> ();

    @objid ("20806fdb-1734-4db3-b1b4-f76dff086963")
    public Modulo(final String nombre) {
        this.nombre = nombre ;
    }

    
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
