public class UserModel {
    public boolean walidujLogowanie(String user, String pass){
        try {
            Thread.sleep(5000);
            return user.equals("admin") && pass.equals("haslo123");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
