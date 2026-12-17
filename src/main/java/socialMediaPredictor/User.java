package socialMediaPredictor;

import java.util.Objects;

/**
 * User class that contains the information for a user
 */
public class User {
    private String username;

    public User(String username){
        this.username=username;
    }
    public String getUsername(){
        return username;
    }

    @Override
    public boolean equals(Object obj){
        if(this==obj){
            return true;
        }
        if(!(obj instanceof User)){
            return false;
        }
        User other = (User) obj;
        return Objects.equals(username, other.username);
    }

    @Override
    public int hashCode(){
        return Objects.hash(username);
    }
    @Override
    public String toString(){
        return username;
    }
}
