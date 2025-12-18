console.log("script loaded");

let currentTheme=getTheme();


document.addEventListener('DOMContentLoaded',()=>{
    changeTheme();
})


function changeTheme(){
    changePagetheme(currentTheme,currentTheme);


 const changeThemebutton= document.querySelector("#theme_change_button");



changeThemebutton.addEventListener("click",(event)=>{
    const oldtheme = currentTheme;
    console.log("button click");

    if(currentTheme=="dark")
   {
        currentTheme="light";
     }
    else
    {
        currentTheme="dark";
    }

    changePagetheme(currentTheme , oldtheme);

}
);

}



function setTheme(theme){
    localStorage.setItem("theme",theme);
}


function getTheme(){
let theme=localStorage.getItem("theme");
return theme  ? theme : "light";
}

function changePagetheme(theme , oldtheme){
setTheme(theme);
document.querySelector("html").classList.remove(oldtheme);
document.querySelector("html").classList.add(theme);

document.querySelector("#theme_change_button").querySelector("span").textContent=
  theme=="dark" ? "Light" : "Dark";

}