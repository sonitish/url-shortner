package urlshortner.urlshortner.types;


import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@Data
@NoArgsConstructor
public class UrlLongerRequestType {
    public String shortUrl;

//    public String getShortUrl() {
//        return shortUrl;
//    }
}
