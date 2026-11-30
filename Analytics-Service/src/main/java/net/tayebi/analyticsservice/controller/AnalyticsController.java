package net.tayebi.analyticsservice.web;

import org.apache.kafka.streams.KeyValue;
import org.apache.kafka.streams.kstream.Windowed;
import org.apache.kafka.streams.state.KeyValueIterator;
import org.apache.kafka.streams.state.QueryableStoreTypes;
import org.apache.kafka.streams.state.ReadOnlyWindowStore;
import org.springframework.cloud.stream.binder.kafka.streams.InteractiveQueryService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.time.Duration;
import java.time.Instant;
import java.util.Map;

@RestController
public class AnalyticsController {

    private final InteractiveQueryService queryService;

    public AnalyticsController(InteractiveQueryService queryService) {
        this.queryService = queryService;
    }

    @GetMapping(value = "/analytics", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<Map<String, Object>> analytics() {
        return Flux.interval(Duration.ofSeconds(1))
                .map(tick -> {
                    Instant now = Instant.now();
                    Instant from = now.minusSeconds(5);

                    long count = 0;
                    double total = 0;
                    try {
                        ReadOnlyWindowStore<String, Long> countStore = queryService
                                .getQueryableStore("orders-count-store",
                                        QueryableStoreTypes.windowStore());
                        ReadOnlyWindowStore<String, Double> totalStore = queryService
                                .getQueryableStore("orders-total-store",
                                        QueryableStoreTypes.windowStore());

                        count = sumLong(countStore.fetchAll(from, now));
                        total = sumDouble(totalStore.fetchAll(from, now));
                    } catch (Exception e) {
                        // Le store n'est pas encore prêt : on renvoie 0 au lieu d'une erreur 500
                    }

                    return Map.<String, Object>of(
                            "count", count,
                            "total", total,
                            "timestamp", now.toString());
                });
    }

    private long sumLong(KeyValueIterator<Windowed<String>, Long> it) {
        long s = 0;
        try (it) {
            while (it.hasNext()) s += it.next().value;
        }
        return s;
    }

    private double sumDouble(KeyValueIterator<Windowed<String>, Double> it) {
        double s = 0;
        try (it) {
            while (it.hasNext()) s += it.next().value;
        }
        return s;
    }
}