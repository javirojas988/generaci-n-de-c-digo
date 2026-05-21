import java.util.ArrayList;
import java.util.List;
import com.modeliosoft.modelio.javadesigner.annotations.objid;

@objid ("3b2b01bd-b07c-4afc-b0c0-0d53691fac5d")
public class CPIFP {
    @objid ("b306314c-c767-49ee-b88e-c5e2be7be593")
    private String nombre;

    @objid ("6cc359aa-20ac-498b-8336-ce45c7ec9cd2")
    private String direccion;

    @objid ("577f863e-01d1-4967-9507-1b4df00a8e98")
    private String telefono;

    @objid ("cb7cabbc-eca5-41be-89c0-bab8b9836ab0")
    public List<Estudiante> listaEstudiantes = new ArrayList<Estudiante> ();

    @objid ("51b26a81-d708-4117-a71b-559adb4e2be1")
    public void anadirEstudiante(final Estudiante estudiante) {
    }

    @objid ("3d8ca8ba-b15e-4280-86d0-24d635eb0ed5")
    public void eliminarEstudiante(final Estudiante estudiante) {
    }

    @objid ("ca4b4374-5c0d-4dc1-b690-38777b4d12d7")
    public void anadirDepartamento(final Departamento departamento) {
    }

    @objid ("ae36d9fd-08ee-481a-af59-a3ef3a1e10a3")
    public void eliminarDepartamento(final Departamento departamento) {
    }

    @objid ("564210aa-6927-4a99-b64e-7011e640e098")
    public Estudiante getEstudiante(final int identificador) {
        // TODO Auto-generated return
        return null;
    }

    @objid ("cbe59da2-f98a-47ab-8a64-5125f23dba57")
    public Departamento getDepartamento(final String nombre) {
        // TODO Auto-generated return
        return null;
    }

    @objid ("b2fc41ec-e113-4f07-88ff-6b0aaf86cb09")
    public List<Estudiante> getListaEstudiantes() {
        // TODO Auto-generated return
        return null;
    }

    @objid ("c030e937-63d3-4b19-9b2e-b5167c9d727c")
    public List<Departamento> getListaDepartamentos() {
        // TODO Auto-generated return
        return null;
    }

    @objid ("e7904e13-e31c-4bfc-8ef2-208452d5b462")
    public CPIFP(final String nombre, final String direccion, final String telefono) {
        this.nombre=nombre;
    }

}
