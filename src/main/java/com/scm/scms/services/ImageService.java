package com.scm.scms.services;

import org.springframework.web.multipart.MultipartFile;

public interface ImageService {

     String uploadImage(MultipartFile contactimage ,String filename) ;

     String GetUrlFromPublicId(String publicID);

}
