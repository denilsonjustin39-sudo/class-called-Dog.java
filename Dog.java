public class Dog{
 
    private String Name;
    private String Color;
    private int Age;
    private char Gender;
    
    public Dog(String Name, String Color, int Age, char Gender){
        this.Name=Name;
        this.Color=Color;
        this.Age=Age;
        this.Gender = Gender;
    }
    public String getName(){
        return Name;
    }
    public void setName(String name){
        this.Name= Name;

    }
    public String getColor () {
        return Color;

    }
    public void setColor(String Color){
        this.Color= Color;
    }
    public int getAge(){
        return Age;
    }
    public void setAge(int Age){
        this.Age=Age;
    }

    public char getGender(){
        return Gender;
    }
    public void setGender(char Gender){
        this.Gender=Gender;
    }
    public void display(){
        System.out.println("Name:"+Name);
        System.out.println("Color:"+Color);
        System.out.println("Age:"+Age);
        System.out.println("Gender:"+Gender);
    }
    



















}