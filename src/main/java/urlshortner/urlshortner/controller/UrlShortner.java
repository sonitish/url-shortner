package urlshortner.urlshortner.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import urlshortner.urlshortner.repository.UrlShortnerRepository;
import urlshortner.urlshortner.service.LongUrlToShortUrl;
import urlshortner.urlshortner.service.ShortUrlToLongUrlService;
import urlshortner.urlshortner.types.UrlLongerRequestType;
import urlshortner.urlshortner.types.UrlShortnerRequestType;

@RestController
public class UrlShortner {

    @Autowired
    LongUrlToShortUrl urlService;
    @Autowired
    ShortUrlToLongUrlService shortUrlToLongUrlService;


    @PostMapping("url-shortner")
    public String urlShortner(@RequestBody UrlShortnerRequestType urlShortnerRequest){
        System.out.println("longUrl: " + urlShortnerRequest.longUrl);
        return urlService.longUrlToShortUrl(urlShortnerRequest);
    }

    @PostMapping("url-long")
    public String urlShortner(@RequestBody UrlLongerRequestType urlLongerRequest){
        System.out.println("shorUrl: " + urlLongerRequest.shortUrl);
        return shortUrlToLongUrlService.shortUrlToLongUrl(urlLongerRequest);
    }
}
