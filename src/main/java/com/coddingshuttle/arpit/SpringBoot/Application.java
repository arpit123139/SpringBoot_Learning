package com.coddingshuttle.arpit.SpringBoot;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

import java.time.LocalDateTime;
import java.util.concurrent.*;

@SpringBootApplication
@Slf4j
@EnableScheduling
@EnableAsync
public class Application  {

	public static void main(String[] args) throws InterruptedException {
        SpringApplication.run(Application.class,args);
//		learCompletableFuture();
//		log.info("Inside Main Thread {}",Thread.currentThread().getName());
	}

	static void learCompletableFuture(){

		CompletableFuture<String> myNameCF = CompletableFuture.supplyAsync(()->getName(),new ThreadPoolExecutor(4,10,
						0,TimeUnit.SECONDS,new ArrayBlockingQueue<>(10)))
				.thenApply(name -> name.toUpperCase())
						.thenApply(name -> {
							name.toLowerCase();
							if(true) throw new RuntimeException("ddd");
							return "ss";
						})
								.exceptionally(err->{
									log.info(err.getMessage());
									return "Error";
								});

		myNameCF.thenAccept(name->{
			log.info("Got the name {}",name);
		});




	}

	static String getName(){
        try {
			log.info("Inside name future , {}",Thread.currentThread().getState());
            Thread.sleep(5000);
        } catch (InterruptedException e) {

        }

        return "Arpit";
	}

	static void learThread(){
		ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(4, 6, 2, TimeUnit.SECONDS
				, new ArrayBlockingQueue<>(10), new ThreadFactory() {
			@Override
			public Thread newThread(Runnable r) {
				return new Thread(r,"my-thread"+ LocalDateTime.now().toString());
			}
		}, new RejectedExecutionHandler() {
			@Override
			public void rejectedExecution(Runnable r, ThreadPoolExecutor executor) {

			}
		});

		log.info("Starting main Thread {}",Thread.currentThread().getName());
		for(int i=0;i<100;i++)
		{
			threadPoolExecutor.submit(new LongRunningTask(i+""));

		}

		log.info("Ending MainThread {}",Thread.currentThread().getName());

		ScheduledThreadPoolExecutor scheduledThreadPoolExecutor=new ScheduledThreadPoolExecutor(6, new ThreadFactory() {
			@Override
			public Thread newThread(Runnable r) {
				return new Thread(r,"my-thread"+ LocalDateTime.now().toString());
			}
		});


		scheduledThreadPoolExecutor.schedule(new LongRunningTask("schedule task"),4,TimeUnit.SECONDS);
	}



}
