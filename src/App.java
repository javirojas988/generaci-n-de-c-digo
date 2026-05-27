import java.util.List;

public class App {
    public static void main(String[] args) throws Exception {

        CPIFP cpifp = new CPIFP("Alan Turing", "Severo Ochoa", "666777888");

        Estudiante estudiante1 = new Estudiante("Javier", "6767");
        Estudiante estudiante2 = new Estudiante("Sergio", "6868");
        Estudiante estudiante3 = new Estudiante("Jose David", "6969");

        cpifp.anadirEstudiante(estudiante1);
        cpifp.anadirEstudiante(estudiante2);
        cpifp.anadirEstudiante(estudiante3);

        Departamento departamento1 = new Departamento("Departamento de entorno");
        Departamento departamento2 = new Departamento("Departamente de sostenibilidad");

        Profesor profesor1 = new Profesor("Ana", "Git");
        Profesor profesor2 = new Profesor("Antonio", "Java");
        Profesor profesor3 = new Profesor("Sergio", "JavaScript");
        Profesor profesor4 = new Profesor("Eva", "SQL");

        departamento1.añadirProfesor(profesor1);
        departamento1.añadirProfesor(profesor2);

        departamento2.añadirProfesor(profesor4);
        departamento2.añadirProfesor(profesor3);

        profesor1.setEsJefe(departamento1);
        departamento1.setProfesorJefe(profesor1);
        profesor3.setEsJefe(departamento2);
        departamento2.setProfesorJefe(profesor3);

        cpifp.anadirDepartamento(departamento2);
        cpifp.anadirDepartamento(departamento1);

        //1er cuestion
        System.out.println();
        System.out.printf("1.Datos del departamento");
        System.out.printf("\n----------------------\n");
        System.out.printf("Nombre: %s\nJefe: %s\n", departamento1.getNombre(),departamento1.getProfesorJefe().getNombre());
        System.out.println("=======================================\n");

        //2nd cuestion
        System.out.printf("2.Lista de departamentos");
        System.out.printf("\n----------------------\n");
        List<Departamento> listaDepartamentos = cpifp.getListaDepartamentos();

        for (int i = 0; i < listaDepartamentos.size(); i++) {

            Departamento d = listaDepartamentos.get(i);

            System.out.printf("Departamento: %s\n", d.getNombre());

            System.out.printf("Jefe: %s\nProfesores:\n", d.getProfesorJefe().getNombre());
            

            List<Profesor> listaProfesores = d.getListaProfesor();

            for (int j = 0; j < listaProfesores.size(); j++) {
                Profesor p = listaProfesores.get(j);
                System.out.printf("    - %s | Especialidad: %s\n", p.getNombre(), p.getEspecialidad());
            }

            System.out.printf("- - - - - - - - - -\n");
        }
        System.out.println("=======================================\n");

        //3ra Cuestion
        System.out.println("3.Lista de estudiantes");
        System.out.printf("----------------------\n");
        List<Estudiante> listaEstudiantes = cpifp.getListaEstudiantes();
        for (int i = 0; i < listaEstudiantes.size(); i++) {
            
            Estudiante e = listaEstudiantes.get(i);
            System.out.printf("Estudiante %d : %s\n", i+1 , e.getNombre());
        }
        System.out.println("=======================================\n");

    }
}
