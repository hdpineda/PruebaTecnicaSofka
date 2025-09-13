package com.sofka.pages;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class ComprasPage {
    // URL de la página de login
    public static final Target USERNAME = Target.the("campo de usuario")
        .located(By.id("user-name"));
    public static final Target PASSWORD = Target.the("campo de contraseña")
        .located(By.id("password"));
    public static final Target LOGIN_BUTTON = Target.the("botón de login")
        .located(By.id("login-button"));

    // Elementos para seleccionar productos
    public static final Target PRODUCT_1 = Target.the("primer producto")
        .located(By.id("add-to-cart-sauce-labs-backpack"));
    public static final Target PRODUCT_2 = Target.the("segundo producto")
        .located(By.id("add-to-cart-sauce-labs-bike-light"));

    // Elementos del carrito de compras
    public static final Target CART_ICON = Target.the("ícono del carrito")
        .located(By.id("shopping_cart_container"));
    public static final Target CHECKOUT_BUTTON = Target.the("botón de checkout")
        .located(By.id("checkout"));

    // Elementos del formulario de compra
    public static final Target FIRST_NAME = Target.the("campo de nombre")
        .located(By.id("first-name"));
    public static final Target LAST_NAME = Target.the("campo de apellido")
        .located(By.id("last-name"));
    public static final Target POSTAL_CODE = Target.the("campo de código postal")
        .located(By.id("postal-code"));
    public static final Target CONTINUE_BUTTON = Target.the("botón de continuar")
        .located(By.id("continue"));
    public static final Target FINISH_BUTTON = Target.the("botón de finalizar")
        .located(By.id("finish"));

    // Elemento del mensaje de confirmación
    public static final Target CONFIRMATION_MESSAGE = Target.the("mensaje de confirmación")
        .located(By.className("complete-header"));
    
}
