package co.istad.sopheak.springbootfeatureite.CreateBean;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.List;

@Configuration
public class ClassBeanConfig {

    @Bean
    public ArrayList<AnnotationBeans> annotationBeansList() {
        AnnotationBeans bean1 = new AnnotationBeans();
        bean1.setPcode(1);
        bean1.setName("Ice Latte");
        bean1.setPrice(10000.00);
        bean1.setAvaliable(true);

        AnnotationBeans bean2 = new AnnotationBeans();
        bean2.setPcode(2);
        bean2.setName("Ice America");
        bean2.setPrice(8000.00);
        bean2.setAvaliable(true);

        AnnotationBeans bean3 = new AnnotationBeans();
        bean3.setPcode(3);
        bean3.setName("Macha Latte");
        bean3.setPrice(11500.00);
        bean3.setAvaliable(true);

        return new ArrayList<>(List.of(bean1, bean2, bean3));
    }

    @Bean(name = "Cambodia")
    public MyBean myBean1() {
        MyBean myBean = new MyBean();
        myBean.setName("Cambodia");
        return myBean;
    }
    @Bean(name = "London")
    public MyBean myBean2() {
        MyBean myBean = new MyBean();
        myBean.setName("London");
        return myBean;
    }

}
