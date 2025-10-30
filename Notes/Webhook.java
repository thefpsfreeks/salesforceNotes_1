@RestResource(urlMapping='/ShopifyWebhook/*')
global with sharing class ShopifyWebhook {
    @HttpPost
    global static void handleWebhook() {
        System.debug('ShopifyWebhook:');
        RestRequest req = RestContext.request;
        RestResponse res = RestContext.response;

        // Raw body (important: use Blob for exact bytes)
        Blob rawBody = req.requestBody;
        String hmac = req.headers.get('X-Shopify-Hmac-Sha256');
        String topic = req.headers.get('X-Shopify-Topic');
        String shop = req.headers.get('X-Shopify-Shop-Domain');

        System.debug('ShopifyWebhook: ' +hmac +' '+ topic + ' ' + shop);
        // Optional: validate shop domain
        //String expectedShop = [SELECT Shopify_Shop_Domain__c FROM Integration_Settings__mdt LIMIT 1].Shopify_Shop_Domain__c;
        //if(expectedShop != null && shop != expectedShop) {
          //  res.statusCode = 401;
            //return;
        //}

        if(!ShopifyWebhookVerifier.verify(rawBody, hmac)) {
            res.statusCode = 401;
            return;
        }

        // Enqueue payload for processing (fast response to Shopify)
        String payload = rawBody.toString(); // small enough usually
        System.enqueueJob(new ShopifyWebhookProcessor(topic, payload));

        // 200 quickly so Shopify doesn't retry
        res.statusCode = 200;
    }
}