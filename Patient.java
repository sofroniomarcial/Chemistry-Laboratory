public class Patient {

    private String name;
    private int age;
    private char sex;

    public Patient() {
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name =name;
    }

    public int getAge(){
        return age;
    }
    public void setAge(int age){
        if (age > 0){
            this.age = age;
        } else {
            System.out.println("Invalid age. Age must be greater than 0.");
        }
        }

    public char getSex(){
        return sex;
    }
    public void setSex(char sex){
        if (sex == 'M' || sex == 'F'){
            this.sex = sex;
        }
    }
}