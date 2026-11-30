package net.tayebi.analyticsservice.config;

import net.tayebi.analyticsservice.dto.OrderEventDTO;
import org.apache.kafka.common.serialization.Serdes;
import org.apache.kafka.common.utils.Bytes;
import org.apache.kafka.streams.KeyValue;
import org.apache.kafka.streams.kstream.*;
import org.apache.kafka.streams.state.WindowStore;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.support.serializer.JacksonJsonSerde;

import java.time.Duration;
import java.util.function.Function;

@Configuration
public class OrderAnalyticsTopology {

    @Bean
    public Function<KStream<String, OrderEventDTO>, KStream<String, Long>> orderAnalytics() {
        return input -> {
            KGroupedStream<String, OrderEventDTO> grouped = input
                    .map((k, v) -> new KeyValue<>("ORDERS", v))
                    .groupByKey(Grouped.with(Serdes.String(),
                            new JacksonJsonSerde<>(OrderEventDTO.class)));

            KTable<Windowed<String>, Long> counts = grouped
                    .windowedBy(TimeWindows.ofSizeWithNoGrace(Duration.ofSeconds(5)))
                    .count(Materialized.as("orders-count-store"));

            grouped
                    .windowedBy(TimeWindows.ofSizeWithNoGrace(Duration.ofSeconds(5)))
                    .aggregate(
                            () -> 0.0,
                            (key, value, agg) -> agg + value.total(),
                            Materialized.<String, Double, WindowStore<Bytes, byte[]>>as("orders-total-store")
                                    .withValueSerde(Serdes.Double()));

            return counts.toStream().map((k, v) -> new KeyValue<>(k.key(), v));
        };
    }
}