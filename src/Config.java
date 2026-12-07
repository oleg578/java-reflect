public class Config {
    private final int maxUsers;
    private final String secretPrefix;


    public Config() {
        maxUsers = 100;
        secretPrefix = "APP_";
    }

    public int getMaxUsers() {
        return maxUsers;
    }

//    public void setMaxUsers(int maxUsers) {
//        MAX_USERS = maxUsers;
//    }

    public String getSecretPrefix() {
        return secretPrefix;
    }

//    public void setSecretPrefix(String secretPrefix) {
//        SECRET_PREFIX = secretPrefix;
//    }

    public String toString() {
        return "Config:\nmaxUsers:     " + maxUsers + "\nsecretPrefix: " + secretPrefix;
    }
}
