package com.example.myact.helper;

public class StringHelper {

    //set regular expression pattern for email

    public static boolean regexEmailValidationPattern(String email)
    {
        String regex ="([a-zA-Z0-9]+(?:[._+-][a-zA-Z0-9]+)*)@([a-zA-Z0-9]+(?:[.-][a-zA-Z0-9]+)*[.][a-zA-Z]{2,})";

        if(email.matches(regex))
        {
            return true;
        }
        return false;
    }

}
