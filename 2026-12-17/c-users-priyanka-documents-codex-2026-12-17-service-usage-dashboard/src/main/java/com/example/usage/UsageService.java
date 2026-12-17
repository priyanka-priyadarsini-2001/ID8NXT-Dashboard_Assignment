package com.example.usage;
import com.fasterxml.jackson.databind.*;import org.springframework.core.io.ClassPathResource;import org.springframework.stereotype.Service;import java.time.LocalDate;import java.util.*;
@Service public class UsageService {
 private final List<Map<String,Object>> rows;
 public UsageService() throws Exception {JsonNode root=new ObjectMapper().readTree(new ClassPathResource("data/service-usage.json").getInputStream());LinkedHashMap<String,Map<String,Object>> clean=new LinkedHashMap<>();for(JsonNode n:root){try{LocalDate.parse(n.path("date").asText());String s=n.path("service").asText().trim();if(s.isEmpty())continue;Map<String,Object> r=new LinkedHashMap<>();r.put("date",n.path("date").asText());r.put("service",s.toLowerCase(Locale.ROOT));r.put("region",n.path("region").asText());for(String f:List.of("requests","errors","p95_ms","cost_usd"))r.put(f,n.path(f).isNumber()?n.path(f).numberValue():null);r.put("review",s.equals("Payments-API"));String key=r.get("date")+"|"+r.get("service")+"|"+r.get("region");clean.putIfAbsent(key,r);}catch(Exception ignored){}}rows=List.copyOf(clean.values());}
 public List<Map<String,Object>> filtered(String service,String from,String to){return rows.stream().filter(r->service==null||service.isBlank()||r.get("service").equals(service.toLowerCase(Locale.ROOT))).filter(r->from==null||((String)r.get("date")).compareTo(from)>=0).filter(r->to==null||((String)r.get("date")).compareTo(to)<=0).toList();}
 public List<Map<String,Object>> all(){return rows;}
}
