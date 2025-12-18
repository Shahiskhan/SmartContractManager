package com.scm.scms.services.impl;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.cloudinary.Cloudinary;
import com.cloudinary.Transformation;
import com.cloudinary.utils.ObjectUtils;
import com.scm.scms.helpers.AppContent;
import com.scm.scms.services.ImageService;

@Service
public class ImageServiceImplimentation  implements ImageService{

 

   @Autowired
    private Cloudinary cloudinary;


   

    @Override
    public String uploadImage(MultipartFile contactimage,String filename) {
       
        try {
            byte[] data=new byte[contactimage.getInputStream().available()];
            contactimage.getInputStream().read(data);

            cloudinary.uploader().upload(data, ObjectUtils.asMap(
           "public_id",filename
            ));


            return  this.GetUrlFromPublicId(filename);

        } catch (IOException e) {
          
            return null;
        }




      
       
    }

    @Override
    public String GetUrlFromPublicId(String publicID) {
    
        return  cloudinary
        .url()
        .transformation(
            new Transformation<>()
            .width(AppContent.IMAGE_WEIDTH)
            .height(AppContent.IMAGE_HEIGHT)
            .crop(AppContent.IMAGE_CROP)
        )
        .generate(publicID);
    }

}
