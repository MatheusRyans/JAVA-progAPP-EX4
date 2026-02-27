public class Aluno {

    private String name;
    private String matricula;
    private int age;

    public Aluno(){

    }

    public Aluno(String name, int age, String matricula) {
        this.name = name;
        this.age = age;
        this.matricula =matricula;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
