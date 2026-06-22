package urlshortner.urlshortner;

import static urlshortner.urlshortner.service.LongUrlToShortUrl.generateHash;

public class HashTest {

    void testHash(){
        generateHash(125);
    }
}
