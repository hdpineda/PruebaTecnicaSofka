package com.sofka.questions;

import com.sofka.pages.ComprasPage;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;


public class validationQuestion implements Question<Boolean>{

    @Override
    public Boolean answeredBy(Actor actor) {
        return ComprasPage.CONFIRMATION_MESSAGE.resolveFor(actor).isVisible();
    }

    public static validationQuestion sonVisibles() {
        return new validationQuestion();
    }
    
    
}
