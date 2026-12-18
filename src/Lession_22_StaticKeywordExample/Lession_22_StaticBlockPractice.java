package Lession_22_StaticKeywordExample;

public class Lession_22_StaticBlockPractice {
    public static void main(String[] args) {
       UniversityConfig1.displayUniversity();
        System.out.println("\n first way");
        String universityName1 = UniversityConfig2.universityName1;
        System.out.println("University Name: " + universityName1);
        //or
        System.out.println("\n Alternative way");
        System.out.println(UniversityConfig2.universityName1);
    }
}

class UniversityConfig1{
    static String universityName;
    static{
        universityName = "National Institute of Technology";

    }
    static{
        universityName = "IIT";

    }
    static void displayUniversity(){
        System.out.println("University Name: " + universityName);
    }
}

//Important: Static blocks execute in order
class UniversityConfig2 {
    static String universityName1 = "NIT";
    static {
        System.out.println("First static block");
    }

    static {
        System.out.println("Second static block");
    }

    static {
        System.out.println("Third static block");
    }

}