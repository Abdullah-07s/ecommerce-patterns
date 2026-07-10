package com.example.ecommerce.patterns.behavioral.visitor;

//============================================================
//VISITOR PATTERN — the visitor contract
//============================================================
//Any NEW operation we want to perform on products (tax calculation,discount rules, reporting, etc.) implements this interface. This
//lets us ADD new operations later without ever touching VisitableProduct's code.
public interface ProductVisitor { double visit(VisitableProduct product); }