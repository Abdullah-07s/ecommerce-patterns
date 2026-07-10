package com.example.ecommerce.controller;

import com.example.ecommerce.solid.srp.*;
import com.example.ecommerce.solid.ocp.*;
import com.example.ecommerce.solid.lsp.*;
import com.example.ecommerce.solid.isp.*;
import com.example.ecommerce.solid.dip.OrderNotifier;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/solid")
public class SolidController {

    //OrderNotifier is a Spring bean (@Service), and it in turn has NotificationSender injected inside IT — Spring wires the whole chain automatically via constructor injection.
    private final OrderNotifier orderNotifier;

    public SolidController(OrderNotifier orderNotifier) { this.orderNotifier = orderNotifier; }

    @GetMapping("/srp")
    public String srpDemo(@RequestParam double subtotal) {
        OrderTotalCalculator calculator = new OrderTotalCalculator();
        double total = calculator.calculateTotal(subtotal);

        OrderReceiptPrinter printer = new OrderReceiptPrinter();
        String receipt = printer.printReceipt(total);

        OrderRepositorySaver saver = new OrderRepositorySaver();
        String saveResult = saver.save(total);

        return receipt + " | " + saveResult;
    }

    @GetMapping("/ocp")
    public String ocpDemo(@RequestParam double total, @RequestParam String type) {
        DiscountRule rule = switch (type.toUpperCase()) {
            case "SEASONAL" -> new SeasonalDiscount();
            case "LOYALTY" -> new LoyaltyDiscount();
            default -> new NoDiscount();
        };
        DiscountCalculator calculator = new DiscountCalculator();
        return "Final price: $" + calculator.calculateFinalPrice(total, rule);
    }

    @GetMapping("/lsp")
    public String lspDemo() {
        PhysicalProduct shirt = new PhysicalProduct(50);
        double refundAmount = shirt.refund(); //safe — genuinely supports refund

        DigitalProduct ebook = new DigitalProduct(15);
        String policy = ebook.getNoRefundPolicy(); //different, honest behavior — no fake refund() call

        return "Physical refund: $" + refundAmount + " | Digital policy: " + policy;
    }

    @GetMapping("/isp")
    public String ispDemo() {
        DigitalItem ebook = new DigitalItem(15);
        PhysicalItem laptop = new PhysicalItem(1000, "TRACK123");

        return "Ebook price: $" + ebook.getPrice()
                + " | Laptop price: $" + laptop.getPrice()
                + ", tracking: " + laptop.getTrackingNumber();
    }

    @GetMapping("/dip")
    public String dipDemo(@RequestParam String orderId) {
        return orderNotifier.notifyOrderPlaced(orderId);
    }
}