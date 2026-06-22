package urlshortner.urlshortner.service;
import java.io.*;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import urlshortner.urlshortner.controller.UrlShortner;
import urlshortner.urlshortner.entity.UrlShortnerEntity;
import urlshortner.urlshortner.repository.UrlShortnerRepository;
import urlshortner.urlshortner.types.UrlShortnerRequestType;

@Component
public class LongUrlToShortUrl {

    @Autowired
    UrlShortnerRepository urlShortnerRepository;
    public String longUrlToShortUrl(UrlShortnerRequestType urlShortnerRequest){
        UrlShortnerEntity entity = new UrlShortnerEntity();
        entity.setLongUrl(urlShortnerRequest.getLongUrl());
        entity.setCreated_at(Instant.now());
        UrlShortnerEntity dbEntity =  urlShortnerRepository.save(entity);
        Long primiaryId = dbEntity.getId();
        String hashedValue = generateHash(primiaryId);
        System.out.println("hashedValue= " + hashedValue);
        dbEntity.setShortUrl(hashedValue);
        UrlShortnerEntity updatedDbEntity = urlShortnerRepository.save(dbEntity);
        System.out.println("UpdatedDb:= "+ updatedDbEntity);
        return "for now  ok";

    }

    public static String generateHash(long no){
        ArrayList<Long> list = new ArrayList<>();
        while(no > 0){
            System.out.println("no= " + no);
            long r = no % 62;
            System.out.println("r= " + r);
            list.add(r);
            no=no/62;
            System.out.println("uno= " + no);
        }
        Collections.reverse(list);
        System.out.println("GenerateHas: " + list);

        String BASE62 = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String hash = "";
        for(int i=0;i<list.size();i++){
            int number = (list.get(i)).intValue();
            char hashedChar = BASE62.charAt(number);
            hash += hashedChar;
        }
        System.out.println("hasedValue= " + hash);
        return hash;
    }
}

