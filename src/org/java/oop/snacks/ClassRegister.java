package org.java.oop.snacks;

public class ClassRegister {
    private Student[] register;

        public ClassRegister() {
        this.register = new Student[0];
    }

    public Student[] getRegister(){
        return this.register;
    }

    public void addStudent(Student student){
        Student[] newRegister = new Student[this.register.length + 1];

        for(int i = 0; i < this.register.length; i++){
            newRegister[i] = this.register[i];
        }

        newRegister[newRegister.length - 1] = student;

        this.register = newRegister;
    }

    public String toString(){
        String output = "Registo Studenti: ";
        for(Student student: this.register){
            output +=String.format(" %s;", student.toString());
        }
        return output;
    }
}
