package com.coddingshuttle.arpit.SpringBoot;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;

@Slf4j
@Component
@RestController
@RequiredArgsConstructor
public class Controller {

    private final ThreadPoolExecutor threadPoolExecutor;
    @GetMapping("/hello")
    public ResponseEntity<Student> help() throws ExecutionException, InterruptedException {
        log.info("Started Main server ,{}",Thread.currentThread().getName());
         long start =System.currentTimeMillis();
        CompletableFuture<String> name = getName();
        CompletableFuture<String> college = getCollege();
        CompletableFuture<String> id = getID();

        CompletableFuture.allOf(name,college,id).join();

        log.info("Ending Main server ,{}",Thread.currentThread().getName());

        long end=System.currentTimeMillis();
        log.info("Time Taken {}",end-start);
        return ResponseEntity.ok().body(new Student(name.get(),college.get(),id.get()));


    }



    public CompletableFuture<String> getName(){
        log.info("Inside Get name {}",Thread.currentThread().getName());


        CompletableFuture<String> x= CompletableFuture.supplyAsync(()->{
            log.info("Inside Get name {}",Thread.currentThread().getName());
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            return "Arpit";
        },threadPoolExecutor);
        return x;
    }
    public CompletableFuture<String> getCollege(){



        CompletableFuture<String> x= CompletableFuture.supplyAsync(()->{
            log.info("Inside Get college {}",Thread.currentThread().getName());
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            return "Ramaiah";
        },threadPoolExecutor);
        return x;
    }

    public CompletableFuture<String> getID(){


        CompletableFuture<String> x= CompletableFuture.supplyAsync(()->{
            log.info("Inside Get ID {}",Thread.currentThread().getName());
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            return "1ms20cs149";
        },threadPoolExecutor);
        return x;
    }




}

