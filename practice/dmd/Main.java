package q1;
class Bank{
    public double getRateOfInterest(){
        return 2.4;
    }
}
class Axis extends Bank{
    public double getRateOfInterest(){
        return 0.3;
    }
}
public class Main{
    public static void main(String[] args){
        Bank bank;
        bank= new Bank();
        System.out.println(bank.getRateOfInterest());
        bank= new Axis();
        System.out.println(bank.getRateOfInterest());
    }
}
//dynamic method dispatch




package q2;
class Acc{
    public void CalSal(double salary){
        System.out.println("Acc" + salary);
    }
    public void CalSal(double salary,double bonus){
        System.out.println("Acc" + (salary+bonus));
    }
    public void CalSal(double salary, double bonus, double tax){
        System.out.println("Acc" + (salary+bonus-tax));
    }
}
class Emp{
    public void CalSal(double salary){
        System.out.println("Emp" + salary);
    }
    public void CalSal(double salary,double bonus){
        System.out.println("Emp" + (salary+bonus));
    }
    public void CalSal(double salary, double bonus, double tax){
        System.out.println("Emp" + (salary+bonus-tax));
    }
}

public class Main{
    public static void main(String[] args){

        Acc acc= new Acc();
        acc.CalSal(30000);
        acc.CalSal(30000,3000);
        acc.CalSal(30000,3000,300);
    
        Emp emp= new Emp();
        emp.CalSal(10000);
        emp.CalSal(10000,1000);
        emp.CalSal(10000,1000,100);
    }
}
//overidding





package q3;
class Emp{
    String name;
    int id;
    double sal;
    String address;

    public String toString(){
        return "Emp(name="+name+", id="+id+", sal="+sal+", address="+address+")";
    }

        public Emp(String name,int id,double sal, String address){
            this.name=name;
            this.id=id;
            this.sal=sal;
            this.address=address;
        }
        void displayInfo(){
            System.out.println("Name" + name);
            System.out.println("id" + id);
            System.out.println("sal" + sal);
            System.out.println("address" + address);
        }
    }
    public class Main{
        public static void main(String[] args){
            Emp emp= new Emp("nikita", 11, 120000, "kandivali");
            System.out.println(emp);
            emp.displayInfo();
        }
    }
//display & tostring




package q4;
class Manager{

    String a= "play";
    String b= "eat";

    public Manager(){
        System.out.println("Parent Constructor");
    }
    void displayInfo(){
        System.out.println("Parent class method");
    }
}
class Emp extends Manager{
    public Emp(){
        super();
        System.out.println("child");
        System.out.println(super.a);
        System.out.println(super.b);   
    }
void displayInfo(){
    super.displayInfo();
}
}
public class Main{
    public static void main(String[] args){
        Emp emp=new Emp();
        emp.displayInfo();
    }
}
//super





package q5;
class Emp{
private String name;
private double sal;
private int id;
 
public void setId(int Id){
    this.id=Id;
}
public int getId(){
    return id;
}
public void setName(String Name){
    this.name=Name;
}
public String getName(){
    return name;
}
public void setSal(double Sal){
    this.sal=Sal;
}  
public double getSal(){
    return sal;
}
}
public class Main{
    public static void main(String[] args){

        Emp emp= new Emp();

        emp.setId(1);
        emp.setName("nikita");
        emp.setSal(12000);
        System.out.println(emp.getId());
         System.out.println(emp.getName());
          System.out.println(emp.getSal());
    }
}
//pojo




package com.hospital.staff.doctor.salary;
public class Salary{
    protected double CalSal(double amt,double tax){
        return amt-tax;
    }
}
package temp;
public class Demo1 extends com.hospital.staff.doctor.salary.Salary{
    public static void main(String[] args){
        Demo1 d1= new Demo1();
        System.out.println(d1.CalSal(1000,122));
    }
}
package temp;
import com.hospital.staff.doctor.salary.Salary;
public class Demo2 extends Salary{
    Demo2 d2 = new Demo2();
     System.out.println(d2.CalSal(100,12));
}
//com....




package q7;
class Main{
    public String a="public";
    private String b="private";
    protected String c="protected";
    String d="default";

    public static void main(String[] args){
    Main main = new Main();
    System.out.println(main.a);
    System.out.println(main.b);
    System.out.println(main.c);
    System.out.println(main.d);
    }
}
class Main1{
    public static void main(String[] args){
        Main main = new Main();
        System.out.println(main.a);
        System.out.println(main.c);
        System.out.println(main.d);
    }
}
package q7temp;
import q7.Main;
public Demo extends Main{
public static void main(String[] args){
    Main main = new Main();
    System.out.println(main.a);
    System.out.println(main.c);
}
}
//3pd





