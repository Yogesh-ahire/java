// class Alien{

//     private final int id;
//     private final String name;
//     public Alien(int id, String name) {
//         this.id = id;
//         this.name = name;
//     }
//     public int getId() {
//         return id;
//     }
//     public String getName() {
//         return name;
//     }
//     @Override
//     public String toString() {
//         return "Alien [id=" + id + ", name=" + name + ", getName()=" + getName() + ", getClass()=" + getClass() + "]";
//     }
//     @Override
//     public int hashCode() {
//         final int prime = 31;
//         int result = 1;
//         result = prime * result + id;
//         result = prime * result + ((name == null) ? 0 : name.hashCode());
//         return result;
//     }
//     @Override
//     public boolean equals(Object obj) {
//         if (this == obj)
//             return true;
//         if (obj == null)
//             return false;
//         if (getClass() != obj.getClass())
//             return false;
//         Alien other = (Alien) obj;
//         if (id != other.id)
//             return false;
//         if (name == null) {
//             if (other.name != null)
//                 return false;
//         } else if (!name.equals(other.name))
//             return false;
//         return true;
//     }

//     // if you want the data which is immutable and you just have to store it you dont want to perform any other operations use record!
//     // above given code and methods can be impelementd by record..
    
// }

record Alien(int id, String name){ 
    // and that is how you get functionality of 40 lines of code in one line
    // this record have the contructor with the parameter or the declared variables in Class 
    // and all the methods implemented we have seen in above code 
    // you can modify the constructor 
    // add the contructors but that should call the constructor difined in record defination 
    // you can add checks for values in constructor
    // you can declare the metnods anyhow - normal, static, final
    // you can declare the variavle inside but only static not the any type of instance varible 
 
}


public class RecordClass {
    public static void main(String[] args) {

        Alien a1 = new Alien(1, "yogesh");
        Alien a2 = new Alien(2, "harsh");

        System.out.println(a1.equals(a2));
        System.out.println(a2.id());
        System.out.println(a1.name());
        System.out.println(a1);
        
    }
}
