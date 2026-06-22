package urlshortner.urlshortner.types;


import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import urlshortner.urlshortner.repository.UrlShortnerRepository;

@Data
@NoArgsConstructor
public class UrlShortnerRequestType {
    public String longUrl;

    public String getLongUrl() {
        return longUrl;
    }
}
