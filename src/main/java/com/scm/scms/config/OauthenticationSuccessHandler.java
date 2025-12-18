package com.scm.scms.config;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.DefaultOAuth2User;
import org.springframework.security.web.DefaultRedirectStrategy;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import com.scm.scms.entities.Providers;
import com.scm.scms.entities.User;
import com.scm.scms.helpers.AppContent;
import com.scm.scms.repositories.UserReposiotry;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class OauthenticationSuccessHandler  implements AuthenticationSuccessHandler{
// Logger 
Logger logger=LoggerFactory.getLogger(OauthenticationSuccessHandler.class);

 @Autowired
   private UserReposiotry userRepo;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
            Authentication authentication) throws IOException, ServletException {
               // logger.info("OauthenticationSuccessHandler");

// identify the provider

            var oAuth2AuthenticationToken = (OAuth2AuthenticationToken)authentication;
          
            String authorizedClientRegistrationId = oAuth2AuthenticationToken.getAuthorizedClientRegistrationId();
        //    logger.info(authorizedClientRegistrationId);

                   var oauth2user = (DefaultOAuth2User)authentication.getPrincipal();

                  // oauth2user.getAttributes().forEach((key,value)->{
                  //   logger.info(key +">"+value);
                  // });  

                  User user1 =new User();
                  
                  user1.setPassword("password");
                      user1.setEnabled(true);
                      user1.setUserId(UUID.randomUUID().toString());
                      user1.setEmailVerified(true);
                         user1.setRolelist(List.of(AppContent.userRole));






             if(authorizedClientRegistrationId.equalsIgnoreCase("google")){
              user1.setAbout("this acount is created using google");
             user1.setEmail(oauth2user.getAttribute("email").toString());
             user1.setName(oauth2user.getAttribute("name").toString());
               user1.setProfilLink(oauth2user.getAttribute("picture").toString());
               user1.setProviderUserId(oauth2user.getName());
               user1.setProvider(Providers.GOOGLE);



             }
else if(authorizedClientRegistrationId.equalsIgnoreCase("github")){
  user1.setAbout("this acount is created using github ");
 
 String e;
 if(oauth2user.getAttribute("email")  ==null  ){
  e= oauth2user.getAttribute("login").toString()+"@gmail.com";
 }
else{
  e=oauth2user.getAttribute("email").toString();
}

// String email=oauth2user.getAttribute("email")  !=null ? oauth2user.getAttribute("email").toString()
// : oauth2user.getAttribute("login").toString()+"@gmail.com";


String picture =oauth2user.getAttribute("avatar_url").toString();




String name=oauth2user.getAttribute("login").toString();


String providerid=oauth2user.getName();
user1.setEmail(e);
user1.setName(name);
user1.setProfilLink(picture);
user1.setProviderUserId(providerid);
user1.setProvider(Providers.GITHUB);
}



else if (authorizedClientRegistrationId.equalsIgnoreCase("facebook")){

}
else{
  logger.info("Oauth2authenticationsuccesHandler : unknow");
}

    
              
          User user2 =userRepo.findById(user1.getEmail()).orElse(null);
     
               if(user2==null){
              userRepo.save(user1);
            }
            new DefaultRedirectStrategy().sendRedirect(request, response, "/user/profile");
          }}