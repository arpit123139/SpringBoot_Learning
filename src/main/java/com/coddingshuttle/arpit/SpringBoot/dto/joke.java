package com.coddingshuttle.arpit.SpringBoot.dto;

public record joke(
        String text,
        String category,
        Double laughScore
) {
}
