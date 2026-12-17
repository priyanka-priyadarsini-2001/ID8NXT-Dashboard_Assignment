package com.example.usage;
import org.junit.jupiter.api.Test;import static org.junit.jupiter.api.Assertions.*;
class UsageServiceTest {@Test void cleansDuplicateAndNormalizesNames()throws Exception{UsageService s=new UsageService();assertEquals(240,s.all().size());assertTrue(s.all().stream().anyMatch(r->"payments-api".equals(r.get("service"))&&Boolean.TRUE.equals(r.get("review"))));assertEquals(2,s.all().stream().filter(r->r.get("p95_ms")==null).count());}}
