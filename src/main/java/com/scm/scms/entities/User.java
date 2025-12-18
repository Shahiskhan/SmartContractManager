package com.scm.scms.entities;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class User implements UserDetails {

  
private String userId;

 @Column(name="user_name",nullable = false)
private String  name;

@Id
@Column(unique = true,nullable = false)
private String  email;
@Getter(value = AccessLevel.NONE)
private String  password;
@Column(length = 1000)
private String  about;
@Column(length = 1000)
private String  profilLink;
private String phoneNumber;

@Getter(value = AccessLevel.NONE)
private boolean enabled=true;
private boolean emailVerified=false;
private boolean phoneVerified=false;

// how user signup 
@Enumerated(value=EnumType.STRING)
private Providers provider=Providers.SELF;
private String providerUserId;

@OneToMany(mappedBy = "user" , cascade = CascadeType.ALL , fetch = FetchType.LAZY , orphanRemoval = true)
private List<Contact>contacts=new ArrayList<>();


// user detail methods
@ElementCollection(fetch = FetchType.EAGER)
private List<String>rolelist=new ArrayList<>();

@Override
public Collection<? extends GrantedAuthority> getAuthorities() {
  Collection<SimpleGrantedAuthority>roles =rolelist.stream().map(role -> new SimpleGrantedAuthority(role)).collect(Collectors.toList());
return roles;
}

@Override
public String getUsername() {
 return this.email;
}

@Override
public boolean isAccountNonExpired() {
return true ;
}

@Override
public boolean isAccountNonLocked() {
 return true;
}

@Override
public boolean isCredentialsNonExpired() {
return true;
}

@Override
public String getPassword(){
    return password;

}

@Override
public boolean isEnabled() {
  return true;
}

}
