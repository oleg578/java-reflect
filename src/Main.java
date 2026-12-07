public class Main {
    public static void main(String[] args) {
        Config MyConfig = new Config();
        System.out.println("========== before ===========");
        System.out.println(MyConfig);
        System.out.println();
//        MyConfig.setMaxUsers(Integer.MAX_VALUE);
//        MyConfig.setSecretPrefix("HACKED_");
        try {
            Hack.changePrivateFieldValueOf(MyConfig, "maxUsers", Integer.MAX_VALUE);
            Hack.changePrivateFieldValueOf(MyConfig, "secretPrefix", "HACKED_");
        } catch (NoSuchFieldException e) {
            e.printStackTrace();
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
        System.out.println("========== after ===========");
        System.out.println(MyConfig);
    }

}
