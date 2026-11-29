package ru.itmo.web;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import ru.itmo.web.config.AppConfig;

import ru.itmo.web.service.PointService;
import ru.itmo.web.service.ResultStore;

import java.util.Arrays;

public class Lesson1Main {

    public static void main(String[] args) {
        try (AnnotationConfigApplicationContext appContext = new AnnotationConfigApplicationContext(AppConfig.class)) {
            PointService service = appContext.getBean(PointService.class);
            System.out.println("context ready");
            double[][] testCases = new double[][] {
                {0.2, 0.5, 2},
                {1, 0, 2},
                {1, 1, 2},
                {-1, 1, 2},
                {-1, -1, 2},
                {-2, -2, 2},
                {1.5, -1, 2},
                {2, -2, 2}
            };
            for (double[] test: testCases) {
                System.out.println(service.check(test[0], test[1], test[2]));
            }
            ResultStore resultStore = appContext.getBean(ResultStore.class);
            ResultStore resultStore1 = appContext.getBean(ResultStore.class);
            System.out.println(resultStore1 == resultStore);
            System.out.println(resultStore1.getAll().size());
            resultStore.clear();
            System.out.println(resultStore.getAll().size());
            System.out.println(resultStore1.getLastCleared());

            System.out.println(Arrays.toString(appContext.getBeanDefinitionNames()));
            System.out.println(appContext.getBeanDefinition("areaChecker"));
            System.out.println(appContext.getBean("areaChecker"));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}