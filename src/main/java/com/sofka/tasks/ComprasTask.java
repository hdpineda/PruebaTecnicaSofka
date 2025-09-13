package com.sofka.tasks;

import com.sofka.pages.ComprasPage;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

public class ComprasTask {
    public static Performable withCredentials(String user, String pass) {
        return Task.where("{0} inicia sesión",
            Enter.theValue(user).into(ComprasPage.USERNAME),
            Enter.theValue(pass).into(ComprasPage.PASSWORD),
            Click.on(ComprasPage.LOGIN_BUTTON)
        );
        
    }

    public static Performable select2Products() {
        return Task.where("{0} selecciona dos productos",
            Click.on(ComprasPage.PRODUCT_1),
            Click.on(ComprasPage.PRODUCT_2),
            Click.on(ComprasPage.CART_ICON),
            Click.on(ComprasPage.CHECKOUT_BUTTON)
        );
        
    }

    public static Performable completForm(String firstName, String lastName, String postalCode) {
        return Task.where("{0} completa el formulario de compra",
            Enter.theValue(firstName).into(ComprasPage.FIRST_NAME),
            Enter.theValue(lastName).into(ComprasPage.LAST_NAME),
            Enter.theValue(postalCode).into(ComprasPage.POSTAL_CODE),
            Click.on(ComprasPage.CONTINUE_BUTTON),
            Click.on(ComprasPage.FINISH_BUTTON)
        );
        
    }   

    
}
