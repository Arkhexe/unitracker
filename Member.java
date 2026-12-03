public class Member {
    private int MemberID;
    private String name;
    private String contactDetails;
    private String membershipType;

    public Member(int memberID, String name, String contactDetails, String membershipType){
        this.MemberID = memberID;
        this.name = name;
        this.contactDetails = contactDetails;
        this.membershipType = membershipType;
    }

    public int getMemberID() {
        return MemberID;
    }
    public void DisplayMember(){
        System.out.println("---------------------------------------------------");
        System.out.println("Member ID: " + MemberID);
        System.out.println("Contact info: " + contactDetails);
        System.out.println("Name: " + name);
        System.out.println("Membership type: " + membershipType);
        System.out.println("---------------------------------------------------");
    }
}
