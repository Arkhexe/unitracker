public class Main {
    public static void main(String[] args){
    Member[] members = new Member[5];
    members[0] = new Member (101,"lando","0743215124","Student" );
    members[1] = new Member (101,"Lucy","07483932024","Staff" );
    members[2] = new Member (101,"Abdul","07472151567","Student" );

    System.out.println("Sports facility members");
    System.out.println("=====================================================");

        for (Member member : members) {
            if (member != null) {
                member.DisplayMember();
            }
        }
}}