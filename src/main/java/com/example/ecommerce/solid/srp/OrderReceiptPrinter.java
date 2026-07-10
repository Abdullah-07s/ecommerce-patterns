package com.example.ecommerce.solid.srp;

//A SEPARATE class responsible ONLY for formatting/printing a receipt. If we change the receipt FORMAT (e.g. add a company logo line),
//we only ever touch THIS file — OrderTotalCalculator is untouched.
public class OrderReceiptPrinter {
    public String printReceipt(double total) {
        return "===== RECEIPT =====\nTotal: $" + total + "\n====================";
    }
}