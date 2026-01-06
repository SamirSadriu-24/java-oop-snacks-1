package org.java.oop.snacks;

public class Main {
    public static void main(String[] args) {
        Student Sabine = new Student("Sabine", "Siemers", 65);
        System.out.println(Sabine.toString());
        System.out.println(Sabine);


        BankAccount SamirSamir = new BankAccount(123456);
        SamirSamir.depositMoney(12.24);
        System.out.println(SamirSamir.getAccountBalance());
        SamirSamir.withDrawMoney(10.00);
        System.out.println(SamirSamir.getAccountBalance());


        ClassRegister Registro = new ClassRegister();
        System.out.println(Registro);
        Registro.addStudent(Sabine);
        System.out.println(Registro);
        
    }   
}
