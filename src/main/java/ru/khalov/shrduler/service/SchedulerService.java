package ru.khalov.shrduler.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.concurrent.ThreadLocalRandom;

@Slf4j
@Service
public class SchedulerService {

    private Double amount = 10.0;

    public Double getAmount(){
        return amount;
    }

    // после фиксированной задержки
    // начало нового задания не начнётся пока не пройдёт 2 секунды после завершения прошлого задания
//    @Scheduled(fixedDelay = 2000)
//    public void computePrice() throws InterruptedException {
//        log.info("begin : {}", String.valueOf(LocalDateTime.now()));
//        Thread.sleep(2000);
//        log.info("end : {}", String.valueOf(LocalDateTime.now()));
//    }


    //Асинхронный, так что в кфг надо добавить @EnableAsync
    //Указываем интервал для выполнения задач фиксированный интервал времени (каждые 3 секунда метод будет работать)
    //Надо использовать когда методы не зависят друг от друга
    //При запуске седующего метода не учитывается состояние этого метода
//    @Scheduled(fixedRate = 3000)
//    @Async  //// выполнение метода в отдельном потоке
//    public void someMethod() throws InterruptedException{
//        log();
//        return;
//    }
//
//    // initialDelay показывает сколько милисекунд надо подождать прежде чем запускать метод
//    @Scheduled(fixedDelay = 5000, initialDelay = 2000)
//    public void deferred() throws InterruptedException {
//        log.info("begin deferred : {}", String.valueOf(LocalDateTime.now()));
//        Thread.sleep(4000);
//        log.info("end deferred: {}", String.valueOf(LocalDateTime.now()));
//    }


    //Указываем в параметре формат длительности ISO (в примере 2 секунды)
    // Точно также можно для fixedRateString
//    @Scheduled(fixedDelayString = "PT02S")
//    public void editPrice() throws InterruptedException{
//        log.info("Start edit price method: {}", LocalDateTime.now());
//
//        amount *= ThreadLocalRandom.current().nextDouble(1, 10);
//        log.info("amount = {}", amount);
//        Thread.sleep(1000);
//
//        log.info("End edit price method: {}", LocalDateTime.now());
//    }


    //// interval находится в application.properties, но лучше добавить в .env
//    @Scheduled(fixedDelayString = "${interval}")
//    public void someMethod() throws InterruptedException{
//        log.info("begin : {}", String.valueOf(LocalDateTime.now()));
//        Thread.sleep(2000);
//        log.info("end : {}", String.valueOf(LocalDateTime.now()));
//    }


    //// @hourly (каждый час в 00 минут), @yearly (Первый день января в 00:00),
    ///  @monthly (каждый первый день месяца в 00:00),
    /// @weekly (воскресенье в 00:00), @daily(каждый день в 00:00)
    @Scheduled(cron = "@monthly")
    public void test() throws InterruptedException{
        log.info("Start test: {}", LocalDateTime.now().getSecond());
        Thread.sleep(1000);
        log.info("end test: {}", LocalDateTime.now().getSecond());
    }


}