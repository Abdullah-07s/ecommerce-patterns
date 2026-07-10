package com.example.ecommerce.controller;

import com.example.ecommerce.patterns.behavioral.chainofresponsibility.*;
import com.example.ecommerce.patterns.behavioral.command.*;
import com.example.ecommerce.patterns.behavioral.interpreter.*;
import com.example.ecommerce.patterns.behavioral.iterator.OrderHistory;
import com.example.ecommerce.patterns.behavioral.mediator.*;
import com.example.ecommerce.patterns.behavioral.memento.*;
import com.example.ecommerce.patterns.behavioral.observer.*;
import com.example.ecommerce.patterns.behavioral.state.OrderStateContext;
import com.example.ecommerce.patterns.behavioral.strategy.*;
import com.example.ecommerce.patterns.behavioral.templatemethod.*;
import com.example.ecommerce.patterns.behavioral.visitor.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/behavioral")
public class BehavioralController {

    @GetMapping("/chain")
    public String chainDemo(@RequestParam double amount) {
        DiscountHandler manager = new ManagerApprovalHandler();
        DiscountHandler director = new DirectorApprovalHandler();
        DiscountHandler ceo = new CeoApprovalHandler();
        manager.setNextHandler(director);
        director.setNextHandler(ceo);
        return manager.approve(amount);
    }

    @GetMapping("/command")
    public String commandDemo() {
        OrderInvoker invoker = new OrderInvoker();
        String r1 = invoker.runCommand(new PlaceOrderCommand("ORD-1"));
        String r2 = invoker.runCommand(new CancelOrderCommand("ORD-2"));
        String undoResult = invoker.undoLastCommand(); // undoes CancelOrderCommand (most recent)
        return r1 + " | " + r2 + " | UNDO: " + undoResult;
    }

    @GetMapping("/interpreter")
    public String interpreterDemo(@RequestParam double total, @RequestParam double percentOff) {
        CouponExpression expression = new PercentageOffExpression(percentOff);
        double finalPrice = expression.interpret(total);
        return "Original: $" + total + " -> After coupon: $" + finalPrice;
    }

    @GetMapping("/iterator")
    public String iteratorDemo() {
        OrderHistory history = new OrderHistory();
        history.addOrder("ORD-1");
        history.addOrder("ORD-2");
        history.addOrder("ORD-3");

        StringBuilder result = new StringBuilder();
        for (String orderId : history) { //uses our custom Iterable implementation
            result.append(orderId).append(" ");
        }
        return "Order history: " + result.toString().trim();
    }

    @GetMapping("/mediator")
    public String mediatorDemo() {
        CheckoutMediatorImpl mediator = new CheckoutMediatorImpl();
        CartComponent cart = new CartComponent(mediator);
        PaymentComponent payment = new PaymentComponent(mediator);
        ShippingComponent shipping = new ShippingComponent();

        //Wire the mediator up AFTER all components exist
        mediator.setPayment(payment);
        mediator.setShipping(shipping);

        cart.checkoutPressed(); //kicks off the whole chain of events via the mediator
        return mediator.getLog();
    }

    @GetMapping("/memento")
    public String mementoDemo() {
        OrderOriginator order = new OrderOriginator();
        OrderHistoryCaretaker caretaker = new OrderHistoryCaretaker();

        order.setStatus("CREATED");
        order.setTotal(100);
        caretaker.backup(order.save()); //snapshot #1

        order.setStatus("PAID");
        caretaker.backup(order.save()); //snapshot #2

        order.setStatus("SHIPPED"); //mistake!
        String beforeUndo = order.getStatus();

        order.restore(caretaker.undo()); //rolls back to snapshot #2
        String afterUndo = order.getStatus();

        return "Before undo: " + beforeUndo + " | After undo: " + afterUndo;
    }

    @GetMapping("/observer")
    public String observerDemo() {
        OrderSubject subject = new OrderSubject();
        subject.subscribe(new EmailObserver());
        subject.subscribe(new SmsObserver());
        subject.changeStatus("ORD-1", "SHIPPED");
        return "Notified all observers for ORD-1 (check console for Email + SMS logs)";
    }

    @GetMapping("/state")
    public String stateDemo() {
        OrderStateContext context = new OrderStateContext();
        StringBuilder result = new StringBuilder(context.getCurrentStatus());
        result.append(" -> ").append(context.advance());
        result.append(" -> ").append(context.advance());
        return result.toString();
    }

    @GetMapping("/strategy")
    public String strategyDemo(@RequestParam double basePrice, @RequestParam int quantity) {
        PricingContext context = new PricingContext(new RegularPricing());
        double regular = context.calculate(basePrice, quantity);

        context.setStrategy(new BulkDiscountPricing());
        double bulk = context.calculate(basePrice, quantity);

        return "Regular: $" + regular + " | Bulk discount: $" + bulk;
    }

    @GetMapping("/template")
    public String templateDemo(@RequestParam String type) {
        OrderProcessingTemplate processor = type.equalsIgnoreCase("EXPRESS")
                ? new ExpressOrderProcessing()
                : new StandardOrderProcessing();
        return processor.processOrder();
    }

    @GetMapping("/visitor")
    public String visitorDemo() {
        VisitableProduct laptop = new VisitableProduct("Laptop", 1000, "Electronics");
        VisitableProduct apple = new VisitableProduct("Apple", 2, "Food");
        TaxVisitor taxVisitor = new TaxVisitor();

        double laptopTax = laptop.accept(taxVisitor);
        double appleTax = apple.accept(taxVisitor);

        return "Laptop tax: $" + laptopTax + " | Apple tax: $" + appleTax;
    }
}