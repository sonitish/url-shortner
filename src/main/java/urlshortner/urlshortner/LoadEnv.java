package urlshortner.urlshortner;

public class LoadEnv {

    public static AppEnv loadEnv(){
        String envStr = System.getenv("APP_ENV");


        if(envStr == null){
            System.out.println("App env not provided using Dev env: ");
            return AppEnv.DEV;
        }
        else{
            AppEnv env = AppEnv.valueOf(envStr.toUpperCase());
            System.out.println("env value from application context:= " + env);
            return env;
        }
    }

}
