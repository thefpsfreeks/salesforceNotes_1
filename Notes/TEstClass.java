@IsTest
private class ShopifyWebhookTest {

    // Helper: Generate a valid Shopify HMAC signature
    private static String generateValidHmac(String body, String secret) {
        Blob key = Blob.valueOf(secret);
        Blob data = Blob.valueOf(body);
        Blob mac = Crypto.generateMac('HmacSHA256', data, key);
        return EncodingUtil.base64Encode(mac);
    }

    @IsTest
    static void testValidWebhook() {
        // Arrange
        String secret = 'testsecretkey';
        String body = '{"id":123,"email":"test@example.com"}';

        // Generate HMAC same as Shopify
        String validHmac = generateValidHmac(body, secret);

        // Prepare fake REST request
        RestRequest req = new RestRequest();
        req.requestURI = '/services/apexrest/ShopifyWebhook/';
        req.httpMethod = 'POST';
        req.requestBody = Blob.valueOf(body);
        req.addHeader('X-Shopify-Hmac-Sha256', validHmac);
        req.addHeader('X-Shopify-Topic', 'orders/create');
        req.addHeader('X-Shopify-Shop-Domain', 'testshop.myshopify.com');

        RestResponse res = new RestResponse();

        // Inject into context
        RestContext.request = req;
        RestContext.response = res;

        // Mock verifier to always return true
        // (We can either rely on real logic or stub it)
        Test.startTest();
        ShopifyWebhook.handleWebhook();
        Test.stopTest();

        // Assert response
        System.assertEquals(200, res.statusCode, 'Should return 200 for valid HMAC');
    }

    @IsTest
    static void testInvalidWebhook() {
        // Arrange
        String body = '{"id":999}';
        String invalidHmac = 'fakeSignature==';

        // Prepare fake REST request
        RestRequest req = new RestRequest();
        req.requestURI = '/services/apexrest/ShopifyWebhook/';
        req.httpMethod = 'POST';
        req.requestBody = Blob.valueOf(body);
        req.addHeader('X-Shopify-Hmac-Sha256', invalidHmac);
        req.addHeader('X-Shopify-Topic', 'orders/create');
        req.addHeader('X-Shopify-Shop-Domain', 'testshop.myshopify.com');

        RestResponse res = new RestResponse();

        RestContext.request = req;
        RestContext.response = res;

        // Act
        Test.startTest();
        ShopifyWebhook.handleWebhook();
        Test.stopTest();

        // Assert
        System.assertEquals(401, res.statusCode, 'Should return 401 for invalid HMAC');
    }
}