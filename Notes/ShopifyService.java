public with sharing class ShopifyService {
    // Example: map order (you must adapt field names)
    public static void processOrder(String topic, Map<String,Object> order) {
        System.debug('Order: ' + order);
        if(order == null) return;
        try{
            Shopify_Staging_Object__c staging = new Shopify_Staging_Object__c();
            staging.Shopify_Topic__c = topic;

            String extId = String.valueOf(order.get('id'));
            staging.Shopify_Order_External_Id__c = extId;
            
            Map<String,Object> customer = (Map<String,Object>) order.get('customer');
            staging.Order_Account_Name__c = String.valueOf(customer.get('id'));
            staging.Email__c = String.valueOf(customer.get('email'));

            
            String createdAt = String.valueOf(order.get('created_at'));
            String cleaned = createdAt.substring(0, 19);
            cleaned = cleaned.replace('T', ' ');
            Datetime parsed = DateTime.valueOf(cleaned);
            staging.Order_Start_Date__c = parsed.date();
            staging.Order_Total__c = Decimal.valueOf(String.valueOf(order.get('total_price')));
            staging.Order_Status__c = String.valueOf(order.get('financial_status'));
            staging.Order_Tags__c = String.valueOf(order.get('tags'));
            staging.Order_Fulfillment_Status__c = String.valueOf(order.get('fulfillment_status'));


            Map<String,Object> billingAddress = (Map<String,Object>)order.get('billing_address');
            staging.Billing_Street__c = (String)(billingAddress.get('address1')) + ' '+(String)(billingAddress.get('address2'));
            staging.Billing_City__c = (String)billingAddress.get('city');
            staging.Billing_State_Province__c = (String)billingAddress.get('province');
            staging.Billing_Country__c = (String)billingAddress.get('country');
            staging.Billing_Zip_Postal_Code__c = (String) billingAddress.get('zip');
            staging.Order_Billing_Phone__c =  String.valueOf(billingAddress.get('phone'));

            
            Map<String,Object> shippingAddress = (Map<String,Object>)order.get('shipping_address');
            staging.Shipping_Street__c = (String)(shippingAddress.get('address1')) + ' '+(String)(shippingAddress.get('address2'));
            staging.Shipping_City__c = (String)shippingAddress.get('city');
            staging.Shipping_State_Province__c	 = (String)shippingAddress.get('province');
            staging.Shipping_Country__c = (String)shippingAddress.get('country');
            staging.Shipping_Zip_Postal_Code__c = (String) shippingAddress.get('zip');
            staging.Order_Shipping_Phone__c = String.valueOf(shippingAddress.get('phone'));

            List<Object> discountCodes = (List<Object>)order.get('discount_codes');
            if(discountCodes.size() > 0){
                Map<String,Object> discountCode = (Map<String,Object>)discountCodes[0];
                staging.Order_Discount_Code__c = String.valueOf(discountCode.get('code'));
                staging.Order_Discount_Amount__c = Decimal.valueOf(String.valueOf(discountCode.get('amount')));
            }
            
            staging.Order_Outstanding_Balance__c = Decimal.valueOf(String.valueOf(order.get('total_outstanding')));
            staging.Order_Payment_ID__c = String.valueOf(order.get('name'));
            // staging.Order_Refunded_Amount__c = String.valueOf(order.get('refunded_total'));

            Map<String,Object> shippingPriceSet = (Map<String,Object>)order.get('total_shipping_price_set');
            Map<String,Object> presentmentMoney = (Map<String,Object>)shippingPriceSet.get('presentment_money');
            
            staging.Order_Shipping_Charge__c = Decimal.valueOf(String.valueOf(presentmentMoney.get('amount')));


            List<Object> shippingLines = (List<Object>)order.get('shipping_lines');
            Map<String,Object> shippingLinesMap = (Map<String,Object>)shippingLines[0];

            staging.Order_Shipping_Method__c = String.valueOf(shippingLinesMap.get('title'));

            staging.Order_Subtotal__c = Decimal.valueOf(String.valueOf(order.get('subtotal_price')));        

            List<Object> taxLinesList = (List<Object>)order.get('tax_lines');

            if(taxLinesList.size()>0){
                Map<String,Object> taxLine = (Map<String,Object>)taxLinesList[0];
                staging.Order_Tax_1_Name__c = ''+String.valueOf(taxLine.get('title'))+ ' '+String.valueOf(Decimal.valueOf(String.valueOf(taxLine.get('rate'))) * 100);            
                staging.Order_Tax_1_Value__c = Decimal.valueOf(String.valueOf(taxLine.get('price')));
            }


            if(taxLinesList.size() > 1){
                Map<String,Object> taxLine = (Map<String,Object>)taxLinesList[1];
                staging.Order_Tax_2_Name__c = ''+String.valueOf(taxLine.get('title'))+ ' '+ String.valueOf(Decimal.valueOf(String.valueOf(taxLine.get('rate'))) * 100);
                staging.Order_Tax_2_Value__c = Decimal.valueOf(String.valueOf(taxLine.get('price')));
            }

            staging.Order_Taxes__c = Decimal.valueOf(String.valueOf(order.get('total_tax')));

            List<Object> paymentGateway = (List<Object>)order.get('payment_gateway_names');
            staging.Payment_Method__c = String.valueOf(paymentGateway[0]);   

            List<Object> fulfillments = (List<Object>)order.get('fulfillments');
            if(fulfillments.size() > 0){
                Map<String,Object> fulfillment = (Map<String,Object>)fulfillments[0];
                staging.Order_Shiprocket_URL__c = String.valueOf(fulfillment.get('tracking_url'));
            }

            staging.Payment_Method__c = String.valueOf(paymentGateway[0]);   


            List<Object> notesAttributes = (List<Object>)order.get('note_attributes');
            if(notesAttributes.size() > 0){
                for(Object noteAttributeObject : notesAttributes){
                    Map<String,Object> noteAttribute = (Map<String,Object>) noteAttributeObject;
                    if(String.valueOf(noteAttribute.get('name')).equalsIgnoreCase('Razorpay_txn_id')){
                        staging.Order_Razorpay_Transaction_Id__c = String.valueOf(noteAttribute.get('value'));
                    }
                }
            }

            List<Object> lineItems = (List<Object>) order.get('line_items');


            if(topic.equalsIgnoreCase('orders/create')){
                List<Shopify_Staging_Order_Line_Item__c> listStagingItems = new List<Shopify_Staging_Order_Line_Item__c>();
                for(Object lineItemObject : lineItems){
                    Map<String,Object> lineItem = (Map<String,Object>) lineItemObject;
                    Shopify_Staging_Order_Line_Item__c stagingItem = new Shopify_Staging_Order_Line_Item__c();

                    stagingItem.Variant_External_Id__c = String.valueOf(lineItem.get('id'));
                    stagingItem.Variant_SKU__c = String.valueOf(lineItem.get('sku'));
                    stagingItem.Variant_Name__c = String.valueOf(lineItem.get('name'));
                    stagingItem.Line_Item_Quantity__c = Decimal.valueOf(String.valueOf(lineItem.get('quantity')));
                    stagingItem.Global_Product_External_Id__c = String.valueOf(lineItem.get('product_id'));
                    stagingItem.Order_External_Id__c = extId;
                    stagingItem.Order_Topic__c = topic;

                    listStagingItems.add(stagingItem);

                }
                insert staging;
                insert listStagingItems;     
            }else{
                insert staging;
            }
        }catch(Exception e){
            System.debug('Error: ' + e.getMessage());
        }
    }

    public static void processProduct(String topic, Map<String,Object> product) {
        System.debug('Product: ' + product);
        if(product == null) return;
        try{
            List<Shopify_Staging_Object__c> listStaging = new List<Shopify_Staging_Object__c>();

            List<Object> variants = (List<Object>) product.get('variants');
            
            for(Object v : variants){
                Shopify_Staging_Object__c staging = new Shopify_Staging_Object__c();
                staging.Shopify_Topic__c = topic;
                Map<String,Object> variant = (Map<String,Object>) v;
                String extId = String.valueOf(product.get('id'));
                staging.Shopify_Product_External_Id__c = extId;
                staging.Product_Name__c = String.valueOf(product.get('title'));
                staging.Product_Type__c = String.valueOf(product.get('product_type'));
                staging.Product_Tags__c = String.valueOf(product.get('tags'));
                staging.Product_Listed_Price__c = Decimal.valueOf(String.valueOf(variant.get('price')));
                
                staging.Product_Code__c = String.valueOf(variant.get('id'));
                staging.Product_Active__c = String.valueOf(product.get('status'))=='active'; 
                staging.Product_MRP_Price__c = Decimal.valueOf(String.valueOf(variant.get('compare_at_price')));
                staging.Product_Variant_Code__c = String.valueOf(variant.get('sku'));
                staging.Product_Inventory_Quantity__c = Double.valueOf(variant.get('inventory_quantity'));
                staging.Variant_Value__c = String.valueOf(variant.get('title'));


                String variantName = '';
                List<Object> options = (List<Object>) product.get('options');
                for(Object o : options){
                    Map<String,Object> option = (Map<String,Object>) o;
                    variantName = option.get('name') +' ';
                }

                staging.Variant_Name__c = variantName;

                System.debug('Staging: ' + staging);

                listStaging.add(staging);
            }
            insert listStaging;
        }catch(Exception e){
            System.debug('Error: ' + e.getMessage());
        }
    }

    public static void processCustomer(String topic, Map<String,Object> customer) {
        System.debug('Customer: ' + customer);
        if(customer == null) return;
        try{
            Shopify_Staging_Object__c staging = new Shopify_Staging_Object__c();
            staging.Shopify_Topic__c = topic;
            String extId = String.valueOf(customer.get('id'));
            staging.Shopify_Account_External_Id__c = extId;
            staging.First_Name__c = (String)customer.get('first_name');
            staging.Last_Name__c = (String)customer.get('last_name');
            staging.Email__c = (String)customer.get('email');
            Map<String, Object> defaultAddress = (Map<String, Object>) customer.get('default_address');

            staging.Billing_Street__c = (String)(defaultAddress.get('address1')) + ' '+(String)(defaultAddress.get('address2'));
            staging.Billing_City__c = (String)defaultAddress.get('city');
            staging.Billing_State_Province__c = (String)defaultAddress.get('province');
            staging.Billing_Country__c = (String)defaultAddress.get('country');
            staging.Billing_Zip_Postal_Code__c = (String) defaultAddress.get('zip');
            
            staging.Phone__c = (String) customer.get('phone');
            staging.Life_Time_Spent__c = (Decimal)customer.get('total_spent');
            staging.Total_Orders__c = (Decimal)customer.get('orders_count');
            
            insert staging;

        }catch(Exception e){
            System.debug('Error: ' + e.getMessage());
        }
    }


    public static void processCheckout(String topic, Map<String,Object> checkout) {
        System.debug('Checkout: ' + checkout);
        if(checkout == null) return;
        try{
            Shopify_Staging_Object__c staging = new Shopify_Staging_Object__c();
            staging.Shopify_Topic__c = topic;
            String extId = String.valueOf(checkout.get('id'));
            staging.Shopify_Opportunity_Account_Ext_Id__c = extId;

            String createdAt = String.valueOf(checkout.get('created_at'));
            String cleaned = createdAt.substring(0, 19);
            cleaned = cleaned.replace('T', ' ');
            Datetime parsed = DateTime.valueOf(cleaned);
            staging.Opp_Closed_Date__c = parsed.date();
            
            Map<String,Object> customer = (Map<String,Object>)checkout.get('customer');
            staging.Shopify_Opportunity_Account_Ext_Id__c = String.valueOf(customer.get('id'));


            List<Object> lineItems = (List<Object>) checkout.get('line_items');
            List<Shopify_Staging_Order_Line_Item__c> listStagingItems = new List<Shopify_Staging_Order_Line_Item__c>();
            for(Object lineItemObject : lineItems){
                Map<String,Object> lineItem = (Map<String,Object>) lineItemObject;
                Shopify_Staging_Order_Line_Item__c stagingItem = new Shopify_Staging_Order_Line_Item__c();
                stagingItem.Opportunity_Line_Product_Id__c = String.valueOf(lineItem.get('product_id'));
                stagingItem.Opportunity_Line_Quantity__c = Decimal.valueOf(String.valueOf(lineItem.get('quantity')));
                stagingItem.Opportunity_Line_Variant_Id__c = String.valueOf(lineItem.get('variant_id'));
                stagingItem.Order_Topic__c = topic;
                stagingItem.Opportunity_External_Id__c = extId;
                listStagingItems.add(stagingItem);
            }

            insert listStagingItems;
            insert staging;
        }catch(Exception e){
            System.debug('Error: ' + e.getMessage());
        }
    }
}