//package com.vinicius.tcc.rest.infraestrutura.seguranca;
//
//import io.github.bucket4j.Bandwidth;
//import io.github.bucket4j.Bucket;
//import io.github.bucket4j.Refill;
//
//public class ConfiguracaoDeBucket4j {
//	
//	Refill refill = Refill.intervally(10, Duration.ofMinutes(1));
//	Bandwidth limit = Bandwidth.classic(10, refill);
//	Bucket bucket = Bucket.builder()
//	    .addLimit(limit)
//	    .build();
//
//	for (int i = 1; i <= 10; i++) {
//	    assertTrue(bucket.tryConsume(1));
//	}
//	assertFalse(bucket.tryConsume(1));
//	
//}
