package urlshortner.urlshortner.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import urlshortner.urlshortner.entity.UrlShortnerEntity;
import urlshortner.urlshortner.repository.UrlShortnerRepository;
import urlshortner.urlshortner.types.UrlLongerRequestType;

@Component
public class ShortUrlToLongUrlService {
    @Autowired
    UrlShortnerRepository urlShortnerRepository;
    public String shortUrlToLongUrl(UrlLongerRequestType urlLongerRequest){
        String shortUrl = urlLongerRequest.getShortUrl();
        UrlShortnerEntity dbObject =  urlShortnerRepository.findByShortUrl(shortUrl);
        System.out.println("dbObject:= " + dbObject);
        return dbObject.getLongUrl();
    }

}
