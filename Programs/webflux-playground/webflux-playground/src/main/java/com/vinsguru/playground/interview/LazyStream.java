package com.vinsguru.playground.interview;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.io.IOException;
import java.util.List;
import java.util.stream.Stream;

public class LazyStream {
public static Logger logger = LoggerFactory.getLogger(LazyStream.class.getName());
    public static void main(String[] args) {
        Stream.of(1)
                .peek(i-> logger.info("peek: {}", i))
                .toList();

        Mono<String> mono =
                Mono.fromCallable(() -> {
                    throw new IOException("Error");
                });
        mono.subscribe(
                System.out::println,
                System.out::println
        );


        Flux.error(new RuntimeException("Error"))
                .subscribe(
                        System.out::println,
                        System.out::println
                );


        Flux<Integer> flux = Flux.range(1, 10);
        Mono.from(flux)
                .subscribe(
                        System.out::println,
                        System.out::println
                );
        //
        Mono<List<Integer>> mono1 = Flux.range(1, 10) .collectList();
        mono1.subscribe(System.out::println);

        mono1.subscribe(list -> {
            list.forEach(System.out::println);
        });

        //
        Mono<List<Integer>> mono2 = Flux.range(1, 10)
                .collectList();

        mono2.flatMapMany(Flux::fromIterable)
                .subscribe(System.out::println);


        Stream<Integer> stream = List.of(1, 2, 3, 4, 5).stream();
        Flux<Integer> sub1 = Flux.fromStream(stream);
        sub1.subscribe(System.out::println);
        sub1.subscribe(System.out::println);

        // solution is provide supplier
        // multiple subscribers can subscribe to the same stream
        //Stream<Integer> stream1 = List.of(1, 2, 3, 4, 5).stream();
        //Flux<Integer> sub2 = Flux.fromStream(stream1);
        Flux<Integer> sub2 = Flux.fromStream(()->List.of(1, 2, 3, 4, 5).stream());
        sub2.subscribe(System.out::println);
        sub2.subscribe(System.out::println);

        



    }
}
