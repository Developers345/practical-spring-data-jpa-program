package com.datajpa.test;

import com.datajpa.config.RootConfig;
import com.datajpa.entities.Bike;
import com.datajpa.services.ManagedBikeService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.List;

public class DataJpaTest {

    public static void main(String[] args) {

        ApplicationContext context = new AnnotationConfigApplicationContext(RootConfig.class);
        ManagedBikeService managedBikeService = context.getBean("managedBikeService", ManagedBikeService.class);
       List<Bike> bikes =  managedBikeService.getBikes();
       bikes.forEach(System.out::println);
    }
}
