package co.istad.sopheak.springbootfeatureite.CreateBean;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;

@RestController
public class AnnotationBeanContoller {

    private final ArrayList<AnnotationBeans> annotationBeansList;

    public AnnotationBeanContoller(ArrayList<AnnotationBeans> annotationBeansList) {
        this.annotationBeansList = annotationBeansList;
    }

    @GetMapping("/api/caffe")
    public ArrayList<AnnotationBeans> beans() {
        return annotationBeansList;
    }

}
