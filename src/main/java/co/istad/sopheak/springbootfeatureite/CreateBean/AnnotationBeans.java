package co.istad.sopheak.springbootfeatureite.CreateBean;

import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Component;

@Setter
@Getter
@Component
public class AnnotationBeans {
    private int pcode;
    private String name;
    private double price;
    private boolean isAvaliable;



}
