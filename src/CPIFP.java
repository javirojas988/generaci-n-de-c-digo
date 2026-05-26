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
    private List<Estudiante> listaEstudiantes = new ArrayList<Estudiante> ();

    @objid ("5c4548a8-1fbc-44a5-8e9a-4621c380b8d2")
    private List<Departamento> listaDepartamentos = new ArrayList<Departamento> ();

    @objid ("51b26a81-d708-4117-a71b-559adb4e2be1")
    public void anadirEstudiante(final Estudiante estudiante) {
        listaEstudiantes.add(estudiante);
    }

    @objid ("3d8ca8ba-b15e-4280-86d0-24d635eb0ed5")
    public void eliminarEstudiante(final Estudiante estudiante) {
        listaEstudiantes.remove(estudiante);
    }

    @objid ("ca4b4374-5c0d-4dc1-b690-38777b4d12d7")
    public void anadirDepartamento(final Departamento departamento) {
        listaDepartamentos.add(departamento);
    }

    @objid ("ae36d9fd-08ee-481a-af59-a3ef3a1e10a3")
    public void eliminarDepartamento(final Departamento departamento) {
        listaDepartamentos.remove(departamento);
    }

    @objid ("564210aa-6927-4a99-b64e-7011e640e098")
    public Estudiante getEstudiante(int identificador) {
        Estudiante miEstudiante = null;

        for (int i = 0; i < listaEstudiantes.size(); i++) {

            int ident=listaEstudiantes.get(i).getIdenfiticador();
            if ( ident == identificador ) {
                miEstudiante = listaEstudiantes.get(i);
            }
        }
        return miEstudiante ;
    }

    @objid ("cbe59da2-f98a-47ab-8a64-5125f23dba57")
    public Departamento getDepartamento(final String nombre) {
        Departamento miDepartamento = null;

        for (int i = 0; i < listaDepartamentos.size(); i++) {

            String nombreTemporal = listaDepartamentos.get(i).getNombre();
            if ( nombreTemporal.equals(nombre) ) {
                miDepartamento = listaDepartamentos.get(i);
            }
        }
        return miDepartamento;
    }

    @objid ("b2fc41ec-e113-4f07-88ff-6b0aaf86cb09")
    public List<Estudiante> getListaEstudiantes() {
        return listaEstudiantes;
    }

    @objid ("c030e937-63d3-4b19-9b2e-b5167c9d727c")
    public List<Departamento> getListaDepartamentos() {
        return listaDepartamentos;
    }

    @objid ("e7904e13-e31c-4bfc-8ef2-208452d5b462")
    public CPIFP(final String nombre, final String direccion, final String telefono) {
        this.nombre=nombre;
        this.direccion = direccion;
        this.telefono=telefono;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    

}
