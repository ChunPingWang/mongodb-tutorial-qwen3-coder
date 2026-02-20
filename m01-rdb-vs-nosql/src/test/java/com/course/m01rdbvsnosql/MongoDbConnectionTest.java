package com.course.m01rdbvsnosql;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.mongodb.core.MongoTemplate;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
public class MongoDbConnectionTest {

    @Autowired
    private MongoTemplate mongoTemplate;

    @Test
    void shouldConnectToMongoDB() {
        var result = mongoTemplate.executeCommand("{ ping: 1 }");
        assertThat(result.get("ok")).isEqualTo(1.0);
    }

    @Test
    void shouldInsertAndRetrieveDocument() {
        var doc = Map.of("name", "Test");
        var saved = mongoTemplate.save(doc, "test_collection");
        
        var found = mongoTemplate.findById(saved.get("_id"), Map.class, "test_collection");
        assertThat(found).isNotNull();
        assertThat(found.get("name")).isEqualTo("Test");
    }
}
