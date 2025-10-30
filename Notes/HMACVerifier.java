public with sharing class ShopifyWebhookVerifier {
    // Fetch secret from custom metadata
    public static String getSecret() {
        Integration_Settings__mdt s = [SELECT Shopify_Webhook_Secret__c FROM Integration_Settings__mdt LIMIT 1];
        return s != null ? s.Shopify_Webhook_Secret__c : null;
    }

    public static Boolean verify(Blob rawBody, String shopifyHmacHeader) {
        if(rawBody == null || shopifyHmacHeader == null) return false;
        String secret = getSecret();
        if(secret == null) return false;
        Blob key = Blob.valueOf(secret);
        Blob mac = Crypto.generateMac('HmacSHA256', rawBody, key);
        String computed = EncodingUtil.base64Encode(mac);
        return computed == shopifyHmacHeader;
    }
}