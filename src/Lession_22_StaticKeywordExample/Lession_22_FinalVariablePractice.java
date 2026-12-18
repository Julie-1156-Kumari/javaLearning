package Lession_22_StaticKeywordExample;

public class Lession_22_FinalVariablePractice {
    public static void main(String[] args) {
        CompanyPolicy.displayPolicy();
        //CompanyPolicy.MAX_WORKING_HOURS = 4; -> Compilation error
        //Because MAX_WORKING_HOURS is declared as final
    }
}

class CompanyPolicy{
    static final String COMPANY_NAME = "Global Technologies";
    static final int MAX_WORKING_HOURS = 8;
    static final double BONUS_RATE = 10.0;

    static void displayPolicy(){
        System.out.println("Company Name: " + COMPANY_NAME);
        System.out.println("Max Working Hours: " + MAX_WORKING_HOURS);
        System.out.println("Bonus Rate: " + BONUS_RATE);
    }
}


/* One important additional concept
* final StringBuilder companyName = new StringBuilder("Global Technologies");
    companyName.append(" India");
*
* This is allowed!
    Why?
    - Because final prevents reassignment of the reference,
      but it does not necessarily make the referenced object immutable.
      *
      * companyName = new StringBuilder("Another Company"); //This is not allowed
*  */