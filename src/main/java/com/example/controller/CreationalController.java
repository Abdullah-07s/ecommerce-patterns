package com.example.ecommerce.controller;

import com.example.ecommerce.patterns.creational.factorymethod.PaymentFactory;
import com.example.ecommerce.patterns.creational.singleton.InventoryCounter;
import com.example.ecommerce.patterns.creational.abstractfactory.*;
import com.example.ecommerce.patterns.creational.builder.*;
import com.example.ecommerce.patterns.creational.prototype.ProductPrototype;
import com.example.ecommerce.model.Product;
import org.springframework.web.bind.annotation.*;

// @RestController tells Spring: every method's return value should be
// written DIRECTLY into the HTTP response body (as plain text/JSON),
// rather than looked up as the name of an HTML view template.
@RestController
// @RequestMapping sets the common URL prefix for every method below —
// so "/singleton" here really means "/api/creational/singleton".
@RequestMapping("/api/creational")
public class CreationalController {

    // This is a Spring-managed bean (because PaymentFactory has @Component).
    // Spring automatically finds it and passes it in here — this is called
    // CONSTRUCTOR INJECTION, and it's the recommended way to wire
    // dependencies in modern Spring Boot (over @Autowired on fields).
    private final PaymentFactory paymentFactory;

    public CreationalController(PaymentFactory paymentFactory) {
        this.paymentFactory = paymentFactory;
    }

    // Maps HTTP GET requests at /api/creational/singleton to this method.
    @GetMapping("/singleton")
    public String singletonDemo() {
        InventoryCounter counter = InventoryCounter.getInstance();
        counter.recordSale(5);
        // Calling getInstance() AGAIN returns the EXACT SAME object as
        // above — that's the whole point of Singleton being proven here.
        InventoryCounter sameCounter = InventoryCounter.getInstance();
        sameCounter.recordSale(3);
        // Total will correctly be 8 (5+3), NOT 3, because both variables
        // refer to the same underlying instance.
        return "Total items sold (shared instance): " + sameCounter.getTotalItemsSold();
    }

    // @RequestParam pulls values straight from the URL's query string,
    // e.g. calling /factory-method?type=CRYPTO&amount=100 sets
    // type="CRYPTO" and amount=100.0 automatically.
    @GetMapping("/factory-method")
    public String factoryMethodDemo(@RequestParam String type, @RequestParam double amount) {
        return paymentFactory.create(type).process(amount);
    }

    @GetMapping("/abstract-factory")
    public String abstractFactoryDemo(@RequestParam String region) {
        // Based on the "region" param, we pick which CONCRETE factory
        // to use — but from here on, we only talk to it through the
        // ShippingProviderFactory INTERFACE, never the concrete classes.
        ShippingProviderFactory factory = region.equalsIgnoreCase("LOCAL")
                ? new LocalShippingFactory()
                : new InternationalShippingFactory();

        // Both of these calls automatically return objects from the
        // SAME matching family — guaranteed by which factory we picked above.
        String shipResult = factory.createShippingMethod().ship("ORD-123");
        String packResult = factory.createPackaging().packItem("ORD-123");
        return shipResult + " | " + packResult;
    }

    @GetMapping("/builder")
    public String builderDemo() {
        Product laptop = new Product("Laptop", 1000, "Electronics");
        
        BuiltOrder order = new OrderBuilder()
                .forCustomer("Abdullah")
                .addProduct(laptop)
                .withGiftWrap()
                .withCoupon("SAVE10")
                .build();
        return "Order for " + order.getCustomerName()
                + ", giftWrapped=" + order.isGiftWrapped()
                + ", coupon=" + order.getCouponCode();
    }

    @GetMapping("/prototype")
    public String prototypeDemo() {
        ProductPrototype original = new ProductPrototype("Laptop", 1000, "Electronics");
        ProductPrototype discounted = original.clone();
        discounted.setPrice(800);
        //Proves the clone is INDEPENDENT: original's price is untouched.
        return "Original: $" + original.getPrice() + " | Cloned & discounted: $" + discounted.getPrice();
    }
}