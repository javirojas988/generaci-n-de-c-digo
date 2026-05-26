import java.util.ArrayList;
import java.util.List;
import com.modeliosoft.modelio.javadesigner.annotations.objid;

@objid ("5c73438e-948b-4a72-b63d-257235a34e6f")
public class Estudiante {
    @objid ("d46bb8fb-d483-470a-ace4-1b05c5704c2c")
    private String nombre;

    @objid ("d28d7c8a-b487-4a96-926e-1fd789c926fa")
    private int idenfiticador;

    @objid ("b5931290-3bb8-4b6e-8ba2-c03c2926ca78")
    private List<Modulo> listaModulos = new ArrayList<Modulo> ();

    @objid ("4e5aa281-2052-467c-ae5d-0e26440c6b28")
    private CPIFP cpifp;

    @objid ("a79aa18b-f04e-40bc-8e2b-7df911937cbc")
    public Estudiante(final String nombre, final String identificador) {
        this.nombre = nombre;
        this.idenfiticador = idenfiticador;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getIdenfiticador() {
        return idenfiticador;
    }

    public void setIdenfiticador(int idenfiticador) {
        this.idenfiticador = idenfiticador;
    }

    public List<Modulo> getListaModulos() {
        return listaModulos;
    }

    public void setListaModulos(List<Modulo> listaModulos) {
        this.listaModulos = listaModulos;
    }

    public CPIFP getCpifp() {
        return cpifp;
    }

    public void setCpifp(CPIFP cpifp) {
        this.cpifp = cpifp;
    }

}
