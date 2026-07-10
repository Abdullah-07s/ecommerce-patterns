package com.example.ecommerce.controller;

import com.example.ecommerce.patterns.structural.adapter.*;
import com.example.ecommerce.patterns.structural.bridge.*;
import com.example.ecommerce.patterns.structural.composite.*;
import com.example.ecommerce.patterns.structural.decorator.*;
import com.example.ecommerce.patterns.structural.facade.CheckoutFacade;
import com.example.ecommerce.patterns.structural.flyweight.CategoryIconFactory;
import com.example.ecommerce.patterns.structural.proxy.ProductLookup;
import com.example.ecommerce.patterns.structural.adapter.LegacyPaymentAdapter;
import com.example.ecommerce.patterns.structural.adapter.LegacyPaymentGateway;
import com.example.ecommerce.patterns.structural.adapter.ModernPaymentGateway;
import com.example.ecommerce.patterns.structural.bridge.EmailSender;
import com.example.ecommerce.patterns.structural.bridge.OrderNotification;
import com.example.ecommerce.patterns.structural.bridge.PromoNotification;
import com.example.ecommerce.patterns.structural.bridge.SmsSender;
import com.example.ecommerce.patterns.structural.composite.ProductBundle;
import com.example.ecommerce.patterns.structural.composite.SingleProduct;
import com.example.ecommerce.patterns.structural.decorator.BasicOrder;
import com.example.ecommerce.patterns.structural.decorator.ExpressShippingDecorator;
import com.example.ecommerce.patterns.structural.decorator.GiftWrapDecorator;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/structural")
public class StructuralController {

    private final CheckoutFacade checkoutFacade;
    private final CategoryIconFactory categoryIconFactory;
    private final ProductLookup productLookup; //Spring injects the Proxy here (marked @Primary)

    //All three are Spring beans, injected automatically via constructor.
    public StructuralController(CheckoutFacade checkoutFacade, CategoryIconFactory categoryIconFactory, ProductLookup productLookup) {
        this.checkoutFacade = checkoutFacade;
        this.categoryIconFactory = categoryIconFactory;
        this.productLookup = productLookup;
    }

    //We construct the legacy object ourselves and wrap it in the adapter — from here on, we only interact with it via ModernPaymentGateway.
    @GetMapping("/adapter")
    public String adapterDemo() {
        ModernPaymentGateway gateway = new LegacyPaymentAdapter(new LegacyPaymentGateway());
        return gateway.pay(150.0);
    }

    @GetMapping("/bridge")
    public String bridgeDemo() {
        Notification orderEmail = new OrderNotification(new EmailSender());
        Notification promoSms = new PromoNotification(new SmsSender());
        orderEmail.notifyUser("Your package has shipped!");
        promoSms.notifyUser("50% off this weekend!");
        return "Sent order notification via Email AND promo notification via SMS (check console)";
    }

    @GetMapping("/composite")
    public String compositeDemo() {
        ProductBundle giftSet = new ProductBundle("Gift Set");
        giftSet.addItem(new SingleProduct("Mug", 10));
        giftSet.addItem(new SingleProduct("Book", 20));

        ProductBundle megaBundle = new ProductBundle("Mega Bundle");
        megaBundle.addItem(giftSet); //bundle nested inside another bundle
        megaBundle.addItem(new SingleProduct("Laptop", 1000));

        return megaBundle.getDescription() + " => Total: $" + megaBundle.getPrice();
    }

    @GetMapping("/decorator")
    public String decoratorDemo() {
        Order order = new ExpressShippingDecorator(new GiftWrapDecorator(new BasicOrder(50)));
        return order.getDescription() + " => $" + order.getCost();
    }

    @GetMapping("/facade")
    public String facadeDemo(@RequestParam String product, @RequestParam double amount) {
        // ONE call — the facade handles inventory + payment + shipping internally.
        return checkoutFacade.checkout(product, amount);
    }

    @GetMapping("/flyweight")
    public String flyweightDemo() {
        var icon1 = categoryIconFactory.getIcon("Electronics"); // creates new
        var icon2 = categoryIconFactory.getIcon("Electronics"); // reuses cached
        //"==" checks OBJECT IDENTITY (same instance in memory), not just equal contents — proving Flyweight is truly reusing one object.
        boolean sameInstance = (icon1 == icon2);
        return "Same cached instance? " + sameInstance + " | Path: " + icon1.getIconPath();
    }

    @GetMapping("/proxy")
    public String proxyDemo(@RequestParam Long id) {
        //First call = DB hit (and gets cached).
        //Call this endpoint TWICE with the same id to see the second
        //call print "[CACHE HIT]" in your console instead of "[DB HIT]".
        return productLookup.findProductById(id);
    }
}