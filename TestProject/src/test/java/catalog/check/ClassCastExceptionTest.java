package catalog.check;


import org.apache.commons.collections4.map.MultiKeyMap;
import org.junit.Assert;
import org.junit.Ignore;
import org.junit.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.assertNotNull;

public class ClassCastExceptionTest {
    @Test
    @Ignore
    public void testNotWorking() {
        MultiKeyMap<String, List<String>> correlationIdByDependsOnRelation;
        correlationIdByDependsOnRelation = new MultiKeyMap<>();
        correlationIdByDependsOnRelation.put("1", "2", List.of("2","22","222"));
        correlationIdByDependsOnRelation.put("1", "3", List.of("3","33"));
        correlationIdByDependsOnRelation.forEach((key, listCorrelationId) -> {
            if (listCorrelationId.size() > 1) {
                String[] keys = key.getKeys();
                Assert.assertEquals(2, keys.length);
                String relationId = keys[0];
                Assert.assertEquals("1", relationId);
            }
        });
    }

    @Test
    public void testWorking() {
        MultiKeyMap<String, List<String>> correlationIdByDependsOnRelation;
        correlationIdByDependsOnRelation = new MultiKeyMap<>();
        correlationIdByDependsOnRelation.put("1", "2", List.of("2","22","222"));
        correlationIdByDependsOnRelation.put("1", "3", List.of("3","33"));
        correlationIdByDependsOnRelation.forEach((key, listCorrelationId) -> {
            if (listCorrelationId.size() > 1) {
                Object[] objectKeys = key.getKeys();
                String[] keys = Arrays.stream(objectKeys)
                        .map(Object::toString)
                        .toArray(String[]::new);
                Assert.assertEquals(2, keys.length);
                String relationId = keys[0];
                Assert.assertEquals("1", relationId);
            }
        });
    }
}
