package com.example.demo.service;

import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.elasticsearch._types.query_dsl.Query;
import co.elastic.clients.elasticsearch.core.SearchResponse;
import co.elastic.clients.json.JsonData;
import com.example.demo.model.Product;
import tools.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductSearchService {

    private final ElasticsearchClient esClient;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public List<Product> search(String keyword, Double minPrice, Double maxPrice) throws Exception {
        List<Query> must = new ArrayList<>();
        List<Query> filter = new ArrayList<>();

        if (keyword != null && !keyword.isBlank()) {
            must.add(Query.of(q -> q.match(m -> m.field("name").query(keyword))));
        }

        if (minPrice != null || maxPrice != null) {
            filter.add(Query.of(q -> q.range(r -> {
                r.field("price");
                if (minPrice != null) r.gte(JsonData.of(minPrice));
                if (maxPrice != null) r.lte(JsonData.of(maxPrice));
                return r;
            })));
        }

        Query boolQuery = Query.of(q -> q.bool(b -> b.must(must).filter(filter)));

        SearchResponse<Map> response = esClient.search(
                s -> s.index("products").query(boolQuery).size(50),
                Map.class);

        List<Product> products = new ArrayList<>();
        for (var hit : response.hits().hits()) {
            Map<String, Object> source = hit.source();
            if (source != null) {
                Product p = objectMapper.convertValue(source, Product.class);
                p.setId(hit.id());
                products.add(p);
            }
        }
        return products;
    }
}
