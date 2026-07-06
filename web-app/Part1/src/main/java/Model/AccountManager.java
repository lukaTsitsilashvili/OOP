package Model;

import java.util.HashMap;

public class AccountManager {
    private HashMap<String, String> map;

    public AccountManager() {
        map = new HashMap<String, String>();
        map.put("Patrick", "1234");
        map.put("Molly", "FloPup");
    }

    public boolean exists(String str){
        return map.containsKey(str);
    }

    public boolean correctMatch(String user, String password){
        if(map.containsKey(user)){
            return map.get(user).equals(password);
        }
        return false;
    }

    public void createAccount(String username, String password){
        map.put(username, password);
    }
}