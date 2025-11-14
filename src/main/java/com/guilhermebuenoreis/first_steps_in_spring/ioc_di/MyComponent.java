package com.guilhermebuenoreis.first_steps_in_spring.ioc_di;

import org.springframework.stereotype.Service;

@Service
public class MyComponent {
    public String callMyComponent() {
        return "Chamando meu componente";
    }
}