package q8;
class Emp{
    String name;
    int id;
    String add;
    double sal;

    public Emp(String name,int id,String add,double sal){
        this.name=name;
        this.id=id;
        this.name=nanme;
        this.add=add;
        this.sal=sal;
    }
   public String toString(){
    return "Emp(name="+name+",id="+id+",add="+add+",sal="+sal+")";
   }

void displayInfo(){
    System.out.println("Name"+name);
    System.out.println("id"+id);
    SSystem.out.println("add"+add);
    System.out.println("sal"+sal);
}
}
public class Main{
    public static void main(String[] args){

        Emp emp= new Emp("nikita", 2, "kandiwali", 120000);
        
        emp.displayInfo();
        System.out.println(emp);
    }
}
//parameterised constructor





package q9;
class Address{
    String add1;
    String add2;

    public String toString(){
        return "Address(add1="+add1+",add2="+add2+")";
    }
    public Address(String add1,String add2){
        this.add1=add1;
        this.add2=add2;
    }
}
class Hobbies{
    String h1;
    String h2;

    public String toString(){
        return "Hobbies(h1="+h1+",h2="+h2+")";
    }
    public Hobbies(String h1,String h2){
        this.h1=h1;
        this.h2=h2;
    }
}
class Emp{
    String name;
    int id;
    Address address;
    Hobbies hobbies;

    public String toString(){
        return "Emp(name="+name+",id="+id+",address="+address+",hobbies=
        "+hobbies+")";
    }
    public Emp(String name,int id,Address address,Hobbies hobbies){
        this.name=name;
        this.id=id;
        this.address=address;
        this.hobbies=hobbies;
    }
void displayInfo(){
    System.out.println("Name"+name);
    System.out.println("Id"+id);
    System.out.println("Address"+address);
    System.out.println("Hobbies"+hobbies);
}
}
public class Main{
    public static void main(String[] args){
        Emp emp= new Emp("nikku", 1, "kandu", "travel");
        Address address = new Address("kandu", "bori");
        Hobbies hobbies= new Hobbies("eat", "play");

        System.out.println(emp);
          System.out.println(emp.address.add1);
            System.out.println(emp.hobbies.h1);
    }
}
//containment




package q10;
class Emp{
    public void CalSal(double salary){
          System.out.println("Salary" + salary);
    }
    public void CalSal(double salary,double bonus){
          System.out.println("Salary with bonus" + (salary+bonus));
    }
    public void CalSal(double salary){
          System.out.println("Salary with and tax" + (salary+bonus-tax));
    }
}
public class Main{
    public static voidmain(String[] args){
        Emp emp = new Emp();
        emp.CalSal(12000);
        emp.CalSal(120000,332);
        emp.CalSal(122333,4545,344);
    }
}
//overloading




package q11;
class Emp{
    String name;
    int id;
     
    public Emp(String name,int id){
        this.id=id;
        this.name=name;
    }
    public String toString(){
        return "Emp(id="+id+",name="+name+")";
    }
    protected void finalize() throws Throwable{
        System.out.println("object detected");
    }
}
public class Main{

    public static void main(String[] args){

        Emp emp=new Emp(1,"nikita");

        System.out.println(emp);
        emp=null;
        System.out.println.gc();
    }
    }
//finalize method






package operation;
public Interface Srs{
void add();
void update();
void delete();
void show();
}

package operationimplementor;
import operation.Srs;
public absrtact class ProjectManager implament Srs{
}

package operationimplementor;
public class TL extends ProjectManager{
    public void add(){
    }
    public void update(){
    }
    public void delete(){
    }
    public void show(){
    }
}

package devs;
import operationimplementor.TL;
public class Dev1 extends TL{
    public void add(){
        System.out.println("Add.....");
    }
}
public class Dev2 extends TL{
    public void update(){
        System.out.println("Update.....");
    }
}
public class Dev3 extends TL{
    public void delete(){
        System.out.println("Delete.....");
    }
}
public class Dev extends TL{
    public void show(){
        System.out.println("Show.....");
    }
}

package master;
import devs.Dev1;
import devs.Dev2;
import devs.Dev3;
import devs.Dev4;
public class Main{
public static void main(String[] args){
    Dev1.dev1= new Dev1();
    dev1.add();
    Dev1.dev2= new Dev2();
    dev1.update();
    Dev1.dev3= new Dev3();
    dev1.delete();
    Dev1.dev4= new Dev4();
    dev1.show();
}
}
//  git config --global user.email "singhnikita92241@gmail.com"
//   git config --global user.name "Nikita Singh"
