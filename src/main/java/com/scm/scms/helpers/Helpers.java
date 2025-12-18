package com.scm.scms.helpers;

import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.OAuth2User;



public class Helpers {

    public static String getEmailOfLoggedinUser(Authentication authentication){



if(authentication instanceof OAuth2AuthenticationToken){

    var oAuth2AuthenticationToken = (OAuth2AuthenticationToken)authentication;
    var clientid = oAuth2AuthenticationToken.getAuthorizedClientRegistrationId();
    var oauth2User=(OAuth2User)authentication.getPrincipal();
    String username="";


    if(clientid.equalsIgnoreCase("google"))
                     {

                          username=oauth2User.getAttribute("email").toString();
                         System.out.println("login with google");

                      }
    else if(clientid.equalsIgnoreCase("github"))
    {

                    if(oauth2User.getAttribute("email")  ==null  )
                              {
                                     username= oauth2User.getAttribute("login").toString()+"@gmail.com";
                              }
                     else{
                               username=oauth2User.getAttribute("email").toString();
                          }
    System.out.println("login with githun");
}
    return username;

}

else{
System.out.println("login with local database");
    return authentication.getName();
} }
}
