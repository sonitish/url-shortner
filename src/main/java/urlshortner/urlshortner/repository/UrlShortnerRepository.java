package urlshortner.urlshortner.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import urlshortner.urlshortner.entity.UrlShortnerEntity;

public interface UrlShortnerRepository extends JpaRepository<UrlShortnerEntity, String> {
    UrlShortnerEntity findByShortUrl(String shortUrl);
}