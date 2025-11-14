package com.guilhermebuenoreis.first_steps_in_spring.ioc_di;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/component")
public class MyControllerComponent {


    //bean = component gerenciado pelo ioc
    @Autowired
    MyComponent myComponent; 


    @GetMapping("/")
    public String callingComponent() {
        var result = myComponent.callMyComponent();

        return result;
    }
}
