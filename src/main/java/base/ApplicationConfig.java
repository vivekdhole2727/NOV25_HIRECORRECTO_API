package base;

public class ApplicationConfig {

    public static String getEnvDetails() {
        String env = getEnv();
        switch (env.toLowerCase()) {
            case "dev":
                return  "https://restful-booker.herokuapp.com";

            case "qa":
                return "https://restful-booker-qa.herokuapp.com";

            case "prod":
               return "https://restful-booker-prod.herokuapp.com";
            default:
                System.out.println("Invalid environment specified. Defaulting to dev.");
                throw new IllegalArgumentException("Invalid environment: " + env);

        }
    }

    public static String getEnv() {
        String env = System.getProperty("env");
        if (env == null) {
            env = "dev"; // default environment
        }
        return env;
    }
}
