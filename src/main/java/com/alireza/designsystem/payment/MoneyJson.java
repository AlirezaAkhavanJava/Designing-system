package com.alireza.designsystem.payment;

import org.springframework.boot.jackson.JacksonComponent;
import tools.jackson.core.JacksonException;
import tools.jackson.core.JsonGenerator;
import tools.jackson.core.JsonParser;
import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.SerializationContext;
import tools.jackson.databind.ValueDeserializer;
import tools.jackson.databind.ValueSerializer;

import java.math.BigDecimal;


@JacksonComponent
public class MoneyJson extends ValueSerializer<Money> {
    @Override
    public void serialize(
            Money value,
            JsonGenerator gen,
            SerializationContext ctxt) throws JacksonException {
        gen.writeString(value.amount().toPlainString() + " " + value.currency());

    }


    public static class Deserializer extends ValueDeserializer<Money> {
        @Override
        public Money deserialize(JsonParser p, DeserializationContext ctxt) {
            String[] parts = p.getString().split(" ");
            return new Money(new BigDecimal(parts[0]), parts[1]);
        }
    }

}
