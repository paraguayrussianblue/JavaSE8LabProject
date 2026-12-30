package workshop.person.entity;

public class PersonEntity {
    private String name;
    private char gender;
    private String SSN;
    private String address;
    private String phone;

    public PersonEntity() {
    }
    public PersonEntity(String name, String SSN, String address, String phone){
        setName(name);
        setSSN(SSN);
        setAddress(address);
        setPhone(phone);
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public char getGender() {
        return gender;
    }
    public void setGender(char gender) {
        this.gender = gender;
    }

    public String getSSN() {
        return SSN;
    }

    public void setSSN(String SSN){
        this.SSN = SSN;
        char genVal = SSN.charAt(6);
        if(genVal == '1'|| genVal == '3'){
            gender = '남';
        }
        else
            gender = '여';
    }

    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }

}
