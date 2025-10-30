public with sharing class ShopifyWebhookProcessor implements Queueable, Database.AllowsCallouts {
    private String topic;
    private String payload;
    public ShopifyWebhookProcessor(String topic, String payload) {
        this.topic = topic;
        this.payload = payload;
    }

    public void execute(QueueableContext ctx) {
        if(payload == null) return;
        Object json = JSON.deserializeUntyped(payload);
        if(!(json instanceof Map<String,Object>)) return;
        Map<String,Object> data = (Map<String,Object>) json;

        try {
            switch on topic {
                when 'orders/create' { ShopifyService.processOrder(data); }
                when 'orders/updated' { ShopifyService.processOrder(data); }
                when 'products/create' { ShopifyService.processProduct(data); }
                when 'products/update' { ShopifyService.processProduct(data); }
                when 'customers/create' { ShopifyService.processCustomer(data); }
                when 'customers/update' { ShopifyService.processCustomer(data); }
                when else { /* store unknown topic into a log object */ }
            }
        } catch(Exception e) {
            // create a webhook log record or send an alert
            System.debug('Processing error: ' + e.getMessage());
        }
    }
}