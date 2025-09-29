package dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Map;

@AllArgsConstructor
@Getter
public class Input 
{
    private String firstName;
    private String lastName;
    private String email;
    private String gender;
    private String dob;
    private String mobile;
    private String hobbies;
    private String subject;
    private String picture;
    private String address;
    private String city;
    private String state;
    private String zip;
    private String comment;


    public static Input decode(Map<String, String> row)
    {
        return new Input(
            row.get("firstName"),
            row.get("lastName"),
            row.get("email"),
            row.get("gender"),
            row.get("dob"),
            row.get("mobile"),
            row.get("hobbies"),
            row.get("subject"),
            row.get("picture"),
            row.get("address"),
            row.get("city"),
            row.get("state"),
            row.get("zip"),
            row.get("comment"));
    }
}