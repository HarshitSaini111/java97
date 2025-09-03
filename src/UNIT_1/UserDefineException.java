package UNIT_1;

public class UserDefineException {
    public void validate(int age) throws InvalidAgeException {//method of a class
        if(age<18)
            throw new InvalidAgeException("cannot caste vote,age less than 18");
        else
            System.out.println("Eligible to vote");
    }
}
